package p;

public class PizzaFactory {

    public Pizza createPizza(PizzaType type) {
    switch(type) {
            case Cheese: return new CheesePizza();
            case Greek: return new GreekPizza();
            case Pepperoni: return new PepperoniPizza();
            case GlutenFree: return new GlutenFreePizza();
            default:
                return null;
        }
    }

}