package io.github.lumine1909.feos;

public final class ForceExitOnShutdown {

    private ForceExitOnShutdown() {
    }

    public static void shutdown() {
        new Thread(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ignored) {
            }

            System.exit(0);
        }, "Force Shutdown").start();
    }
}