package com.moonlite.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.moonlite.model.ComboMenu;


// The Repository now manages the ComboMenu entity
public interface ComboMenuRepository extends JpaRepository<ComboMenu, Long> {
    
    // All standard CRUD methods are inherited for the ComboMenu entity.
}