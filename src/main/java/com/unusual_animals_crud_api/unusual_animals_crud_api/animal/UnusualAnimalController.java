package com.unusual_animals_crud_api.unusual_animals_crud_api.animal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.ui.Model;

@Controller
public class UnusualAnimalController {
    @Autowired
    private UnusualAnimalService unusualAnimalService;

    /**
     * Get all unusual animals
     * @param model The model to add attributes to
     * @return The view name displaying the list of unusual animals
     */
    @GetMapping({"/animals", "/animals/"})
    public Object getAllAnimals(Model model) {
        model.addAttribute("animalsList", unusualAnimalService.getAllAnimals());
        model.addAttribute("title", "Unusual Animal Gallery");
        return "animals-list";
    }
    /**
     * Get an unusual animal by ID
     * @param id The ID of the unusual animal
     * @param model The model to add attributes to
     * @return The unusual animal with the specified ID
     */
    @GetMapping("/animals/{id}")
    public String getAnimalById(@PathVariable long id, Model model) {
        model.addAttribute("animal", unusualAnimalService.getAnimalById(id));
        model.addAttribute("title", "Unusual Animal Details");
        return "animals-details";
    }
    /**
     * Get unusual animals by family
     * @param family The family of the unusual animal
     * @param model The model to add attributes to
     * @return The view name displaying the list of unusual animals with the specified family
     */
    @GetMapping("/animals/family/{family}")
    public Object getAnimalsByFamily(@PathVariable String family, Model model) {
        model.addAttribute("animalsList", unusualAnimalService.getAnimalsByFamily(family));
        model.addAttribute("title", "Animals in Family: " + family);
        return "animals-list";
    }
    /**
     * Get unusual animals by species
     * @param species The species of the unusual animal
     * @param model The model to add attributes to
     * @return The view name displaying the list of unusual animals with the specified species
     */
    @GetMapping("/animals/species/{species}")
    public Object getAnimalsBySpecies(@PathVariable String species, Model model) {
        model.addAttribute("animalsList", unusualAnimalService.getAnimalsBySpecies(species));
        model.addAttribute("title", "Animals of Species: " + species);
        return "animals-list";
    }
    /**
     * Get unusual animals by genus
     * @param genus The genus of the unusual animal
     * @param model The model to add attributes to
     * @return The view name displaying the list of unusual animals with the specified genus
     */
    @GetMapping("/animals/genus/{genus}")
    public Object getAnimalsByGenus(@PathVariable String genus, Model model) {
        model.addAttribute("animalsList", unusualAnimalService.getAnimalsByGenus(genus));
        model.addAttribute("title", "Animals of Genus: " + genus);
        return "animals-list";
    }
    /**
     * Get unusual animals by habitat
     * @param habitat The habitat of the unusual animal
     * @param model The model to add attributes to
     * @return The view name displaying the list of unusual animals with the specified habitat
     */
    @GetMapping("/animals/habitat/{habitat}")
    public Object getAnimalsByHabitat(@PathVariable String habitat, Model model) {
        model.addAttribute("animalsList", unusualAnimalService.getAnimalsByHabitat(habitat));
        model.addAttribute("title", "Animals in Habitat: " + habitat);
        return "animals-list";
    }
    /**
     * Get unusual animals by diet
     * @param diet The diet of the unusual animal
     * @param model The model to add attributes to
     * @return The view name displaying the list of unusual animals with the specified diet
     */
    @GetMapping("/animals/diet/{diet}")
    public Object getAnimalsByDiet(@PathVariable String diet, Model model) {
        model.addAttribute("animalsList", unusualAnimalService.getAnimalsByDiet(diet));
        model.addAttribute("title", "Animals with Diet: " + diet);
        return "animals-list";
    }
    /**
     * Get unusual animals whose names start with a specific letter
     * @param letter The starting letter
     * @param model The model to add attributes to
     * @return The view name displaying the list of unusual animals whose names start with the specified letter
     */
    @GetMapping("/animals/starting-with/{letter}")
    public Object getAnimalsByNameStartingWith(@PathVariable String letter, Model model) {
        model.addAttribute("animalsList", unusualAnimalService.getAnimalsByNameStartingWith(letter));
        model.addAttribute("title", "Animals Starting with: " + letter);
        return "animals-list";
    }
    /**
     * Get unusual animals that live in water
     * @param model The model to add attributes to
     * @return The view name displaying the list of unusual animals that live in water
     */
    @GetMapping("/animals/living-in-water")
    public Object getAnimalsLivingInWater(Model model) {
        model.addAttribute("animalsList", unusualAnimalService.getAnimalsLivingInWater());
        model.addAttribute("title", "Animals Living in Water");
        return "animals-list";
    }
    /**
     * Add a new unusual animal
     * @param animal The unusual animal to add
     * @return Redirect to the added unusual animal
     */
    @PostMapping("/animals")
    public Object addAnimal(UnusualAnimal animal, @RequestParam MultipartFile imageFile) {
        UnusualAnimal newAnimal = unusualAnimalService.addAnimal(animal, imageFile);
        return "redirect:/animals/" + newAnimal.getAnimalId();
    }
    /**
     * Update an existing unusual animal
     * @param id The ID of the unusual animal to update
     * @param animal The updated unusual animal data
     * @return Redirect to the updated unusual animal
     */
    @PostMapping("/animals/{id}")
    public Object updateAnimal(@PathVariable Long id, UnusualAnimal animal, @RequestParam("imageFile") MultipartFile imageFile) {
        UnusualAnimal updatedAnimal = unusualAnimalService.updateAnimal(id, animal, imageFile);
        return "redirect:/animals/" + updatedAnimal.getAnimalId();
    }
    /**
     * Delete an unusual animal by ID
     * @param id The ID of the unusual animal to delete
     * @return Redirect to the list of unusual animals
     */
    @PostMapping("/animals/delete/{id}")
    public Object deleteAnimal(@PathVariable Long id) {
        unusualAnimalService.deleteAnimal(id);
        return "redirect:/animals";
    }
    /**
     * Get unusual animals whose names contain a specific substring (non case sensitive)
     * @param name The substring to search for
     * @param model The model to add attributes to
     * @return The view name displaying the list of unusual animals whose names contain the specified substring
     */
    @GetMapping("/animals/search")
    public Object getAnimalsByNameContaining(@RequestParam String name, Model model) {
        if (name != null && !name.isEmpty()) {
            model.addAttribute("animalsList", unusualAnimalService.getAnimalsByNameContaining(name));
            model.addAttribute("title", "Search Results for: " + name);
            return "animals-list";
        } else {
            return "redirect:/animals";
        }
    }
    /**
     * Show create animal form
     * @param model The model to add attributes to
     * @return The view name for the animal creation form
     */
    @GetMapping("/animals/create")
    public String showCreateAnimalForm(Model model) {
        model.addAttribute("animal", new UnusualAnimal());
        model.addAttribute("title", "Add New Unusual Animal");
        return "animals-create";
    }
    /**
     * Show update animal form
     * @param id The ID of the unusual animal to update
     * @param model The model to add attributes to
     * @return The view name for the animal update form
     */
    @GetMapping("/animals/update/{id}")
    public String showUpdateAnimalForm(@PathVariable Long id, Model model) {
        UnusualAnimal animal = unusualAnimalService.getAnimalById(id);
        model.addAttribute("animal", animal);
        model.addAttribute("title", "Update Unusual Animal");
        return "animals-update";
    }
}