package NereusLesson13;

public class PhisioTerapy extends Treatment{
    public PhisioTerapy(String name, double price) {
        super("Fizioterapiya", price);
    }


    @Override
    void startTreatment() {
        System.out.println(getName() + " mualicesine bashlanildi");
    }
}
