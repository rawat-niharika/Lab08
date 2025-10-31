package com.example.lab08;

import java.util.ArrayList;
import java.util.List;

public class CustomList {
    private List<City> cities;

    // constructor for testing
    public CustomList(List<City> cities) {
        this.cities = cities;
    }

    public CustomList() {
        this.cities = new ArrayList<>();
    }

    // return number of cities
    public int getCount() {
        return cities.size();
    }

    // add a city to the list
    public void addCity(City city) {
        cities.add(city);
    }

    // check if a city exists in the list
    public boolean hasCity(City city) {
        return cities.contains(city);
    }
}
