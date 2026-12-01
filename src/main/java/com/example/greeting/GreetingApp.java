package com.example.greeting;

/**
 * Entry point for the greeting demo.
 */
public final class GreetingApp {

    private GreetingApp() {
    }

    public static void main(String[] args) {
        if (args.length > 0 && ("--help".equals(args[0]) || "-h".equals(args[0]))) {
            System.out.println("Usage: java -jar greeting-demo-1.0.0.jar [name]");
            return;
        }

        String name = args.length > 0 ? args[0] : null;
        System.out.println(Greeter.greet(name));
    }
}
