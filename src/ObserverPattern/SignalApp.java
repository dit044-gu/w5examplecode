package ObserverPattern;

import ObserverPattern.signal.*;
import ObserverPattern.signal.model.Signal;

public class SignalApp {
    static void main(){
        SignalView view = new SignalView();
        Signal signal = new Signal("My traffic light");
        signal.addObserver(view);
        SignalLogger logger = new SignalLogger();
        signal.addObserver(logger);
        SignalView view2 = new SignalView();
        signal.addObserver(view2);
        SpeedController controller = new SpeedController(signal);
        new Thread(signal).run();
    }
}