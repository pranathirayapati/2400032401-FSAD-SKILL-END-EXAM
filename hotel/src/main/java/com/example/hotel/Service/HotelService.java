package com.example.hotel.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel.entity.hotel;
import com.example.hotel.repository.HotelRepository;

@Service
public class HotelService {

    @Autowired
    private HotelRepository repo;

    public hotel saveHotel(hotel hotel) {
        return repo.save(hotel);
    }

    public hotel updateHotel(int id, hotel hotel) {

        hotel h = repo.findById(id).get();

        h.setName(hotel.getName());
        h.setStatus(hotel.getStatus());
        h.setDate(hotel.getDate());
        h.setLocation(hotel.getLocation());
        h.setPrice(hotel.getPrice());

        return repo.save(h);
    }
}