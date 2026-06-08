package training;

class University {

    static String country = "India";

    String universityName;

    University(String universityName) {
        this.universityName = universityName;
    }

    void display() {
        System.out.println("University: " + universityName);
        System.out.println("Country: " + country);
    }
}

public class UniversityMain {

    public static void main(String[] args) {

        University u1 = new University("JNTU");
        University u2 = new University("OU");

        u1.display();
        u2.display();
    }
}