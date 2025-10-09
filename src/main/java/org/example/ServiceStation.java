package org.example;

public class ServiceStation {

    public void check(Checkable checkable) {
        if (checkable != null) {
            if (checkable instanceof Vehicle) {
                System.out.println("Обслуживаем " + ((Vehicle) checkable).getModelName());
            }
            checkable.check();
        }
    }
}

