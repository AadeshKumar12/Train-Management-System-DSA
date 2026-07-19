class stackarr{
    int top=-1;
    int arr[]=new int[25];

    public void push(int data){
        if (this.top==this.arr.length-1) {
            System.out.println("Stack is Full!!");
            return;
        }
        this.top++;
        this.arr[this.top]=data;
    }

    public void pop(){
        if (this.top<0) {
            System.out.println("Stack is Emptyy!!");
            return;
        }
        System.out.println("Deleted!!: " +this.arr[this.top]);
        this.top--;
    }
}
