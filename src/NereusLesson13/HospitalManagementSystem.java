package NereusLesson13;

import javax.print.Doc;
import java.util.Scanner;

public class HospitalManagementSystem {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Doctor doctor = new Doctor();


        Patient[] patients = new Patient[2];

        System.out.println("Hospital Management Systems ");

        String inputContinue = "he";

        int patientCounter = 0 ;


        while (patientCounter < patients.length && inputContinue.equals("he")) {

            System.out.println("\n--- Yeni Xəstənin Məlumatlarını Daxil Edin (Xəstə " + (patientCounter + 1) + ") ---");
            System.out.print("Ad: ");
            String name = scanner.nextLine();
            System.out.print("Soyad: ");
            String surname = scanner.nextLine();
            System.out.print("Xəstəlik: ");
            String illness = scanner.nextLine();


            String patientType ;

            do {
                System.out.println("Xestenin tipi / Ushag / Yetkin");
                patientType = scanner.nextLine();

            }while (!patientType.equalsIgnoreCase("Ushag") && !patientType.equalsIgnoreCase("Yetkin"));

            if (patientType.equalsIgnoreCase("Ushag")) {
                System.out.println("Valideyn adi ");
                String parentName = scanner.nextLine();
                patients[patientCounter] = new ChildPatient(name, surname, illness, parentName);
            }else {
                patients[patientCounter] = new AdultPatient(name, surname, illness);
            }

            System.out.print("Mualice tipini teyin edin -> " + " derman / fizioterapiya : ");
            String treatmentType = scanner.nextLine();
            System.out.print("Mualice meblegini daxil edin : ");
            double treatmentPrice = scanner.nextDouble();
            scanner.nextLine();

            doctor.prescribeTreatment(patients[patientCounter], treatmentType, treatmentPrice);

            patientCounter++;

            if (patientCounter <  patients.length) {
                System.out.println("Bashqa xeste daxil etmek isteyirsiniz ? ");
                System.out.println("he / yox ");
                inputContinue = scanner.nextLine();
            }

        }
        System.out.println("\n ----> Butun Xestelerin Melumatlari <---- ");
        int j = 0 ;
        while (j < patientCounter) {
            patients[j].showInfo();
            j++;
        }
    }
}
