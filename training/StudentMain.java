package training;

class StudentInfo {

    static String collegeName = "ABC College";

    String name;
    int rollNo;

    StudentInfo(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("College: " + collegeName);
    }
}

public class StudentMain {

    public static void main(String[] args) {

        StudentInfo s1 = new StudentInfo("Vasudha", 101);
        StudentInfo s2 = new StudentInfo("Rani", 102);

        s1.display();
        s2.display();
    }
}