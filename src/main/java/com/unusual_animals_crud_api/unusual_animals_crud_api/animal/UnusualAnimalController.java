package com.unusual_animals_crud_api.unusual_animals_crud_api.animal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UnusualAnimalController {
    @Autowired
    private UnusualAnimalService unusualAnimalService;

    /**
     * Get all unusual animals
     * @return List of all unusual animals
     */
    @GetMapping("/animals")
    public Object getAllAnimals() {
        return unusualAnimalService.getAllAnimals();
    }
    /**
     * Get an unusual animal by ID
     * @param id The ID of the unusual animal
     * @return The unusual animal with the specified ID
     */
    @GetMapping("/animals/{id}")
    public UnusualAnimal getAnimalById(@PathVariable Long id) {
        return unusualAnimalService.getAnimalById(id);
    }
    /**
     * Get unusual animals by name
     * @param name The name of the unusual animal
     * @return List of unusual animals with the specified name
     */
    @GetMapping("/animals/name")
    public Object getAnimalsByName(@RequestParam String name) {
        if (name != null && !name.isEmpty()) {
            return unusualAnimalService.getAnimalsByName(name);
        } else {
            return unusualAnimalService.getAllAnimals();
        }
    }
    /**
     * Get unusual animals by family
     * @param family The family of the unusual animal
     * @return List of unusual animals with the specified family
     */
    @GetMapping("/animals/family/{family}")
    public Object getAnimalsByFamily(@PathVariable String family) {
        return unusualAnimalService.getAnimalsByFamily(family);
    }
    /**
     * Get unusual animals by species
     * @param species The species of the unusual animal
     * @return List of unusual animals with the specified species
     */
    @GetMapping("/animals/species/{species}")
    public Object getAnimalsBySpecies(@PathVariable String species) {
        return unusualAnimalService.getAnimalsBySpecies(species);
    }
    /**
     * Get unusual animals by genus
     * @param genus The genus of the unusual animal
     * @return List of unusual animals with the specified genus
     */
    @GetMapping("/animals/genus/{genus}")
    public Object getAnimalsByGenus(@PathVariable String genus) {
        return unusualAnimalService.getAnimalsByGenus(genus);
    }
    /**
     * Get unusual animals by habitat
     * @param habitat The habitat of the unusual animal
     * @return List of unusual animals with the specified habitat
     */
    @GetMapping("/animals/habitat/{habitat}")
    public Object getAnimalsByHabitat(@PathVariable String habitat) {
        return unusualAnimalService.getAnimalsByHabitat(habitat);
    }
    /**
     * Get unusual animals by diet
     * @param diet The diet of the unusual animal
     * @return List of unusual animals with the specified diet
     */
    @GetMapping("/animals/diet/{diet}")
    public Object getAnimalsByDiet(@PathVariable String diet) {
        return unusualAnimalService.getAnimalsByDiet(diet);
    }
    /**
     * Get unusual animals whose names start with a specific letter
     * @param letter The starting letter
     * @return List of unusual animals whose names start with the specified letter
     */
    @GetMapping("/animals/name-starting-with/{letter}")
    public Object getAnimalsByNameStartingWith(@PathVariable String letter) {
        return unusualAnimalService.getAnimalsByNameStartingWith(letter);
    }
    /**
     * Get unusual animals that live in water
     * @return List of unusual animals that live in water
     */
    @GetMapping("/animals/living-in-water")
    public Object getAnimalsLivingInWater() {
        return unusualAnimalService.getAnimalsLivingInWater();
    }
    /**
     * Add a new unusual animal
     * @param animal The unusual animal to add
     * @return The added unusual animal
     */
    @PostMapping("/animals")
    public Object addAnimal(@RequestBody UnusualAnimal animal) {
        return unusualAnimalService.addAnimal(animal);
    }
    /**
     * Update an existing unusual animal
     * @param id The ID of the unusual animal to update
     * @param animal The updated unusual animal data
     * @return The updated unusual animal
     */
    @PutMapping("/animals/{id}")
    public Object updateAnimal(@PathVariable Long id, @RequestBody UnusualAnimal animal) {
        return unusualAnimalService.updateAnimal(id, animal);
    }
    /**
     * Delete an unusual animal by ID
     * @param id The ID of the unusual animal to delete
     * @return Response entity with status
     */
    @DeleteMapping("/animals/{id}")
    public ResponseEntity<Void> deleteAnimal(@PathVariable Long id) {
        unusualAnimalService.deleteAnimal(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    /**
     * Get unusual animals whose names contain a specific substring (non case sensitive)
     * @param name The substring to search for
     * @return List of unusual animals whose names contain the specified substring
     */
    @GetMapping("/animals/search")
    public Object getAnimalsByNameContaining(@RequestParam String name) {
        return unusualAnimalService.getAnimalsByNameContaining(name);
    }
    /**
     * Write an unusual animal to a JSON file
     * @param animal The unusual animal to write
     * @return Result message
     */
    @PostMapping("/animals/writeFile")
    public ResponseEntity<String> writeJson(@RequestBody UnusualAnimal animal) {
        String result = unusualAnimalService.writeJson(animal);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
    /**
     * Read an unusual animal from a JSON file
     * @return The unusual animal read from the file
     */
    @GetMapping("/animals/readFile")
    public ResponseEntity<UnusualAnimal> readJson() {
        UnusualAnimal animal = unusualAnimalService.readJson();
        return new ResponseEntity<>(animal, HttpStatus.OK);
    }
}