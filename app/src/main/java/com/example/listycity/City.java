package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    /** The name of the city. */
    private String city;

    /** The name of the province the city belongs to. */
    private String province;

    /**
     * Constructs a new City with the given city name and province.
     *
     * @param city     The name of the city.
     * @param province The name of the province.
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city.
     *
     * @return The city name.
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Returns the name of the province.
     *
     * @return The province name.
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city lexicographically by city name.
     *
     * @param o The other city object to compare to.
     * @return A negative integer, zero, or a positive integer as this city name
     *         is less than, equal to, or greater than the specified city name.
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName()); // this.city refers to the city name
    }

    /**
     * Checks whether this city is equal to another object.
     * Two cities are considered equal if they have the same city name and province name.
     *
     * @param o The object to compare with.
     * @return {@code true} if the given object is a City with the same city name
     *         and province name; {@code false} otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City other = (City) o;
        return city.equals(other.city) && province.equals(other.province);
    }

    /**
     * Returns a hash code value for this city, consistent with {@link #equals(Object)}.
     *
     * @return A hash code derived from the city name and province name.
     */
    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }
}


