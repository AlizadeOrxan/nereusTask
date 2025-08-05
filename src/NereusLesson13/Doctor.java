package NereusLesson13;

public class Doctor implements IPayment{



    public void prescribeTreatment(Patient patient, String treatmentType, double amount ){

        System.out.println("\n" + patient.getName() +  " " + patient.getSurname() + " uchun mualice teyin edildi");

        if (patient.getIllness().equalsIgnoreCase("Qrip")){
            System.out.println("Xestelik : Qrip - Elave derman mualicesi teyin edildi ");
        } else if (patient.getIllness().equalsIgnoreCase("Bash agrisi")) {
            System.out.println("Xestelik : Bogaz agrisi - Elave Sirop mualicesi teyin edildi ");
        }

        Treatment treatment;

        switch (treatmentType.toLowerCase()) {
            case "derman":
                treatment = new MedicationTreatment(treatmentType, amount);
                break;
            case "fizioterapiya":
                treatment = new PhisioTerapy(treatmentType, amount);
                break;
            default:
                System.out.println("Bele xestelik tipi yoxdur");
                return;
        }

        treatment.startTreatment();
        makePayment(treatment.getPrice());

    }

    @Override
    public void makePayment(double amount) {
        System.out.println("Odenish qebul edildi " + amount + " AZN");

    }
}
