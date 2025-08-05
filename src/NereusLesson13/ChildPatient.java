package NereusLesson13;

public class ChildPatient extends Patient {
   private String parentName ;

    public ChildPatient(String name, String surname, String illness, String parentName) {
        super(name, surname, illness);
        this.parentName = parentName;
    }


    @Override
    void showInfo() {
        super.showInfo();
        System.out.println("Valideyn adi : " + parentName);
    }
}
