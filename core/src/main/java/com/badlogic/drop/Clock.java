package com.badlogic.drop;

public class Clock {



    public static Clock instance;

    public int time;
    float timeTimer;




    private Clock ()
    {

        time = 0;
        timeTimer = 0;


    }


    public static Clock getClockInstance()
    {
        if (instance == null)
        {
            instance = new Clock();
        }

        return instance; }


    public void updateTime(float delta)

    {

        timeTimer += delta;

        if (timeTimer > 10)
        {
            time++;
            timeTimer = 0;
            System.out.println(time);
            System.out.println("time is: " + time);
        }

        if (time >= 12)
        {
            //8 am to 8 pm

            time = 0;
            timeTimer = 0;
            //call method ?

        }




    }


    public int getTime()
    {
        return time;
    }





}
