class Train{
    int TrainId;
    String route;
    int capacity;
    public Train(int Trainid, String Route, int Capacity) {
        this.TrainId = Trainid;
        this.route = Route;
        this.capacity = Capacity;
    }

    @Override
    public String toString(){
        return "Train Id: "+TrainId+" Route: "+route+" Capacity: "+capacity;
    }
}