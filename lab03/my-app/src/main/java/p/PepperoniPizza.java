package p;

public class PepperoniPizza implements Pizza {
    //send status of Pepperoni pizza
    public void prepare() {
        System.out.println("Prepare Pepperoni Pizza");
    }
    public void bake() {
        System.out.println("Bake Pepperoni Pizza");
    }
    public void cut() {
        System.out.println("Cut Pepperoni Pizza");
    }
    public void box() {
        System.out.println("Box Pepperoni Pizza");
    }
}


