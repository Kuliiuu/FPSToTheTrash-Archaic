package com.kuliiuu.fpstothetrasharchaic;

import org.lwjgl.opengl.Display;

public final class DisplayThrottle {

    private static long next;
    private static int autoRate = -1;

    private static int getRate() {
        if (Config.updates > 0) return Config.updates;
        if (autoRate < 0) {
            int hz = Display.getDesktopDisplayMode()
                .getFrequency();
            autoRate = hz > 1 ? hz + 1 : 60;
            FPSToTheTrashArchaic.LOG.info("Detected refresh rate: " + hz + " Hz, using " + autoRate);
        }
        return autoRate;
    }

    public static void update() {
        long now = System.nanoTime();
        if (now >= next) {
            Display.update();
            long interval = 1_000_000_000L / getRate();
            next = Math.max(next + interval, now);
        } else {
            Display.processMessages();
        }
    }
}
