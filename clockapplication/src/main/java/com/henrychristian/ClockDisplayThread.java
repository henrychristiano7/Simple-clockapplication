package com.henrychristian;

public interface ClockDisplayThread {

    String toString();

    void start();

    void setPriority(int maxPriority);

    void display();

}