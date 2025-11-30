package org.example;

import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;

public class DefaultStrategy implements ElevatorStrategy {

    @Override
    public int getNextFloor(Elevator elevator) {
        Direction liftDirection = elevator.getCurrentDirection();
        if(liftDirection == Direction.IDLE){
            elevator.changeDirection(Direction.UP);
            liftDirection = Direction.UP;
        }

        HashSet<ElevatorRequest> requestsList = elevator.getRequestList();
        PriorityQueue<ElevatorRequest> upperRequests = new PriorityQueue<>(Comparator.comparingInt(er->er.floorId));
        PriorityQueue<ElevatorRequest> lowerRequests = new PriorityQueue<>((a,b) -> b.floorId-a.floorId);

        for (ElevatorRequest request : requestsList) {
            if (request.direction==Direction.UP) {
                upperRequests.add(request);
            }
            else {
                lowerRequests.add(request);
            }
        }

        int nxtStop = -1;
        if (liftDirection==Direction.UP ) {
            if (upperRequests.isEmpty()) {
                elevator.changeDirection(Direction.DOWN);
            } else {
                ElevatorRequest request = upperRequests.poll();
                nxtStop = request.getFloorId();
                requestsList.remove(request);
            }
        }

        if (liftDirection==Direction.DOWN ) {
            if (lowerRequests.isEmpty()) {
                elevator.changeDirection(Direction.UP);
            } else {
                ElevatorRequest request = lowerRequests.poll();
                nxtStop = request.getFloorId();
                requestsList.remove(request);
            }
        }

        return nxtStop;
    }

}
