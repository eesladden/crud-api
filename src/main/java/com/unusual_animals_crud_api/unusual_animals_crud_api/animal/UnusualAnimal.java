package com.unusual_animals_crud_api.unusual_animals_crud_api.animal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "unusual_animals")
public class UnusualAnimal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long animalId;

    @Column(nullable = false)
    private String name;

    private String family;
    private String genus;
    private String species;
    private String habitat;
    private String diet;
    private String imagePath;
    
    @Column(nullable = false)
    private String description;

    public UnusualAnimal() {
    }

    public UnusualAnimal(Long animalId, String name, String family, String genus, String species, String habitat, String diet, String description, String imagePath) {
        this.animalId = animalId;
        this.name = name;
        this.family = family;
        this.genus = genus;
        this.species = species;
        this.habitat = habitat;
        this.diet = diet;
        this.description = description;
        this.imagePath = imagePath;
    }

    public UnusualAnimal(String name, String family, String genus, String species, String habitat, String diet, String description, String imagePath) {
        this.name = name;
        this.family = family;
        this.genus = genus;
        this.species = species;
        this.habitat = habitat;
        this.diet = diet;
        this.description = description;
        this.imagePath = imagePath;
    }

    public Long getAnimalId() {
        return animalId;
    }

    public void setAnimalId(Long animalId) {
        this.animalId = animalId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFamily() {
        return family;
    }

    public void setFamily(String family) {
        this.family = family;
    }

    public String getGenus() {
        return genus;
    }

    public void setGenus(String genus) {
        this.genus = genus;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getHabitat() {
        return habitat;
    }

    public void setHabitat(String habitat) {
        this.habitat = habitat;
    }

    public String getDiet() {
        return diet;
    }

    public void setDiet(String diet) {
        this.diet = diet;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
}