public class Main{
    public static void main(String[] args){
        Car car = new Car("BMW" , 2016 , 4 , "petrol");
        Motorcycle motorcycle = new Motorcycle ("Ural" , 2000 , true);
        Truck truck = new Truck("Mercedes" , 2005 , 3 , 12.5);
        Driver d1 = new Driver("Abzal Montana" , "KZ-123456");
        Driver d2 = new Driver("Abylay Abugaliyev" , "KZ-777666");


        Vehicle[] vehicles = {car , motorcycle , truck};
        car.setDriver(d1);
        motorcycle.setDriver(d2);
        truck.setDriver(d1);
        for(Vehicle v : vehicles){
            v.startEngine();
            v.displayInfo();
            if(v.getDriver() != null){
                v.getDriver().displayDriverInfo();
            }
            else{
                System.out.println("There is no driver");
            }
            v.stopEngine();
        }
    }
}