package com.gof.design.structural.adapterPattern;

public class AdapterDesignApplication {

    public static void main(String[] args) {
        System.out.println(example());
    }

    public static String example() {
        CelsiusSensor adapter = new FahrenheitAdapter(new LegacyFahrenheitSensor());
        return "temperature=" + adapter.readCelsius();
    }

    private interface CelsiusSensor {
        int readCelsius();
    }

    private static final class LegacyFahrenheitSensor {
        int readFahrenheit() {
            return 77;
        }
    }

    private static final class FahrenheitAdapter implements CelsiusSensor {
        private final LegacyFahrenheitSensor sensor;

        private FahrenheitAdapter(LegacyFahrenheitSensor sensor) {
            this.sensor = sensor;
        }

        @Override
        public int readCelsius() {
            return (sensor.readFahrenheit() - 32) * 5 / 9;
        }
    }
}
