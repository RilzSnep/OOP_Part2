package org.example;

public class Vehicle {
    private String modelName;
    private int wheelsCount;

    public int getWheelsCount() {
        return wheelsCount;
    }

    public String getModelName() {
        return modelName;
    }

    public Vehicle(String modelName, int wheelsCount){
        this.modelName = modelName;
        this.wheelsCount = wheelsCount;
    }

    public void updateTyre(){
        System.out.println("Меняем покрышку");
    }


}
