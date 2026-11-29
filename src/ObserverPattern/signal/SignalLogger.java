package ObserverPattern.signal;

import ObserverPattern.signal.model.SignalObserver;
import ObserverPattern.signal.model.SignalStatus;

public class SignalLogger implements SignalObserver {
    public void actOnSignalChange(String name, SignalStatus newStatus) {
        System.out.println(name + " has new status: " + newStatus);
    }
}