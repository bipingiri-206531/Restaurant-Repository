package com.practice.practice.controller;

import com.practice.practice.entity.Restaurant;
import com.practice.practice.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/check")
public class RestaurantController {

    @Autowired
    RestaurantService restaurantService;

    @GetMapping("/check1")
    public String check1() {
        return "You are not forgetting any think ";
    }

    @GetMapping("/check2")
    public String check2() {
        return " Learn your best Bipin we are with you";
    }

    @GetMapping("/check3")
    public String check3() {
        return "You will be get job very quickly";
    }

    @PostMapping("/create")
    public Restaurant saveRestaurant(@RequestBody Restaurant restaurant) {
        return restaurantService.setRestaurantRepository(restaurant);
    }

    @GetMapping("/getRestaurant")
    public List<Restaurant> getRestaurant() {
        return restaurantService.getAllRes();
    }


    @GetMapping("/{id}")
    public Restaurant getById(@PathVariable Long id) {
        return restaurantService.getOneRestaurant(id);
    }

    @PutMapping("/{id}")
    public Restaurant upDate(@PathVariable Long id,@RequestBody Restaurant restaurant) {
        return restaurantService.setRestaurantRepository(restaurant);
    }

    @DeleteMapping("/{id}")
    public String RemoveRestaurant(@PathVariable Long id) {
        restaurantService.deleteRestaurant(id);
        return "Restaurant remove successfully";
    }
}
