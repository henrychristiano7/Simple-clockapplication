package com.henrychristian;

import java.util.Objects;

public class Main {
    private static final class ClockUpdaterThreadExtension extends ClockUpdaterThread {
        private ClockUpdaterThreadExtension(Clock clock, int minPriority) {
            super(clock);
            this.minPriority = minPriority;
        }

        @Override
        public void update() {
            final Thread thread = new Thread(() -> {
                while (true) {
                    // Perform any background updating tasks if needed
                    try {
                        Thread.sleep(5000); // Update every 5 seconds
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            });
            thread.setPriority(minPriority); // Set thread priority using the instance variable
            thread.start();
        }

        @Override
        public int hashCode() {
            return Objects.hash(minPriority);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj)
                return true;
            if (obj == null)
                return false;
            if (getClass() != obj.getClass())
                return false;
            ClockUpdaterThreadExtension other = (ClockUpdaterThreadExtension) obj;
            return minPriority == other.minPriority;
        }

        @Override
        public String toString() {
            return "ClockUpdaterThreadExtension []";
        }

        private final int minPriority;
    }

    private static final class ClockDisplayThreadImplementation implements ClockDisplayThread {
        private final Clock clock;

        private ClockDisplayThreadImplementation(Clock clock) {
            this.clock = clock;
        }

        @Override
        public String toString() {
            return "ClockDisplayThread";
        }

        @Override
        public void display() {
            final Thread thread = new Thread(() -> clock.displayCurrentTime());
            thread.setPriority(Thread.MAX_PRIORITY); // Set thread priority to maximum
            thread.start();
        }

        @Override
        public void setPriority(final int maxPriority) {
            // Set priority if needed (implementation optional for interface)
        }

        @Override
        public void start() {
            // 
            throw new UnsupportedOperationException("Unimplemented method 'start'");
        }
    }

    /**
     * @param args
     */
    public static void main(String[] args) {
        // Create Clock instance
        Clock clock = new Clock();

        // Create ClockDisplayThread
        final ClockDisplayThread displayThread = new ClockDisplayThreadImplementation(clock);

        // Create ClockUpdaterThread
        final ClockUpdaterThreadExtension updaterThread = new ClockUpdaterThreadExtension(clock, Thread.MIN_PRIORITY);

        // Start threads
        displayThread.display();
        updaterThread.update();
    }
}