package com.example.project;

public class TimeRunner {
    public static void main(String[] args) {
        Time time1 = new Time(24,59,59);
        System.out.println(time1.info());
        time1.tick();
        // System.out.println(time1.info());
        // time1.add(new Time(20,0,0));
        System.out.println(time1.info());
    }
}