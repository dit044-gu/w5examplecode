package ObserverPattern;

import ObserverPattern.signal.*;
import ObserverPattern.signal.model.Signal;

public class SignalApp {
    static void main(){
        SignalView view = new SignalView();
        Signal signal = new Signal("My traffic light");
        new Thread(signal).run();
    }
}