public class FareCalculator {

    public static int calculateFare(String vehicle,int distance){

        int rate = 0;

        if(vehicle.equals("Auto"))
            rate = 5;

        if(vehicle.equals("Cab"))
            rate = 10;

        if(vehicle.equals("Bike"))
            rate = 4;

        if(vehicle.equals("Bus"))
            rate = 2;

        return rate * distance;
    }
}