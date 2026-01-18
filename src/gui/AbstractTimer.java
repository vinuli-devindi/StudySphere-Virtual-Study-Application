/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

/**
 *
 * @author Thoshiba
 */
public abstract class AbstractTimer {

    // Encapsulated time fields
    protected int hours;
    protected int minutes;
    protected int seconds;
    protected int milliseconds;

    protected boolean running = false;
    protected boolean paused = false;
    protected int targetMinutes;

    public AbstractTimer(int targetMinutes) {
        this.targetMinutes = targetMinutes;
    }

    /* 
     * TEMPLATE METHOD
     * This algorithm CANNOT be changed by subclasses
     */
    public final void start() {
        if (running) return;

        running = true;
        paused = false;
        initialize();

        new Thread(() -> {
            while (running && !isFinished()) {
                if (!paused) {
                    updateTime();
                    onTick();
                }
                sleep();
            }
            running = false;
            onFinish();
        }).start();
    }

    // Steps subclasses MUST implement
    protected abstract void initialize();
    protected abstract void updateTime();
    protected abstract boolean isFinished();

    // Optional hooks
    protected void onTick() {}
    protected void onFinish() {}

    // Control methods
    public void stop() {
        running = false;
    }

    public void reset() {
        running = false;
        paused = false;
        initialize();
    }

    public void pause() {
        paused = true;
    }

    public void resume() {
        paused = false;
    }

    protected void sleep() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException ignored) {}
    }

    // Getters (Encapsulation)
    public int getHours() { return hours; }
    public int getMinutes() { return minutes; }
    public int getSeconds() { return seconds; }
    public int getMilliseconds() { return milliseconds; }
    public boolean isRunning() { return running; }
    public boolean isPaused() { return paused; }
}

