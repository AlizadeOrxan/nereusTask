package NereusLesson13;

abstract class Treatment {

   private String name;
  private   double price ;

    public Treatment(String name, double price) {
        this.name = name;
        this.price = price;
    }


    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    abstract void startTreatment();

    void showInfo(){
        System.out.println("Xestelik : " + getName() + " , Qiymet " +  getPrice() );
    }

}
