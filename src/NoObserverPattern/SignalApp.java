package NoObserverPattern;

import NoObserverPattern.signal.*;

public class SignalApp {
    static void main(){
        Signal signal = new Signal(new SignalView());
        new Thread(signal).start();
    }
}