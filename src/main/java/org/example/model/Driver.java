package org.example.model;

public class Driver {
    private final String name;
    private final boolean isDisabled;
    private boolean isSeniorCitizen = false;

    public Driver(String name, int age, boolean isDisabled) {
        this.name = name;
        this.isDisabled = isDisabled;
        if(age >= 60){
            this.isSeniorCitizen = true;
        }
    }

    public String getName() {
        return name;
    }

    public boolean isDisabled() {
        return isDisabled;
    }

    public boolean isSeniorCitizen() {
        return isSeniorCitizen;
    }
}
