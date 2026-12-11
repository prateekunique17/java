
class Learner {
    String learnerId;
    String name;
    double courseFee;
    double amountPaid;
    int[] attendance; // 1 = present, 0 = absent, for 7 sessions

    public Learner(String learnerId, String name, double courseFee, double amountPaid, int[] attendance) {
        this.learnerId = learnerId;
        this.name = name;
        this.courseFee = courseFee;
        this.amountPaid = amountPaid;
        this.attendance = attendance;
    }

    public double calculatePendingFee() {
        return courseFee - amountPaid;
    }

    public double calculateAttendancePercentage() {
        int present = 0;
        for (int a : attendance) {
            present += a;
        }
        return (present * 100.0) / attendance.length;
    }

    public String isCertificateEligible() {
        if (calculatePendingFee() > 0) {
            return "Not Eligible (fee pending)";
        } else if (calculateAttendancePercentage() < 75) {
            return "Not Eligible (attendance shortage)";
        } else {
            return "Eligible";
        }
    }

    public void displayReport() {
        System.out.println("LEARNER REPORT");
        System.out.println("ID: " + learnerId);
        System.out.println("Name: " + name);
        System.out.printf("Pending Fee: Rs. %.2f%n", calculatePendingFee());
        System.out.printf("Attendance: %.2f%%%n", calculateAttendancePercentage());
        System.out.println("Certificate Eligibility: " + isCertificateEligible());
    }
}
