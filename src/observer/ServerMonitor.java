package observer;

import java.util.ArrayList;
import java.util.List;

public class ServerMonitor implements Subject {
    private final String name;
    private double cpuLoad;
    private double memoryUsage;
    private Status status;
    private final List<Observer> observers = new ArrayList<>();

    public enum Status {
        ONLINE, OFFLINE, MAINTENANCE
    }

    public ServerMonitor(String name, double cpuLoad, double memoryUsage, Status status) {
        this.name = name;
        this.cpuLoad = cpuLoad;
        this.memoryUsage = memoryUsage;
        this.status = status;
    }

    public String getName() { return name; }
    public double getCpuLoad() { return cpuLoad; }
    public double getMemoryUsage() { return memoryUsage; }
    public Status getStatus() { return status; }

    public void setCpuLoad(double cpuLoad) {
        this.cpuLoad = cpuLoad;
        notifyObservers();
    }

    public void setMemoryUsage(double memoryUsage) {
        this.memoryUsage = memoryUsage;
        notifyObservers();
    }

    public void setStatus(Status status) {
        this.status = status;
        notifyObservers();
    }

    @Override
    public void attach(Observer observer) {
        if (observer == null) throw new IllegalArgumentException("Observer cannot be null");
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        List<Observer> copy = new ArrayList<>(observers);
        for (Observer observer : copy) {
            observer.update(this);
        }
    }
}
