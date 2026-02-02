package factory;

import adapter.Drum;
import adapter.Guitar;
import adapter.Piano;
import port.Instrument;

public class InstrumentFactory {
    public static Instrument createInstrument(String name) {
        return switch (name) {
            case "adapter.Guitar" -> new Guitar();
            case "adapter.Drum" -> new Drum();
            case "adapter.Piano" -> new Piano();
            default -> throw new IllegalArgumentException("port.Instrument '" + name + "' not supported.");
        };
    }
}
