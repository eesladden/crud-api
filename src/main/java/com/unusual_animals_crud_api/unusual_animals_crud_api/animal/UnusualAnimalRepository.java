package com.unusual_animals_crud_api.unusual_animals_crud_api.animal;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UnusualAnimalRepository extends JpaRepository<UnusualAnimal, Long> {

    List<UnusualAnimal> getAnimalsByName(String name);
    List<UnusualAnimal> getAnimalsByFamily(String family);
    List<UnusualAnimal> getAnimalsByGenus(String genus);
    List<UnusualAnimal> getAnimalsBySpecies(String species);
    List<UnusualAnimal> getAnimalsByHabitat(String habitat);
    List<UnusualAnimal> getAnimalsByDiet(String diet);

    // Custom query to get animals with names beginning with a specific letter (non case sensitive)
    @Query("SELECT a FROM UnusualAnimal a WHERE LOWER(a.name) LIKE CONCAT(LOWER(:letter), '%')")
    List<UnusualAnimal> findAnimalsByNameStartingWithIgnoreCase(String letter);
    // Custom query to find animals who live in any body of water (non case sensitive)
    @Query("SELECT a FROM UnusualAnimal a WHERE LOWER(a.habitat) LIKE 'river' OR LOWER(a.habitat) LIKE 'lake' OR LOWER(a.habitat) LIKE 'ocean' OR LOWER(a.habitat) LIKE 'sea' OR LOWER(a.habitat) LIKE 'pond' OR LOWER(a.habitat) LIKE 'freshwater' OR LOWER(a.habitat) LIKE 'saltwater'")
    List<UnusualAnimal> findAnimalsLivingInWater();

    @Query("SELECT a FROM UnusualAnimal a WHERE LOWER(a.name) LIKE CONCAT('%', LOWER(:substring), '%')")
    List<UnusualAnimal> findAnimalsByNameContainingIgnoreCase(String substring);

}