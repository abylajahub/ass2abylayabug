public class Truck extends Vehicle{
    private double capacity;
    private int numAxles;

    public Truck(String brand , int year , int numAxles , double capacity){
        super(brand , year);
        this.numAxles = numAxles;
        this.capacity = capacity;
    }

    @Override
    public void startEngine(){
        System.out.println(brand + " truck roars with a heavy diesel growl");
    }
    @Override
    public void stopEngine(){
        System.out.println(brand + " truck engine shuts down");
    }
    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Number of axles: " + numAxles + ", Capacity: " + capacity);
    }
}
