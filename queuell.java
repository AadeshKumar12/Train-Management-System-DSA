class queuell{
    Node1 front;
    Node1 rear;
    int count=0;



    public void enqueue(int data){
        Node1 nnode= new Node1(data);
        if (this.front==null) {
            this.front=nnode;
            this.rear=nnode;
        }
        else{
            this.rear.next=nnode;
            this.rear=nnode;
        }
        count++;
    }
    public int dequeue(){
        if (this.count==0) {
            return -1;
        }
        int temp= this.front.data;

        if (this.count==1) {
            this.front=this.rear=null;
        }

        else{
            this.front=this.front.next;
        }

        this.count--;
        return temp;
    }
}
