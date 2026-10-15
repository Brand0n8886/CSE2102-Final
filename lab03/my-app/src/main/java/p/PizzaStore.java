package p;

import java.util.Scanner;
public class PizzaStore {
    
    private PizzaFactory factory;
    
    public PizzaStore(PizzaFactory factory) {
        this.factory = factory;
    }

    public void orderPizza(PizzaType type) {
        Pizza pizza = factory.createPizza(type);
            pizza.prepare();
            pizza.bake();
            pizza.cut();
            pizza.box();
        
}  
    public static void main(String[] args) {
    PizzaStore store = new PizzaStore(new PizzaFactory());
//get details of what pizza required
        System.out.println("Welcome to the Pizza Store Ordering System");
        System.out.println ("Choose available type of pizza: Cheese, Pepperoni, Greek, GlutenFree"); 
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().trim();   

//is it one of the four available types of pizza? If not, print error message and exit
        boolean found = false; 
        for (PizzaType pizza : PizzaType.values()) {
            if (pizza.name().equalsIgnoreCase(input)) {
                store.orderPizza(pizza);
                found = true;
                break;
                }
            
            } 
            if (!found){System.out.println("Choice not available.");}
        scanner.close();  
    }

}                

//Keep all files in the same directory but compile to out directory
//javac -d out *.java
//java -cp out PizzaStore