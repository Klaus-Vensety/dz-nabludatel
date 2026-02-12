package observers;

import observer.Observer;
import observer.ServerMonitor;

public class EmailAlert implements Observer {
    private static final double CPU_THRESHOLD = 85.0;
    private final String adminEmail;

    public EmailAlert(String adminEmail) {
        this.adminEmail = adminEmail;
    }

    @Override
    public void update(ServerMonitor server) {
        if (server.getCpuLoad() > CPU_THRESHOLD) {
            System.out.printf("Email to %s: Server %s CPU overload: %.1f%%\n",
                    adminEmail, server.getName(), server.getCpuLoad());
        }
    }
}