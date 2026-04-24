package com.dezonnov.RestaurantRating.service;

import com.dezonnov.RestaurantRating.entity.Guest;
import com.dezonnov.RestaurantRating.repository.GuestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GuestService {
    private final GuestRepository guestRepository;

    public Guest save(Guest guest) {
        return guestRepository.save(guest);
    }

    public boolean remove(Long id) {
        return guestRepository.remove(id);
    }

    public List<Guest> findAll() {
        return guestRepository.findAll();
    }
}
