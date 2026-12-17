package p;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

import java.beans.Transient;

public class PizzaStoreTest {

    static class NewPizza implements Pizza {
	    boolean prepared, baked, cut, boxed;
	    public void prepare() {prepared=true; }
	    public void bake() {baked=true; }
	    public void cut() {cut=true; }
	    public void box() {boxed=true; }
    }

    static class NewPizzaFactory extends PizzaFactory {
	    PizzaType lastType;
	    NewPizza lastPizza;
    
        @Override 
        public Pizza createPizza (PizzaType type){
//          System.out.println("New called with: "+ type);
            lastType=type;
            lastPizza = new NewPizza();
            return lastPizza;
        }
    }
private NewPizzaFactory factory;
private PizzaStore store;

@Before
    public void setup(){
        factory = new NewPizzaFactory();
        store = new PizzaStore(factory);
    }

@Test
    //steps followed
    public void orderPizza_steps() { 
	    store.orderPizza (PizzaType.Cheese);
	    assertTrue (factory.lastPizza.prepared);
	    assertTrue (factory.lastPizza.baked);
	    assertTrue (factory.lastPizza.cut);
	    assertTrue (factory.lastPizza.boxed);
    }

@Test
    //order GreekPizza
    public void orderPizza_greek() { 
	    store.orderPizza (PizzaType.Greek);
	    assertEquals (PizzaType.Greek, factory.lastType);
	    assertTrue (factory.lastPizza.prepared);
	    assertTrue (factory.lastPizza.baked);
	    assertTrue (factory.lastPizza.cut);
	    assertTrue (factory.lastPizza.boxed);
    }

@Test
    //any input including an empty return
    public void nothing() {
        String userinput = "";
        boolean found = false;
        for (PizzaType pizza : PizzaType.values()) {
            if (pizza.name().equalsIgnoreCase(userinput)){
                found = true;
                break;
            }
        }
    assertFalse ("Choice not available.", found);
    }
}


//javac -d out *.java
//java -cp out PizzaStore

// javac -cp .:junit-4.13.2.jar:hamcrest-core-1.3.jar -d out *.java
// java -cp out:junit-4.13.2.jar:hamcrest-core-1.3.jar org.junit.runner.JUnitCore PizzaStoreTest

