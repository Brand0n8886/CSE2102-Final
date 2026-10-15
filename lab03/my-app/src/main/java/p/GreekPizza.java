package p;

public class GreekPizza implements Pizza {
    //send status of Greek pizza
    public void prepare() {
        System.out.println("Prepare Greek Pizza");
    }
    public void bake() {
        System.out.println("Bake Greek Pizza");
    }
    public void cut() {
        System.out.println("Cut Greek Pizza");
    }
    public void box() {
        System.out.println("Box Greek Pizza");
    }
}