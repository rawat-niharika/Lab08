package com.example.lab08;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

public class CustomListTest {

    public CustomList MockCityList() {
        return new CustomList(new ArrayList<>());
    }

    /**
     * Test for addCity() method
     */
    @Test
    public void addCityTest() {
        CustomList list = MockCityList();
        int listSize = list.getCount();
        list.addCity(new City("Estevan", "SK"));
        assertEquals(listSize + 1, list.getCount());
    }
    /**
     * Test for hasCity() method
     */
    @Test
    public void testHasCity() {
        CustomList list = MockCityList();
        City calgary = new City("Calgary", "AB");
        list.addCity(calgary);
        // will fail initially before hasCity() is implemented
        assertTrue(list.hasCity(calgary));
    }

}
