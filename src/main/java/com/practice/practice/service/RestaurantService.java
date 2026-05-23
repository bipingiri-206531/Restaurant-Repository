package com.practice.practice.service;

import com.practice.practice.entity.Restaurant;
import com.practice.practice.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantService {

    @Autowired
    RestaurantRepository restaurantRepository;

    // get restaurant
    public List<Restaurant> getAllRes() {
        return restaurantRepository.findAll();
    }

    //public setRestaurant
    public Restaurant getOneRestaurant(Long id) {
       return restaurantRepository.findById(id).orElse(null);
    }

    //Set restaurant
    public Restaurant setRestaurantRepository(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    //Remove restaurant
    public void deleteRestaurant(Long id) {
        restaurantRepository.deleteById(id);
    }
}
