package adapter;

import port.PowerAction;
import port.Washer;

public class WashingMachine implements PowerAction, Washer {

    @Override
    public void turnOn() {
        System.out.println("adapter.WashingMachine is ON");
    }

    @Override
    public void turnOff() {
        System.out.println("adapter.WashingMachine is OFF");
    }

    @Override
    public void wash() {
        System.out.println("adapter.WashingMachine is washing clothes.");
    }
}
