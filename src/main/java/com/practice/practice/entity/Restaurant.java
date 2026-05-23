package com.practice.practice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String address;
    private Long phone_Number;


    public Restaurant(Long id,String name,String address, Long phone_Number) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phone_Number = phone_Number;
    }
    public Restaurant() {
    }



    public void setId(Long id) {
        this.id = id;
    }
    public Long getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    public String getAddress() {
        return address;
    }

    public void setPhone_Number(Long phone_Number) {
        this.phone_Number = phone_Number;
    }
    public Long getPhone_Number() {
        return phone_Number;
    }


    @Override
    public String toString() {
        return "Restaurant{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", phone_Number=" + phone_Number +
                '}';
    }
}
