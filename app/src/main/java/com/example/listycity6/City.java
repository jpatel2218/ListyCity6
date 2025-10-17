package com.example.listycity6;

/**
 * Represents a city with its name and province.
 */
public class City implements Comparable {

    private String city;
    private String province;

    /**
     * Constructs a new City with the specified name and province.
     *
     * @param city     the name of the city
     * @param province the name of the province
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name.
     *
     * @return the name of the city
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city name.
     *
     * @param city the new name of the city
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the province name.
     *
     * @return the name of the province
     */
    public String getProvince() {
        return province;
    }

    /**
     * Sets the province name.
     *
     * @param province the new name of the province
     */
    public void setProvince(String province) {
        this.province = province;
    }

    /**
     * Gets the city name.
     *
     * @return the name of the city
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Gets the province name.
     *
     * @return the name of the province
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city with another city based on city name.
     *
     * @param o the object to be compared
     * @return a negative integer, zero, or a positive integer as this city's name
     * is less than, equal to, or greater than the specified city's name
     */
    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city1 = (City) o;
        return city.equals(city1.city) && province.equals(city1.province);
    }

    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }
}