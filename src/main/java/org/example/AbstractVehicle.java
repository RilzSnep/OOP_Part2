package org.example;

public abstract class AbstractVehicle implements Vehicle, Checkable {
    private String modelName;
    private int wheelsCount;

    public AbstractVehicle(String modelName, int wheelsCount) {
        this.modelName = modelName;
        this.wheelsCount = wheelsCount;
    }

    @Override
    public void updateTyre() {
        System.out.println("Меняем покрышку");
    }

    @Override
    public String getModelName() {
        return modelName;
    }

    @Override
    public int getWheelsCount() {
        return wheelsCount;
    }
}
