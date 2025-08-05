/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author alysamiller
 */


import java.util.Comparator;

public class Time1 implements Comparator<Time1> {
    private int hour; // 0 - 23
    private int minute; // 0 - 59
    private int second; // 0 - 59
    
    // Default constructor 
    public Time1() {}
    
    // Constructor with parameters
    public Time1(int hour, int minute, int second) {
        setTime(hour, minute, second);
    }
    
    // Set a new time value using universal time
    public void setTime(int hour, int minute, int second) {
        if (hour < 0 || hour >= 24 || minute < 0 || minute >= 60 || second < 0 || second >= 60) {
            throw new IllegalArgumentException("Hour, minute, and/or second was out of range");
        }
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }
    
    // Convert to String in universal-time format (HH:MM:SS)
    public String toUniversalString() {
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }
    
    // Convert time to total second for comparison
    public int toSeconds() {
        return (hour * 3600) + (minute * 60) + second;
    }
    
    // Implement the compare method for PriorityQueue ordering
    @Override
    public int compare(Time1 t1, Time1 t2) {
        return Integer.compare(t1.toSeconds(), t2.toSeconds());
    }
}
    
