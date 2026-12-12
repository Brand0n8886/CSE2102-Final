package c;

//change to below when Gas is complete and begin work on Electric
//public class HybridVehicle implements Gasolinelnterface, ElectricInterface{

//using this now to test Gas 
public class HybridVehicle implements Gasolinelnterface, ElectricInterface {


 // A HybridVehicle class should implement both interfaces. 
 // You should add set/get method stubs for the 
 // cost per gallon and
 // cost per kWh in the appropriate interfaces.

 //Variable defintions for gasoline vehicle
    double MilesfromGas;
    double GallonsfromGas;
    double GallonCostfromGas;

//Gasoline vehicle efficiency
    public void setMilesfromGas (double miles) {MilesfromGas=miles;}
    public void setGallonsfromGas (double gallons) {GallonsfromGas=gallons;}
    public void setCostPerGallon (double cost) {GallonCostfromGas=cost;}

    public double calcGasMPG() {return MilesfromGas / GallonsfromGas;}
    public double calcGasCost() {return GallonsfromGas * GallonCostfromGas;}

 //Variable definitions for electric vehicle
    double ElectricMiles;
    double TotalkWh;
    double CostfromkWh;

//Electric vehicle efficiency
    public void setElectricMiles (double miles) {ElectricMiles=miles;}
    public void setTotalkWh (double wh) {TotalkWh=wh;}
    public void setCostfromkWh (double cost) {CostfromkWh=cost;}

    public double calcMPGe() {return (ElectricMiles / TotalkWh) * 33.7;}
    public double calcWhCost() {return TotalkWh * CostfromkWh;}


    //Average
    public double AverageMPG() { return (calcGasMPG() + calcMPGe()) / 2; }


    // public void main(String[] args) {
    //     HybridVehicle myDreamCar = new HybridVehicle();
    //     myDreamCar.setMilesfromGas(100.0);
    // }
}
