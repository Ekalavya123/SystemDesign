package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Getter
public class Elevator {
    private int elevatorId;
    private int currentFloor;
    private Direction currentDirection;
    private HashSet<ElevatorRequest> requestList;
    private List<ElevatorObserver> observers;

    public Elevator(int id) {
        elevatorId = id;
        requestList = new HashSet<>();
        observers = new ArrayList<>();
        currentDirection = Direction.IDLE;
        currentFloor = 0;
    }

    public void notifyUsers() {
        for (ElevatorObserver observer : observers) {
            observer.updateState(this);
        }
    }

    public int getNextFloor(ElevatorStrategy strategy) {
        int nxtFloor = strategy.getNextFloor(this);
        if (nxtFloor == -1) {
            currentDirection = Direction.IDLE;
        }
        currentFloor = nxtFloor;
        return nxtFloor;
    }

    public void addRequest(ElevatorRequest request) {
        requestList.add(request);
    }

    public void changeDirection(Direction direction) {
        currentDirection = direction;
        notifyUsers();
    }

    public void addObserver(ElevatorObserver observer) {
        observers.add(observer);
    }


    public void updateFloor(int floor) {
        currentFloor = floor;
        notifyUsers();
    }

}
