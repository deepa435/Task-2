package studentscorelogger;

public class StudentScore {
	 String name;
     String rollNumber;
     int marks;

    public StudentScore(String name, String rollNumber, int marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String toCsvLine() {
        return name + "," + rollNumber + "," + marks;
    }
}