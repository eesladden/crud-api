package com.unusual_animals_crud_api.unusual_animals_crud_api.animal;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UnusualAnimalRepository extends JpaRepository<UnusualAnimal, Long> {
    // Custom query to get animals with names beginning with a specific letter (non case sensitive)
    @Query("SELECT a FROM UnusualAnimal a WHERE LOWER(a.name) LIKE CONCAT(LOWER(:letter), '%')")
    List<UnusualAnimal> findAnimalsByNameStartingWithIgnoreCase(String letter);
    // Custom query to find animals who live in any body of water (non case sensitive)
    @Query("SELECT a FROM UnusualAnimal a WHERE LOWER(a.habitat) LIKE 'river' OR LOWER(a.habitat) LIKE 'lake' OR LOWER(a.habitat) LIKE 'ocean' OR LOWER(a.habitat) LIKE 'sea' OR LOWER(a.habitat) LIKE 'pond' OR LOWER(a.habitat) LIKE 'freshwater' OR LOWER(a.habitat) LIKE 'saltwater'")
    List<UnusualAnimal> findAnimalsLivingInWater();
    // Custom query to find animals whose names contain a specific substring (non case sensitive)
    @Query("SELECT a FROM UnusualAnimal a WHERE LOWER(a.name) LIKE CONCAT('%', LOWER(:substring), '%')")
    List<UnusualAnimal> findAnimalsByNameContainingIgnoreCase(String substring);
    
}