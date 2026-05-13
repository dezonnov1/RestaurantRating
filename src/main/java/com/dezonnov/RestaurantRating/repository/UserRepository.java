package com.dezonnov.RestaurantRating.repository;

import com.dezonnov.RestaurantRating.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
