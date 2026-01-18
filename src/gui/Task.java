/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

/**
 *
 * @author Thoshiba
 */
public class Task {
    private String name;
    private int duration;

    // Existing constructor
    public Task(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }

    // Overloaded constructor – default duration
    public Task(String name) {
        this.name = name;
        this.duration = 25; // default 25 minutes
    }

    // Getters
    public String getName() { return name; }
    public int getDuration() { return duration; }
}
