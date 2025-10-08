package org.example;

public class ServiceStation {

    public void check(Vehicle vehicle){
        if (vehicle != null){
            System.out.println("Обслуживаем: " + vehicle.getWheelsCount());

            for (int i = 0; i < vehicle.getWheelsCount(); i++) {
                vehicle.updateTyre();
            }

            if (vehicle instanceof Car) {
                ((Car) vehicle).checkEngine();
            } else if (vehicle instanceof Truck) {
                Truck truck = (Truck) vehicle;
                truck.checkEngine();
                truck.checkTrailer();
            }
        }
    }
}

