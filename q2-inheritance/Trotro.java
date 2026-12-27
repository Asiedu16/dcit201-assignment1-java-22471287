// Justina Asiedu

// 22471287

// q2-inheritance

public class Trotro extends Vehicle {
    private final String route;

    public Trotro(String registrationNumber,int capacity,double basefare, String route) {
        super(registrationNumber,capacity,basefare);
        this.route = route;
    }
    @Override
    public double calculateFare(double km){
        return baseFare + 0.80*km;
    }
    @Override
    public String getDetails() {
        return super.getDetails() +"|Route:"+route;
    }

}
