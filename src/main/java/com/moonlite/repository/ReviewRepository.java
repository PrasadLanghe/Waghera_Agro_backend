package com.moonlite.repository;


import org.springframework.data.jpa.repository.JpaRepository;


import com.moonlite.model.Review;


public interface ReviewRepository extends JpaRepository<Review, Long> {
    // you can add custom queries if needed
}
