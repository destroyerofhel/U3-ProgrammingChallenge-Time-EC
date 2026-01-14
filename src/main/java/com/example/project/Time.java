package com.example.project;


public class Time{
    //PRIVATE INSTANCE VARIABLES HERE
    int hours;
    int minutes;
    int seconds;

    //CONSTRUCTOR HERE 
    //constructure should take in 3 parameters (int hour, int minute, int seconds)
    public Time(int hour, int minute, int seconds) {
        this.hours = hour;
        this.minutes = minute;
        this.seconds = seconds;

        update();
    }

    //GETTERS 
    public int getHours() {
        return hours;
    }
    
    public int getMinutes() {
        return minutes;
    }

    public int getSeconds() {
        return seconds;
    }

    public String info(){
        String infoString = "";

        if(hours < 10) infoString += "0" + hours;
        else infoString += hours;
        infoString += ":";
        if(minutes < 10) infoString += "0" + minutes;
        else infoString += minutes;
        infoString += ":";
        if(seconds < 10) infoString += "0" + seconds;
        else infoString += seconds;

        return infoString;
    }

    private void update() {
        minutes += (int)(seconds/60f);
        seconds %= 60;

        hours += (int)(minutes/60f);
        minutes %= 60;

        hours %= 24;
    }

    public void tick(){
        seconds++;
        update();
    }


    public void add(Time time2){
        seconds += time2.seconds;
        minutes += time2.minutes;
        hours += time2.hours;
        update();
    }
}

