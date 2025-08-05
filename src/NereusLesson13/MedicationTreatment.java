package NereusLesson13;

public class MedicationTreatment extends Treatment {

    public MedicationTreatment(String name, double price) {
        super("Derman", price);
    }


    @Override
    void startTreatment() {
        System.out.println(getName() + " mualicesine bashlanildi");
    }
}
