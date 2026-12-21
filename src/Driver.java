public class Driver {
    private String name;
    private String licenseNumber;

   public Driver(String name , String licenseNumber){
       this.name = name;
       this.licenseNumber = licenseNumber;
   }
   public String getName(){
       return name;
   }
   public void setName(String name){
       this.name = name;
   }
   public String getLicenseNumber(){
       return licenseNumber;
   }
   public void setLicenseNumber(String licenseNumber){
       this.licenseNumber = licenseNumber;
   }
   public void displayDriverInfo(){
       System.out.println("Driver: " + name +  ", LicenseNumber: " + licenseNumber);
   }


}
