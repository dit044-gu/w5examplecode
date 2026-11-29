package ObserverPattern.signal.model;

public interface SignalObserver {
    void actOnSignalChange(String name, SignalStatus newStatus);
}