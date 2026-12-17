package p;

public class GlutenFreePizza implements Pizza {
    //send status of GlutenFree pizza
    public void prepare() {
        System.out.println("Prepare GlutenFree Pizza");
    }
    public void bake() {
        System.out.println("Bake GlutenFree Pizza");
    }
    public void cut() {
        System.out.println("Cut GlutenFree Pizza");
    }
    public void box() {
        System.out.println("Box GlutenFree Pizza");
    }
}
