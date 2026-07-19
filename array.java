class array{
    Train[] array;
    int size;
    int capcty;
    public array(int cap) {
        this.capcty = cap;
        array = new Train[cap];
        this.size = 0;
    }

    public void inserttd(Train data){
        if (size==capcty) {
            System.out.println("Array is full");
            return;
        }

        array[size]=data;
        size++;
        System.out.println();
    }

    public Train getrrainthruid(int tId) {
        for (int i = 0; i < size; i++) {
            if (array[i].TrainId == tId) {
                return array[i];
            }
        }
        return null;
    }

    public void display(){
        for(int i=0;i<size;i++){
            System.out.print(array[i]+" , ");
        }

        System.out.println("  ");

    }

}
