package adapter;

import port.Instrument;

public class Drum implements Instrument {
    @Override
    public void play() {
        System.out.println("🥁 Beating the drums");
    }
}
