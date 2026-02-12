package observers;

import observer.Observer;
import observer.ServerMonitor;

public class SMSAlert implements Observer {
    private final String phoneNumber;

    public SMSAlert(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(ServerMonitor server) {
        if (server.getStatus() == ServerMonitor.Status.OFFLINE) {
            System.out.printf("SMS to %s: Server %s is DOWN!\n",
                    phoneNumber, server.getName());
        }
    }
}