package training;

class Camera {

    void capture() {
        System.out.println("Camera Capturing");
    }
}

class DSLCamera extends Camera {

    @Override
    void capture() {
        System.out.println("DSLR Camera Capturing HD Images");
    }
}

public class CameraMain {

    public static void main(String[] args) {

        Camera c = new DSLCamera();

        c.capture();
    }
}