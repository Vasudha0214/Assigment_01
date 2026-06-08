package training;

class Hospital {

    void emergencyService() {
        System.out.println("24/7 Emergency Service Available");
    }
}

class CityHospital extends Hospital {

    @Override
    void emergencyService() {

        super.emergencyService();

        System.out.println("City Hospital Emergency Team Ready");
    }
}

public class HospitalMain {

    public static void main(String[] args) {

        CityHospital c = new CityHospital();

        c.emergencyService();
    }
}