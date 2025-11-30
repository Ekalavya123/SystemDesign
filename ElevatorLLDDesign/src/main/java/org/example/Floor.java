package org.example;

import lombok.Getter;

@Getter
public class Floor {
    private int floorNumber;

    public Floor(int floorNumber) {
        this.floorNumber = floorNumber;
    }
}
