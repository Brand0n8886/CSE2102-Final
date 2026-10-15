package p;

public class CheesePizza implements Pizza {
    //send status of Cheese pizza
    public void prepare() {
        System.out.println("Prepare Cheese Pizza");
    }
    public void bake() {
        System.out.println("Bake Cheese Pizza");
    }
    public void cut() {
        System.out.println("Cut Cheese Pizza");
    }
    public void box() {
        System.out.println("Box Cheese Pizza");
    }
}