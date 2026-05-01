package com.dezonnov.RestaurantRating.repository;

import com.dezonnov.RestaurantRating.entity.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1L);

    public User save(User user) {
        if (user.getId() == null) {
            user.setId(nextId.getAndIncrement());
        }
        users.add(user);
        return user;
    }

    public boolean remove(Long id) {
        return users.removeIf(v -> v.getId().equals(id));
    }

    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    public Optional<User> findById(Long id) {
        return users.stream()
                .filter(v -> v.getId().equals(id))
                .findFirst();
    }
}
