public class ScholarshipStudent extends Student {

    private double bonus;

    public ScholarshipStudent(String name, String surname, double gpa, double bonus) {
        super(name, surname, gpa);
        this.bonus = bonus;
    }

    @Override
    public double getPaymentAmount() {
        if (gpa > 2.67) {
            return 36660.00 + bonus;
        }
        return 0;
    }

    @Override
    public String toString() {
        return "Scholarship Student: " + super.toString();
    }
}
