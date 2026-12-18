// 680610781 ภาณุพงศ์ จันทร์สิงห์
public class Main {
    public static void main(String[] args) {
        int peeNee = 2026;

        // Test 7-parameter constructor
        Patient johnnyBoi = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.printf("Patient BMI: %.2f%n", johnnyBoi.getBMI());
        System.out.println(johnnyBoi.getDetails(peeNee));
        System.out.println();

        // Test invalid height and weight
        Patient jaifoo = new Patient(1, "jaifoo", 2006, 3000, 2000);
        System.out.println(jaifoo.getHeight());
        System.out.println(jaifoo.getDetails(peeNee));
        System.out.printf("Jaifoo BMI: %.2f%n", jaifoo.getBMI());
        System.out.println();

        // Test valid patient
        Patient johnSongPraMan = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
        System.out.println(johnSongPraMan.getDetails(peeNee));
        System.out.println();

        // Test invalid patient
        Patient joeDohnNaJa = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
        System.out.println(joeDohnNaJa.getDetails(peeNee));
        System.out.println();

        // Test invalid blood group and phone
        Patient janeJaaBugBug = new Patient(1003, "Jane Doe", 1995, 165.0, 55.0, "Z", "abc");
        System.out.println("Blood group: " + janeJaaBugBug.getBloodGroup());
        System.out.println("Phone: " + janeJaaBugBug.getPhoneNumber());
        System.out.println();

        // Test invalid currentYear
        int peeAnaKot = 1026;
        System.out.println(johnSongPraMan.getDetails(peeAnaKot));
        System.out.println();

        // Test default constructor
        Patient chaichana = new Patient();
        System.out.println(chaichana.getDetails(peeNee));
        System.out.printf("Default patient BMI: %.2f%n", chaichana.getBMI());
    }
}