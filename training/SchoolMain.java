package training;

class School {

    String name = "St. Mary's School";

    School() {
        System.out.println(name);
    }

    void showLocation() {
        System.out.println("This School is based out of Kolkata");
    }
}

public class SchoolMain {

    public static void main(String[] args) {

        School s = new School();

        s.showLocation();
    }
}