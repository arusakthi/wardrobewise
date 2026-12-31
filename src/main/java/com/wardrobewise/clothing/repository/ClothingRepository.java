package com.wardrobewise.clothing.repository;

import com.wardrobewise.clothing.entity.Clothing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClothingRepository
        extends JpaRepository<Clothing, Long> {

}