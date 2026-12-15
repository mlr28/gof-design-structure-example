package com.gof.design.structural.proxyPattern;

import java.util.Objects;

public class ProxyDesignApplication {

    public static void main(String[] args) {
        System.out.println(example());
    }

    public static String example() {
        return new ReportProxy("ADMIN").fetch() + " | " + new ReportProxy("USER").fetch();
    }

    private interface Report {
        String fetch();
    }

    private static final class RealReport implements Report {
        @Override
        public String fetch() {
            return "Sensitive monthly report";
        }
    }

    private static final class ReportProxy implements Report {
        private final String role;
        private RealReport realReport;

        private ReportProxy(String role) {
            this.role = role;
        }

        @Override
        public String fetch() {
            if (!Objects.equals(role, "ADMIN")) {
                return "access-denied";
            }
            if (realReport == null) {
                realReport = new RealReport();
            }
            return realReport.fetch();
        }
    }
}
