package org.example;

public abstract class Vehicle implements  Transport{
    String name;
    int speed;

    Vehicle(String name, int speed) {
        this.name = name;
        if (speed > 0) {
            this.speed = speed;
        } else {
            this.speed = 0;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    @Override
    public void start() {
        System.out.println("Vehicle started");
    }

    @Override
    public void stop() {
        System.out.println("Vehicle stopped");
    }


}
