package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
// this code was made with alot of LLM help!
/**
 * This is a class that keeps track of a list of city objects.
 */
public class CityList {

    /** The internal list that holds city objects. */
    private List<City> cities = new ArrayList<>();

    /**
     * This adds a city to the list if the city does not exist.
     *
     * @param city
     *     This is a candidate city to add.
     * @throws IllegalArgumentException if the city already exists in the list.
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * This returns a sorted list of cities.
     *
     * @return Return the sorted list.
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Checks whether a given city is present in the list.
     * Equality is determined by the {@link City#equals(Object)} method,
     * which compares both city name and province name.
     *
     * @param city The city to search for.
     * @return {@code true} if the city exists in the list; {@code false} otherwise.
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes a city from the list if it exists.
     * Equality is determined by the {@link City#equals(Object)} method.
     *
     * @param city The city to remove.
     * @throws IllegalArgumentException if the city does not exist in the list.
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * Returns the total number of cities currently in the list.
     *
     * @return The count of cities in the list.
     */
    public int countCities() {
        return cities.size();
    }
}

