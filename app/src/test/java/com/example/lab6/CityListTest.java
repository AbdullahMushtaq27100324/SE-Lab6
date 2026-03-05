package com.example.lab6;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * JUnit 4 unit tests for {@link CityList}.
 *
 * Covers hasCity(), delete(), and countCities().
 */
public class CityListTest {

    private CityList cityList;
    private City edmonton;
    private City calgary;

    /** Set up a fresh CityList with one city before each test. */
    @Before
    public void setUp() {
        cityList = new CityList();
        edmonton = new City("Edmonton");
        calgary  = new City("Calgary");
        cityList.add(edmonton);
    }

    // ── hasCity ──────────────────────────────────────────────────────────────

    /** A city that was added should be found. */
    @Test
    public void testHasCityReturnsTrueForExistingCity() {
        assertTrue(cityList.hasCity(edmonton));
    }

    /** A city that was never added should not be found. */
    @Test
    public void testHasCityReturnsFalseForMissingCity() {
        assertFalse(cityList.hasCity(calgary));
    }

    /**
     * A new City object with the same name as an existing one must still
     * be found – this verifies that equals() / hashCode() work by value.
     */
    @Test
    public void testHasCityUsesValueEqualityNotReference() {
        City anotherEdmonton = new City("Edmonton");
        assertTrue(cityList.hasCity(anotherEdmonton));
    }

    // ── delete ───────────────────────────────────────────────────────────────

    /** After deleting a city it must no longer be in the list. */
    @Test
    public void testDeleteRemovesCityFromList() {
        cityList.delete(edmonton);
        assertFalse(cityList.hasCity(edmonton));
    }

    /** Deleting a city that is not in the list must throw IllegalArgumentException. */
    @Test(expected = IllegalArgumentException.class)
    public void testDeleteThrowsExceptionForAbsentCity() {
        cityList.delete(calgary);   // calgary was never added
    }

    // ── countCities ──────────────────────────────────────────────────────────

    /** A brand-new list should report zero cities. */
    @Test
    public void testCountCitiesOnEmptyList() {
        CityList emptyList = new CityList();
        assertEquals(0, emptyList.countCities());
    }

    /** Count must reflect all cities that have been added. */
    @Test
    public void testCountCitiesAfterAddingMultiple() {
        cityList.add(calgary);
        assertEquals(2, cityList.countCities());
    }

    /** Count must decrease by one after a successful delete. */
    @Test
    public void testCountCitiesDecreasesAfterDelete() {
        cityList.delete(edmonton);
        assertEquals(0, cityList.countCities());
    }
}
