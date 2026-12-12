package u;

import c.HybridVehicle;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

import java.beans.Transient;

public class TestHybridVehicle {

    private HybridVehicle car;

    @Before
    public void setUp() {
        car= new HybridVehicle();    
        car.setMilesfromGas(120.0);
        car.setGallonsfromGas(6.0);
        car.setCostPerGallon(3.50);

        car.setElectricMiles(300.0);
        car.setTotalkWh(70.0);
        car.setCostfromkWh(0.24);
    }

// Gasoline Vehicle Tests
    @Test
    public void calcGasMPG() {
       assertEquals(20.0, car.calcGasMPG(), 0.01);
    }
    @Test 
    public void calcGasCost() {
          assertEquals(21.0, car.calcGasCost(), 0.01);
    }

// Electric Vehicle Tests
    @Test
    public void calcMPGe() {
        assertEquals(144.43, car.calcMPGe(), 0.01);
    }

    @Test
    public void calcWhCost() {
        assertEquals(16.8, car.calcWhCost(), 0.01);
    }

    //Hybrid Vehicle Average MPG Test
    @Test
    public void AverageMPG() {
        assertEquals(82.22, car.AverageMPG(), 0.01);
    }
}
