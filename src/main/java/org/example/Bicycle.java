package org.example;

public class Bicycle extends AbstractVehicle {

    public Bicycle(String modelName, int wheelsCount) {
        super(modelName, wheelsCount);
    }

    @Override
    public void check() {
        // Для велосипеда проверяем только покрышки
        for (int i = 0; i < getWheelsCount(); i++) {
            updateTyre();
        }
    }
}
