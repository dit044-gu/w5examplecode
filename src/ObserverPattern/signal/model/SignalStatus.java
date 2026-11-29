package ObserverPattern.signal.model;

public enum SignalStatus {
    RED, TOGREEN, GREEN, TORED;

    private static final SignalStatus[] vals = values();
    public SignalStatus next() {
        return vals[(this.ordinal()+1) % vals.length];
    }
}