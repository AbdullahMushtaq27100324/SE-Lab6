package com.example.lab6;

import java.util.Objects;

/**
 * Represents a city with a name.
 *
 * <p>Two {@code City} objects are considered equal if their names match,
 * which allows correct behaviour when using {@link java.util.ArrayList#contains}
 * and related collection operations.</p>
 */
public class City {

    private String cityName;

    /**
     * Constructs a new {@code City} with the specified name.
     *
     * @param cityName the name of the city; must not be {@code null}
     */
    public City(String cityName) {
        this.cityName = cityName;
    }

    /**
     * Returns the name of this city.
     *
     * @return the city name
     */
    public String getCityName() {
        return cityName;
    }

    /**
     * Sets the name of this city.
     *
     * @param cityName the new city name; must not be {@code null}
     */
    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    /**
     * Compares this city to another object for equality.
     *
     * <p>Two cities are equal if and only if their names are equal.
     * This override is required so that value-based comparisons work
     * correctly in collections (e.g., {@link java.util.ArrayList#contains}).</p>
     *
     * @param o the object to compare with
     * @return {@code true} if {@code o} is a {@code City} with the same name,
     *         {@code false} otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city = (City) o;
        return Objects.equals(cityName, city.cityName);
    }

    /**
     * Returns a hash code consistent with {@link #equals(Object)}.
     *
     * <p>Cities with equal names will produce the same hash code.</p>
     *
     * @return the hash code derived from the city name
     */
    @Override
    public int hashCode() {
        return Objects.hash(cityName);
    }

    /**
     * Returns a human-readable string representation of this city.
     *
     * @return a string in the form {@code City{cityName='<name>'}}
     */
    @Override
    public String toString() {
        return "City{cityName='" + cityName + "'}";
    }
}
