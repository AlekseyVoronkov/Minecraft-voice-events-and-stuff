package com.example.examplemod.util;

public class RepeatingTask {
    private final Runnable task;
    private final int intervalTicks;
    private final int durationTicks;
    private int ticksLived;

    public RepeatingTask(int intervalTicks, int durationTicks, Runnable task) {
        this.task = task;
        this.intervalTicks = intervalTicks;
        this.durationTicks = durationTicks;
        this.ticksLived = 0;
    }

    public void tick() {
        if (this.ticksLived % this.intervalTicks == 0) {
            this.task.run();
        }
        this.ticksLived++;
    }

    public boolean isFinished() {
        return this.ticksLived >= this.durationTicks;
    }
}