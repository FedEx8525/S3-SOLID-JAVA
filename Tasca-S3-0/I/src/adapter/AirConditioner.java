package adapter;

import port.ClimateControl;
import port.PowerAction;

public class AirConditioner implements PowerAction, ClimateControl {

    @Override
    public void turnOn() {
        System.out.println("adapter.AirConditioner is ON");
    }

    @Override
    public void turnOff() {
        System.out.println("adapter.AirConditioner is OFF");
    }

    @Override
    public void heat() {
        System.out.println("adapter.AirConditioner is heating.");
    }

    @Override
    public void cool() {
        System.out.println("adapter.AirConditioner is cooling.");
    }

}

