package com.example.hotel.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.hotel.entity.hotel;
import com.example.hotel.Service.HotelService;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    private HotelService service;

    @PostMapping("/add")
    public hotel addHotel(@RequestBody hotel hotel) {
        return service.saveHotel(hotel);
    }

    @PutMapping("/update/{id}")
    public hotel updateHotel(@PathVariable int id,
                             @RequestBody hotel hotel) {
        return service.updateHotel(id, hotel);
    }
}