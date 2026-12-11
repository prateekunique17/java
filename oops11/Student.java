
class Student {
    int rollNumber;
    String name;
    double marks;
    double attendance;
    String result;

    // Reads/assigns the values of a Student object
    public void assignData(int rollNumber, String name, double marks, double attendance) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    // Determines pass/fail status based on marks
    public void calculateResult() {
        if (marks >= 40) {
            result = "PASS";
        } else {
            result = "FAIL";
        }
    }

    // Prints the object state
    public void displayProfile() {
        System.out.println(rollNumber + " - " + name + " - Marks: " + (int) marks
                + " - Attendance: " + (int) attendance + "% - " + result);
    }
}
