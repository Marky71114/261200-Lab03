//680610802 Arraya Micheli

public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group, e.g. "A"
    private String phoneNumber; // patient's phone number, e.g. "123-456-7890"

    // Invalid birthYear, height and weight are replaced by default values, not rejected.
    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = name;

        if (birthYear >= 1900 && birthYear <= 2026) {   // this year is 2026
            this.birthYear = birthYear;
        } else {
            this.birthYear = 2000;
        }

        if (height >= 30 && height <= 300) {            // valid height range 30-300 cm
            this.height = height;
        } else {
            this.height = 160;                          // average Thai height
        }

        if (weight >= 0.5 && weight <= 500) {           // valid weight range 0.5-500 kg
            this.weight = weight;
        } else {
            this.weight = 60;                           // average Thai weight
        }

        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
    }

    // Blood group and phone number not provided -> "Unknown"
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // Nothing provided: id = 999, name = "Unknown", birthYear = 2026,
    // default height and weight
    public Patient() {
        this(999, "Unknown", 2026, 160, 60);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return this.name;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int getAge(int currentYear) {
        if (this.birthYear >= 1900 && this.birthYear <= currentYear) {
            return currentYear - this.birthYear;
        }
        return -1;                              // -1 means the age cannot be determined
    }

    // BMI = weight (kg) / height (m)^2
    public double getBMI() {
        double heightInMeters = this.height / 100;
        return this.weight / (heightInMeters * heightInMeters);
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