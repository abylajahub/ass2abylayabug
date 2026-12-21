public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    protected Vehicle(String brand , int year){
        this.brand = brand;
        this.year = year;
    }
    public Driver getDriver(){
        return driver;
    }
    public void setDriver(Driver driver){
        this.driver = driver;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo(){
        System.out.println("Brand: " + brand + ", Year: "+ year);
    }

}
