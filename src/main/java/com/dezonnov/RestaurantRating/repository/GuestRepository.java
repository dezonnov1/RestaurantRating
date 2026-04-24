package com.dezonnov.RestaurantRating.repository;

import com.dezonnov.RestaurantRating.entity.Guest;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class GuestRepository {
    private final List<Guest> guests = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1L);

    public Guest save(Guest guest) {
        if (guest.getId() == null) {
            guest.setId(nextId.getAndIncrement());
        }
        guests.add(guest);
        return guest;
    }

    public boolean remove(Long id) {
        return guests.removeIf(v -> v.getId().equals(id));
    }

    public List<Guest> findAll() {
        return new ArrayList<>(guests);
    }

    public Optional<Guest> findById(Long id) {
        return guests.stream()
                .filter(v -> v.getId().equals(id))
                .findFirst();
    }
}
