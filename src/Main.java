// Main.java
import observer.ServerMonitor;
import observers.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 Запуск системы мониторинга CloudMonitor Inc.\n");

        ServerMonitor webServer = new ServerMonitor("web-server-01", 45.0, 50.0, ServerMonitor.Status.ONLINE);

        EmailAlert emailAlert = new EmailAlert("admin@company.com");
        SMSAlert smsAlert = new SMSAlert("+7-999-123-45-67");
        DashboardLogger dashboard = new DashboardLogger();
        PerformanceRecorder performanceRecorder = new PerformanceRecorder();

        webServer.attach(emailAlert);
        webServer.attach(smsAlert);
        webServer.attach(dashboard);
        webServer.attach(performanceRecorder);
        System.out.println("обавлены наблюдатели: EmailAlert, SMSAlert, DashboardLogger, PerformanceRecorder\n");

        System.out.println("--- Первое изменение: высокая загрузка CPU ---");
        webServer.setCpuLoad(92.0);
        System.out.println();

        System.out.println("--- Второе изменение: сервер переходит в OFFLINE ---");
        webServer.setStatus(ServerMonitor.Status.OFFLINE);
        System.out.println();

        System.out.println("EmailAlert отписался от уведомлений.\n");
        webServer.detach(emailAlert);

        System.out.println("--- Третье изменение: CPU ещё выше, но Email уже не получает ---");
        webServer.setCpuLoad(95.0);
        System.out.println();

        System.out.println("--- Изменение памяти (без особых условий) ---");
        webServer.setMemoryUsage(72.4);
        System.out.println();


        System.out.println("Демонстрация завершена. Проверьте файл metrics.csv для истории CPU.");
    }
}