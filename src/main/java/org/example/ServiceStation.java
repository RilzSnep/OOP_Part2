package org.example;

public class ServiceStation {

    public void check(Checkable checkable) {
        if (checkable != null) {
            checkable.check();
        }
    }
}