package com.gof.design.structural.decoratorPattern;

public class DecoratorDesignApplication {

    public static void main(String[] args) {
        System.out.println(example());
    }

    public static String example() {
        Notifier notifier = new SlackDecorator(new SmsDecorator(new EmailNotifier()));
        return notifier.send("Release completed");
    }

    private interface Notifier {
        String send(String message);
    }

    private static final class EmailNotifier implements Notifier {
        @Override
        public String send(String message) {
            return "Email(" + message + ")";
        }
    }

    private abstract static class NotifierDecorator implements Notifier {
        protected final Notifier notifier;

        protected NotifierDecorator(Notifier notifier) {
            this.notifier = notifier;
        }
    }

    private static final class SmsDecorator extends NotifierDecorator {
        private SmsDecorator(Notifier notifier) {
            super(notifier);
        }

        @Override
        public String send(String message) {
            return notifier.send(message) + "+SMS(" + message + ")";
        }
    }

    private static final class SlackDecorator extends NotifierDecorator {
        private SlackDecorator(Notifier notifier) {
            super(notifier);
        }

        @Override
        public String send(String message) {
            return notifier.send(message) + "+Slack(" + message + ")";
        }
    }
}
