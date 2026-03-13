package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.repository.RestaurantRepository;

@Service
public class RestaurantService 
{
    @Autowired
    private RestaurantRepository restaurantRepository;

    // Add Restaurant
    public Restaurant addRestaurant(Restaurant r)
    {
        return restaurantRepository.save(r);
    }

    // Get All Restaurants
    public List<Restaurant> getRestaurants()
    {
        return restaurantRepository.findAll();
    }
}