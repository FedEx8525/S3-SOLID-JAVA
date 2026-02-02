package main;

import factory.InstrumentFactory;
import port.Instrument;
import service.InstrumentPlayer;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        InstrumentPlayer player = new InstrumentPlayer();
        List<String> instrumentsPlaying = Arrays.asList("adapter.Guitar", "adapter.Drum", "adapter.Piano", "Trompeth");

        for (String name : instrumentsPlaying) {
            try {
                Instrument instrument = InstrumentFactory.createInstrument(name);
                player.play(instrument);
            } catch (IllegalArgumentException e) {
                System.err.println("🔇 Unknown instrument");
            }
        }
    }

}

