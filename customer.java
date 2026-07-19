class customer{
    int CustomerId;
    int age;
    String name;
    public customer(int CustomerID, int Age, String Name) {
        this.CustomerId = CustomerID;
        this.age = Age;
        this.name = Name;
    }
    @Override
    public String toString(){
        return "Customer Name: "+name+ "Customer Id: "+CustomerId+ "Customer Age: "+age;
    }
}