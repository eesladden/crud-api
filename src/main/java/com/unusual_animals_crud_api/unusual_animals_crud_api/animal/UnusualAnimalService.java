package com.unusual_animals_crud_api.unusual_animals_crud_api.animal;

import java.io.IOException;
import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class UnusualAnimalService {

    @Autowired
    private UnusualAnimalRepository unusualAnimalRepository;

    /**
   * Method to get all animals
   *
   * @return List of all animals
   */
    public Object getAllAnimals() {
        return unusualAnimalRepository.findAll();
    }
    /**
     * Method to get an animal by its ID
     * @param id The ID of the animal
     * @return The animal with the specified ID, or null if not found
     */
    public UnusualAnimal getAnimalById(@PathVariable Long animalId) {
        return unusualAnimalRepository.findById(animalId).orElse(null);
    }
    /**
     * Method to get animals by their name
     * @param name The name of the animal
     * @return List of animals with the specified name
     */
    public Object getAnimalsByName(String name) {
        return unusualAnimalRepository.getAnimalsByName(name);
    }
    /**
     * Method to save a new animal
     * @param animal The animal to be saved
     * @return The saved animal
     */
    public Object getAnimalsByFamily(String family) {
        return unusualAnimalRepository.getAnimalsByFamily(family);
    }
    /**
     * Method to get animals by their genus
     * @param genus The genus of the animal
     * @return List of animals with the specified genus
     */
    public Object getAnimalsByGenus(String genus) {
        return unusualAnimalRepository.getAnimalsByGenus(genus);
    }
    /**
     * Method to get animals by their species
     * @param species The species of the animal
     * @return List of animals with the specified species
     */
    public Object getAnimalsBySpecies(String species) {
        return unusualAnimalRepository.getAnimalsBySpecies(species);
    }
    /**
     * Method to get animals by their habitat
     * @param habitat The habitat of the animal
     * @return List of animals with the specified habitat
     */
    public Object getAnimalsByHabitat(String habitat) {
        return unusualAnimalRepository.getAnimalsByHabitat(habitat);
    }
    /**
     * Method to get animals by their diet
     * @param diet The diet of the animal
     * @return List of animals with the specified diet
     */
    public Object getAnimalsByDiet(String diet) {
        return unusualAnimalRepository.getAnimalsByDiet(diet);
    }
    /**
     * Method to get animals whose names start with a specific letter
     * @param letter The starting letter
     * @return List of animals whose names start with the specified letter
     */
    public Object getAnimalsByNameStartingWith(String letter) {
        return unusualAnimalRepository.findAnimalsByNameStartingWithIgnoreCase(letter);
    }
    /**
     * Method to get animals that live in any body of water
     * @return List of animals that live in water
     */
    public Object getAnimalsLivingInWater() {
        return unusualAnimalRepository.findAnimalsLivingInWater();
    }
    /**
     * Method to add a new animal
     * @param animal The animal to be added
     * @return The added animal
     */
    public UnusualAnimal addAnimal(UnusualAnimal animal) {
        return unusualAnimalRepository.save(animal);
    }
    /**
     * Method to update an existing animal
     * @param animalId The ID of the animal to be updated
     * @param animal The updated animal data
     * @return The updated animal
     */
    public UnusualAnimal updateAnimal(Long animalId, UnusualAnimal animal) {
        return unusualAnimalRepository.save(animal);
    }
    /**
     * Method to delete an animal by its ID
     * @param animalId The ID of the animal to be deleted
     */
    public void deleteAnimal(Long animalId) {
        unusualAnimalRepository.deleteById(animalId);
    }
    /**
     * Method to get animals whose names contain a specific substring (non case sensitive)
     * @param substring The substring to search for
     * @return List of animals whose names contain the specified substring
     */
    public Object getAnimalsByNameContaining(String substring) {
        return unusualAnimalRepository.findAnimalsByNameContainingIgnoreCase(substring);
    }
    /**
     * Method to write an animal object to a JSON file
     * @param animal The animal object to be written to JSON
     * @return A message indicating success or failure
     */
    public String writeJson(UnusualAnimal animal) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            // Convert object to JSON string and save to a file
            objectMapper.writeValue(new File("animal.json"), animal);
            return "Animal written to JSON file successfull!";
        } catch (IOException e) {
            e.printStackTrace();
            return "Error writing to JSON file";
        }
    }
    /**
     * Method to read an animal object from a JSON file
     * @return The animal object read from the JSON file
     */
    public UnusualAnimal readJson() {
        ObjectMapper objectMapper = new ObjectMapper();
        UnusualAnimal animal = null;
        try {
            // Read JSON file and convert to object
            animal = objectMapper.readValue(new File("animal.json"), UnusualAnimal.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return animal;
    }
}
