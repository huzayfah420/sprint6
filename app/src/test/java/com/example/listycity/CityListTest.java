package com.example.listycity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    /**
     * Creates and returns a mock CityList with one city pre-added.
     *
     * @return A CityList containing one mock city.
     */
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    /**
     * Creates and returns a mock City object.
     *
     * @return A City representing Edmonton, Alberta.
     */
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    /**
     * Tests that the add() method correctly adds cities to the list.
     * Verifies the size increases and the list contains the added city.
     */
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    /**
     * Tests that adding a duplicate city throws an IllegalArgumentException.
     */
    @Test
    void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    /**
     * Tests that getCities() returns cities in sorted (lexicographic) order by city name.
     */
    @Test
    void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1 (Charlottetown < Edmonton)
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    /**
     * Tests that hasCity() returns true when the city is in the list
     * and false when it is not.
     * Relies on City.equals() comparing by value (city name + province).
     */
    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        // A new City object with the same values should be found (equals by value)
        assertTrue(cityList.hasCity(new City("Edmonton", "Alberta")));
        // A city not in the list should not be found
        assertFalse(cityList.hasCity(new City("Vancouver", "British Columbia")));
    }

    /**
     * Tests that delete() removes a city that exists in the list.
     */
    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City city = new City("Edmonton", "Alberta");
        assertTrue(cityList.hasCity(city));
        cityList.delete(city);
        assertFalse(cityList.hasCity(city));
        assertEquals(0, cityList.getCities().size());
    }

    /**
     * Tests that delete() throws an IllegalArgumentException
     * when trying to remove a city that does not exist in the list.
     */
    @Test
    void testDeleteException() {
        CityList cityList = mockCityList();
        City city = new City("Vancouver", "British Columbia");
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    /**
     * Tests that countCities() returns the correct number of cities in the list.
     */
    @Test
    void testCountCities() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities());
        cityList.add(new City("Edmonton", "Alberta"));
        assertEquals(1, cityList.countCities());
        cityList.add(new City("Calgary", "Alberta"));
        assertEquals(2, cityList.countCities());
        cityList.delete(new City("Edmonton", "Alberta"));
        assertEquals(1, cityList.countCities());
    }
}

