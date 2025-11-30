public enum RequestDestination {
    GROUND(0),ONE(1),TWO(2),THREE(3),FOUR(4),FIVE(5);

    final int id;
    RequestDestination(int id){
        this.id=id;
    }

    public int getId() {
        return id;
    }
}
