// Justina Asiedu

// 22471287

// q2-inheritance

public class Taxi extends Vehicle{
    private final boolean airConditoned;
    public Taxi(String reg, double baseFare,boolean airConditoned){
        super(reg,4,baseFare);
        this.airConditoned = airConditoned;
    }
    @Override
    public double calculateFare(double km){
        double fare= super.calculateFare(km);
        if (airConditoned) {
            fare *= 1.20;
        }
        return fare;
    }
    @Override
    public String getDetails(){
        return super.getDetails() + "|A/C:" + (airConditoned? "Yes":"No");
    }
}

