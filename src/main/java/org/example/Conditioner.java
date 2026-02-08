package org.example;


public class Conditioner {
    private int maxTemperature = 30;
    private int minTemperature = 10;
    private int currentTemperature = minTemperature;

    public Conditioner(int minTemperature, int maxTemperature) {
        this.minTemperature = minTemperature; //
        this.maxTemperature = maxTemperature;
        this.currentTemperature = minTemperature;
    }

    public Conditioner(int size) {
        maxTemperature = minTemperature + size; // 10 + size
    }

    public int getCurrentTemperature() {
        return currentTemperature; // 10
    }

    public int getMaxTemperature() {
        return maxTemperature; //30
    }

    public int getMinTemperature() {
        return minTemperature;
    }

    public void setCurrentTemperature(int newCurrentTemperature) {
        if (newCurrentTemperature < 10) {
            return;
        }
        if (newCurrentTemperature > maxTemperature) { //  присваем новую переменную
            return;
        }
        currentTemperature = newCurrentTemperature;
    }

    public void increaseTemp50p() {
        int target = currentTemperature * 3 / 2; // разобрать дома
        setCurrentTemperature(target);
    }

    public void setToMaxTemp() {
        currentTemperature = maxTemperature;
    }
}