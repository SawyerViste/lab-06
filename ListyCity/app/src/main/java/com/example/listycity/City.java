package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City>{
    private String city;
    private String province;
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     * @return
     * city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the province name.
     * @return
     * province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compares cities alphabetically by city name.
     */
    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }

    /**
     * Two cities are equal if both city name and province match.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof City)) return false;

        City other = (City) obj;
        return this.city.equals(other.city) &&
                this.province.equals(other.province);
    }

    /**
     * Generates hash code based on city and province.
     */
    @Override
    public int hashCode() {
        return city.hashCode() + province.hashCode();
    }
}

