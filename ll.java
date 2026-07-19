
class ll {
    Node head;

    public void addatlast(customer data){
        Node nnnode= new Node(data);
        nnnode.next=null;
        if(this.head==null){
            this.head=nnnode;
        }
        else{
            Node temp=this.head;
            while (temp.next!=null) {
                temp=temp.next;
            }
            temp.next=nnnode;
        }
    }

    public customer getCustThruId(int csid){
        Node temp=this.head;
        while (temp!=null) {
            if(temp.data.CustomerId==csid){
                return temp.data;
            }
            temp=temp.next;
        }
        return null;

    }

    public void SearchCusThruId(int cusID){
        Node temp=this.head;
        while (temp!=null) {
            if (temp.data.CustomerId==cusID) {
                System.out.println("Customer Found: "+temp.data);
                return;
            }
            temp=temp.next;
        }
        System.out.println("Customer not fuond");
    }

    public void print() {
        if (this.head == null) {
            return;
        }

        Node temp = this.head;
        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.println();
    }

    }

