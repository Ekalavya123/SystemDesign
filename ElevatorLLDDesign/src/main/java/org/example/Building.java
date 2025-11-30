package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class Building {
    private String name;
    private int numOfElevators;
    private int numOfFloors;
    private List<Elevator> elevators;
    private List<Floor> floors;

    ElevatorStrategy elevatorStrategy = new DefaultStrategy();

    public Building(String buildingName, int numOfElevators, int numOfFloors) {
        this.numOfElevators = numOfElevators;
        this.numOfFloors = numOfFloors;
        this.name=buildingName;
        elevators = new ArrayList<>();
        for (int i = 1; i <= numOfElevators; i++) {
            elevators.add(new Elevator(i));
        }

        floors = new ArrayList<>();
        for (int i = 1; i <= numOfFloors; i++) {
            floors.add(new Floor(i));
        }

    }

    public void requestElevator(int elevatorId, int floorId, Direction direction) {
        Elevator elevator = elevators.get(elevatorId);
        elevator.addRequest(new ElevatorRequest(elevatorId, floorId, direction));
    }

    public void requestFloor(int elevatorId, int floorId) {
        Elevator elevator = elevators.get(elevatorId);
        int currentFloor = elevator.getCurrentFloor();
        Direction direction = currentFloor < floorId ? Direction.DOWN : Direction.UP;
        elevator.addRequest(new ElevatorRequest(elevatorId, floorId, direction));
    }

    public void step() {
        for (Elevator elevator:elevators) {
            elevator.getNextFloor(elevatorStrategy);
            elevator.notifyUsers();
        }
    }

}
