package com.example.lab6;

import java.util.ArrayList;

/**
 * Manages an ordered list of {@link City} objects.
 *
 * <p>Provides operations to add, remove, search, and count cities.
 * All equality checks rely on {@link City#equals(Object)}, which compares
 * cities by name rather than by reference.</p>
 */
public class CityList {

    private ArrayList<City> cities;

    /**
     * Constructs a new, empty {@code CityList}.
     */
    public CityList() {
        cities = new ArrayList<>();
    }

    /**
     * Adds a city to the end of this list.
     *
     * @param city the {@link City} to add; must not be {@code null}
     */
    public void add(City city) {
        cities.add(city);
    }

    /**
     * Returns whether the specified city belongs in this list.
     *
     * <p>Membership is determined using {@link City#equals(Object)}, so two
     * {@code City} objects with the same name are treated as the same city.</p>
     *
     * @param city the {@link City} to look for; must not be {@code null}
     * @return {@code true} if the list contains a city equal to {@code city},
     *         {@code false} otherwise
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes the specified city from this list.
     *
     * <p>If the city is present it is removed; if it is not present an
     * {@link IllegalArgumentException} is thrown so the caller knows the
     * operation could not be completed.</p>
     *
     * @param city the {@link City} to remove; must not be {@code null}
     * @throws IllegalArgumentException if {@code city} is not in the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException("City not found in list: " + city.getCityName());
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities currently in this list.
     *
     * @return the count of cities; never negative
     */
    public int countCities() {
        return cities.size();
    }

    /**
     * Returns the underlying {@link ArrayList} of cities.
     *
     * @return the list of {@link City} objects
     */
    public ArrayList<City> getCities() {
        return cities;
    }
}
