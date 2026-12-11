

class Student {
    int rollNumber;
    String name;
    int[] marks;
    int attendance;

    public Student(int rollNumber, String name, int[] marks, int attendance) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    public int calculateTotal() {
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        return total;
    }

    public double calculateAverage() {
        return (double) calculateTotal() / marks.length;
    }

    public String getResult() {
        return calculateAverage() >= 40 ? "PASS" : "FAIL";
    }

    public String getAttendanceStatus() {
        return attendance >= 75 ? "Satisfactory" : "Shortage";
    }

    public void displayReport() {
        System.out.printf("%d %s - Total: %d, Average: %.2f, Result: %s, Attendance: %s%n",
                rollNumber, name, calculateTotal(), calculateAverage(), getResult(), getAttendanceStatus());
    }
}
