package com.henrychristian;

public class ClockUpdaterThread extends Thread {
    private final Clock clock;

    public ClockUpdaterThread(Clock clock) {
        this.clock = clock;
        setPriority(Thread.NORM_PRIORITY); // Set thread priority to normal
    }

    @Override
    public void run() {
        while (true) {
            // Perform any background updating tasks if needed
            try {
                Thread.sleep(5000); // Update every 5 seconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public Clock getClock() {
        return clock;
    }

    public void update() {
        
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }
}
