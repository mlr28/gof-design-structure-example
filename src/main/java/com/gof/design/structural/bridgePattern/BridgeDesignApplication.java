package com.gof.design.structural.bridgePattern;

public class BridgeDesignApplication {

    public static void main(String[] args) {
        System.out.println(example());
    }

    public static String example() {
        Shape report = new Circle(new VectorRenderer());
        Shape print = new Circle(new RasterRenderer());
        return report.draw() + " & " + print.draw();
    }

    private interface Renderer {
        String render(String shape);
    }

    private static final class VectorRenderer implements Renderer {
        @Override
        public String render(String shape) {
            return "Vector(" + shape + ")";
        }
    }

    private static final class RasterRenderer implements Renderer {
        @Override
        public String render(String shape) {
            return "Raster(" + shape + ")";
        }
    }

    private abstract static class Shape {
        protected final Renderer renderer;

        protected Shape(Renderer renderer) {
            this.renderer = renderer;
        }

        abstract String draw();
    }

    private static final class Circle extends Shape {
        private Circle(Renderer renderer) {
            super(renderer);
        }

        @Override
        String draw() {
            return renderer.render("Circle");
        }
    }
}
