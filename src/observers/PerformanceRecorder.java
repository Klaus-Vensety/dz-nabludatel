package observers;

import observer.Observer;
import observer.ServerMonitor;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PerformanceRecorder implements Observer {
    private static final String CSV_FILE = "metrics.csv";
    private static final DateTimeFormatter DT_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void update(ServerMonitor server) {
        synchronized (PerformanceRecorder.class) {
            boolean fileExists = Files.exists(Paths.get(CSV_FILE));
            try (PrintWriter writer = new PrintWriter(new FileWriter(CSV_FILE, true))) {
                if (!fileExists) {
                    writer.println("timestamp,server,cpu_load_percent");
                }
                String timestamp = LocalDateTime.now().format(DT_FORMAT);
                writer.printf("%s,%s,%.1f\n", timestamp, server.getName(), server.getCpuLoad());
            } catch (IOException e) {
                System.err.println("Ошибка записи в CSV: " + e.getMessage());
            }
        }
    }
}