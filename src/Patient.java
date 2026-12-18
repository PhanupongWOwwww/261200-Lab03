// 680610781 ภาณุพงศ์ จันทร์สิงห์
public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group (A, B, AB, O)
    private String phoneNumber; // patient's phone number (e.g. 123-456-7890)

    // Main constructor: all other constructors chain to this one
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;

        if (name != null && !name.trim().isEmpty())
            this.name = name;
        else
            this.name = "Unknown"; // default name

        if (birthYear <= 2026) // this year is 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000; // assume default birth year is 2000

        if (30 <= height && height <= 300) // valid height range 30-300 cm
            this.height = height;
        else
            this.height = 160; // average Thai height

        if (0.5 <= weight && weight <= 500) // valid weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60; // average Thai weight

        if (isValidBloodGroup(bloodGroup))
            this.bloodGroup = bloodGroup.toUpperCase();
        else
            this.bloodGroup = "Unknown"; // default blood group

        if (isValidPhoneNumber(phoneNumber))
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "Unknown"; // default phone number
    }

    // Old constructor (kept for compatibility): chains to the main constructor
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // Default constructor: id = 999, name = "Unknown", yob = 2026, default height and weight
    public Patient() {
        this(999, "Unknown", 2026, 160, 60);
    }

    // ---------- Validation helpers ----------
    private static boolean isValidBloodGroup(String bloodGroup) {
        if (bloodGroup == null)
            return false;
        String bg = bloodGroup.toUpperCase();
        return bg.equals("A") || bg.equals("B") || bg.equals("AB") || bg.equals("O");
    }

    private static boolean isValidPhoneNumber(String phoneNumber) {
        // digits and dashes only, e.g. 123-456-7890 or 0812345678
        return phoneNumber != null && phoneNumber.matches("[0-9\\-]{9,15}");
    }

    // ---------- Getters ----------
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getBirthYear() {
        return birthYear;
    }
    public double getHeight() {
        return height;
    }
    public double getWeight() {
        return weight;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    // ---------- Methods ----------
    public int getAge(int currentYear) {
        if (currentYear > 2000) // assumption: the system is used after 2000
            return currentYear - birthYear;
        return -1; // -1 is our flag
    }

    // BMI = weight (kg) / (height (m))^2 ; height is stored in cm so convert to m
    public double getBMI() {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone: " + phoneNumber;
    }
}