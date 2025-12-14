package MyHashMap;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CarMapTest {

    private CarMap carMap;

    @Before
    public void setUp() throws Exception {
        carMap = new CarHashMap();
    }

    @Test
    public void whenPut100Elements() {
        for (int i = 0; i < 100; i++) {
            CarOwner carOwner = new CarOwner(i, "Name" + i, "LastName" + i);
            Car car = new Car("Brand" + i, i);
            carMap.put(carOwner, car);
        }
        assertEquals(100, carMap.size());
    }


    @Test
    public void methodGet() {
        for (int i = 0; i < 100; i++) {
            CarOwner carOwner = new CarOwner(i, "Name" + i, "LastName" + i);
            Car car = new Car("Brand" + i, i);
            carMap.put(carOwner, car);
        }
        CarOwner key = new CarOwner(50, "Name50", "LastName50");
        Car value = carMap.get(key);
        String expectedCarBrand = "Brand50";
        assertEquals(expectedCarBrand, value.getBrand());
    }


    @Test
    public void removeReturn() {
        for (int i = 0; i < 10; i++) {
            CarOwner carOwner = new CarOwner(i, "Name" + i, "LastName" + i);
            Car car = new Car("Brand" + i, i);
            carMap.put(carOwner, car);
        }
        assertEquals(10, carMap.size());
        CarOwner elementForDeleting = new CarOwner(5, "Name5", "LastName5");
        assertTrue(carMap.remove(elementForDeleting));
        assertEquals(9, carMap.size());
        assertFalse(carMap.remove(elementForDeleting));
    }

}