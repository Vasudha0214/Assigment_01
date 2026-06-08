package training;

class Course {

    void courseInfo() {
        System.out.println("Course Information");
    }
}

class Science extends Course {

    void scienceSubjects() {
        System.out.println("Physics, Chemistry, Biology");
    }
}

class Commerce extends Course {

    void commerceSubjects() {
        System.out.println("Accounts, Economics");
    }
}

class Arts extends Course {

    void artsSubjects() {
        System.out.println("History, Political Science");
    }
}

public class CourseMain {

    public static void main(String[] args) {

        Science s = new Science();
        s.courseInfo();
        s.scienceSubjects();

        Commerce c = new Commerce();
        c.courseInfo();
        c.commerceSubjects();

        Arts a = new Arts();
        a.courseInfo();
        a.artsSubjects();
    }
}

