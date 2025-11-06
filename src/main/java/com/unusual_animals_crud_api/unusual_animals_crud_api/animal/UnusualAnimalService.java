package com.unusual_animals_crud_api.unusual_animals_crud_api.animal;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UnusualAnimalService {

    @Autowired
    private UnusualAnimalRepository unusualAnimalRepository;

    private static final String UPLOAD_DIR = "src/main/resources/static/uploads/";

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
     * Method to get animals whose names start with a specific letter (non case sensitive)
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
     * @param imageFile The image file of the animal
     * @return The added animal
     */
    public UnusualAnimal addAnimal(UnusualAnimal animal, MultipartFile imageFile) {
        UnusualAnimal newAnimal = unusualAnimalRepository.save(animal);
        String originalFileName = imageFile.getOriginalFilename();

        try {
            if (originalFileName != null && originalFileName.contains(".")) {
                String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
                String fileName = String.valueOf(newAnimal.getAnimalId()) + fileExtension;
                Path filePath = Paths.get(UPLOAD_DIR + fileName);

                InputStream inputStream = imageFile.getInputStream();

                Files.createDirectories(Paths.get(UPLOAD_DIR));
                Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
                newAnimal.setImagePath(fileName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return unusualAnimalRepository.save(newAnimal);
    }
    /**
     * Method to update an existing animal
     * @param id The ID of the animal to be updated
     * @param animal The updated animal data
     * @param imageFile The image file of the animal
     */
    public UnusualAnimal updateAnimal(Long animalId, UnusualAnimal animal, MultipartFile imageFile) {
        animal.setAnimalId(animalId);
        String originalFileName = imageFile.getOriginalFilename();
        
        try {
            if (originalFileName != null && originalFileName.contains(".")) {
                String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
                String fileName = String.valueOf(animalId) + fileExtension;
                Path filePath = Paths.get(UPLOAD_DIR + fileName);

                InputStream inputStream = imageFile.getInputStream();

                Files.createDirectories(Paths.get(UPLOAD_DIR));
                Files.copy(inputStream, filePath, StandardCopyOption.REPLACE_EXISTING);
                animal.setImagePath(fileName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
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
}
