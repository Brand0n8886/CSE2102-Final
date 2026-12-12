package c;

public class CarRunner {
// A "main" class CarRunner should instantiate a HybridVehicle class instance. 
// The CarRunner should calculate the following examples:
// 1. The MPG when in fully gas mode
// 2. The MPGe when in fully electric mode
// 3. The average MPG (MPG + MPGe)/2 when in half-gas/half-electric hybrid mode Assuming gasoline 
// costs $3.50/gallon and 1 kWh costs $0.24.
// As an example, suppose in fully electric mode, your car travels 300 miles using 70 kWh. 
// The MPGe is computed as 300 miles/ 70 kWh x 33.7 kWh / 1 gallon = 144.43 MPGe.
    public static void main(String[] args) {

        HybridVehicle car = new HybridVehicle();

        car.setMilesfromGas(120.0);
        car.setGallonsfromGas(6.0);
        car.setCostPerGallon(3.50);

        car.setElectricMiles(300.0);
        car.setTotalkWh(70.0);
        car.setCostfromkWh(0.24);

        // The MPG when in fully gas mode 
        double mpg = car.calcGasMPG();
        double cost = car.calcGasCost();
        System.out.println("Full Gas MPG: " + mpg);
        //System.out.println("Gas Cost: " + cost);

        //The MPGe when in fully electric mode
        double mpge = car.calcMPGe();
        System.out.println("Full Electric MPGe: " + mpge);

        //The average MPG (MPG + MPGe)/2 when in half-gas/half-electric hybrid mode
        System.out.println("Average MPG (Gas + Electric)/2: " + car.AverageMPG());
    }

}

