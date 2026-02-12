public class Car {
    private double fuel;
    private double milesPerGallon;

    public Car(double fuel, double milesPerGallon){
        this.fuel = fuel;
        this.milesPerGallon = milesPerGallon;
    }

    public boolean canMakeTrip(double distance){
        if (distance > milesPerGallon * fuel) return false;
        fuel -= 1/(1/distance * milesPerGallon);
        return true;
    }

}
