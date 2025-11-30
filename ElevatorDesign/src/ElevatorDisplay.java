public class ElevatorDisplay implements ElevatorObserver {
    int floorId;
    Direction direction;


    @Override
    public void updateState(Elevator elevator) {
        floorId = elevator.getCurrentFloor().getFloorNumber();
        direction = elevator.getCurrentDirection();
    }
}
