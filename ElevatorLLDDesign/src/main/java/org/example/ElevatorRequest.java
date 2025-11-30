package org.example;

import lombok.Getter;

@Getter
public class ElevatorRequest {
    int elevatorId;
    int floorId;
    Direction direction;

    public ElevatorRequest(int elevatorId, int floorId, Direction direction) {
        this.elevatorId = elevatorId;
        this.floorId = floorId;
        this.direction = direction;
    }

}
