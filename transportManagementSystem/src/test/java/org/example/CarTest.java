package org.example;

import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CarTest {

    @Test
    public void fuelTypeGetter() {
        Car car = new Car("bmw", 5000, "petrol");

        assertEquals("petrol",car.getFuelType());
    }




}