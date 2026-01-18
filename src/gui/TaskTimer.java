/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

public class TaskTimer extends AbstractTimer {

    private int totalMilliseconds;
    private int remainingMs;

    public TaskTimer(int targetMinutes) {
        super(targetMinutes);
        totalMilliseconds = targetMinutes * 60 * 1000;
    }

    // STEP 1: initialize
    @Override
    protected void initialize() {
        remainingMs = totalMilliseconds;
        updateDisplayFields();
    }

    // STEP 2: update time
    @Override
    protected void updateTime() {
        remainingMs -= 50;

        if (remainingMs < 0) remainingMs = 0;
        updateDisplayFields();
    }

    // STEP 3: check finish
    @Override
    protected boolean isFinished() {
        return remainingMs <= 0;
    }

    // Optional hook (polymorphism)
    @Override
    protected void onFinish() {
        System.out.println("Task completed!");
    }

    private void updateDisplayFields() {
        int totalSec = remainingMs / 1000;
        hours = totalSec / 3600;
        minutes = (totalSec % 3600) / 60;
        seconds = totalSec % 60;
        milliseconds = remainingMs % 1000;
    }
}
