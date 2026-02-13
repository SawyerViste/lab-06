package com.example.listycity;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;


public class CityListTest {

    public CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    public City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    public void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    public void testAddException() {
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    public void testGetCities() {
        CityList cityList = mockCityList();
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    public void testHasCity() {
        CityList cityList = mockCityList();
        City existingCity = mockCity();
        City nonExistingCity = new City("Vancouver", "British Columbia");

        assertTrue(cityList.hasCity(existingCity));
        assertFalse(cityList.hasCity(nonExistingCity));
    }

    @Test
    public void testDelete() {
        CityList cityList = mockCityList();
        City city = mockCity();

        int initialSize = cityList.countCities();
        cityList.delete(city);

        assertFalse(cityList.hasCity(city));
        assertEquals(initialSize - 1, cityList.countCities());
    }

    @Test
    public void testDeleteException() {
        CityList cityList = mockCityList();
        City city = new City("Nonexistent", "Nowhere");

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    @Test
    public void testCountCities() {
        CityList cityList = new CityList();

        assertEquals(0, cityList.countCities());

        City city1 = new City("Calgary", "Alberta");
        City city2 = new City("Toronto", "Ontario");

        cityList.add(city1);
        cityList.add(city2);

        assertEquals(2, cityList.countCities());

        cityList.delete(city1);
        assertEquals(1, cityList.countCities());
    }


}
