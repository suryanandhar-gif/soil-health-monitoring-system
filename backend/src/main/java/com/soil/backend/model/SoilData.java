package com.soil.backend.model;

public class SoilData {

    private int moisture;
    private int temperature;
    private int nitrogen;
    private int phosphorus;
    private int potassium;
    private int health;

    public int getMoisture() { return moisture; }
    public void setMoisture(int moisture) { this.moisture = moisture; }

    public int getTemperature() { return temperature; }
    public void setTemperature(int temperature) { this.temperature = temperature; }

    public int getNitrogen() { return nitrogen; }
    public void setNitrogen(int nitrogen) { this.nitrogen = nitrogen; }

    public int getPhosphorus() { return phosphorus; }
    public void setPhosphorus(int phosphorus) { this.phosphorus = phosphorus; }

    public int getPotassium() { return potassium; }
    public void setPotassium(int potassium) { this.potassium = potassium; }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = health; }
}