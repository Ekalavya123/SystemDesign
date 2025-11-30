package org.example;

public class ElevatorDisplay implements ElevatorObserver {
    int floorId;
    Direction direction;


    @Override
    public void updateState(Elevator elevator) {
        floorId = elevator.getCurrentFloor();
        direction = elevator.getCurrentDirection();
    }
}
