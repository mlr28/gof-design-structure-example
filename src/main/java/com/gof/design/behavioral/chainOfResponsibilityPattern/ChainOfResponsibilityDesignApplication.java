package com.gof.design.behavioral.chainOfResponsibilityPattern;

public class ChainOfResponsibilityDesignApplication {

    public static void main(String[] args) {
        System.out.println(example());
    }

    public static String example() {
        Handler chain = new JsonHandler();
        chain.linkWith(new XmlHandler());
        return chain.handle("{\"a\":1}") + "|" + chain.handle("<a/>") + "|" + chain.handle("plain");
    }

    private abstract static class Handler {
        private Handler next;

        private void linkWith(Handler next) {
            this.next = next;
        }

        private String handle(String request) {
            String result = canHandle(request);
            if (result != null) {
                return result;
            }
            return next != null ? next.handle(request) : "unhandled";
        }

        protected abstract String canHandle(String request);
    }

    private static final class JsonHandler extends Handler {
        @Override
        protected String canHandle(String request) {
            return request.startsWith("{") ? "json-ok" : null;
        }
    }

    private static final class XmlHandler extends Handler {
        @Override
        protected String canHandle(String request) {
            return request.startsWith("<") ? "xml-ok" : null;
        }
    }
}
