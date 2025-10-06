import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UnusualAnimalController {
    @Autowired
    private UnusualAnimalService unusualAnimalService;

    @GetMapping("/animals")
    public Object getAllAnimals() {
        return unusualAnimalService.getAllAnimals();
    }
    @GetMapping("/animals/{id}")
    public UnusualAnimal getAnimalById(@PathVariable Long id) {
        return unusualAnimalService.getAnimalById(id);
    }
    @GetMapping("/animals/name")
    public Object getAnimalsByName(@RequestParam String name) {
        return unusualAnimalService.getAnimalsByName(name);
    }
    @GetMapping("/animals/family/{family}")
    public Object getAnimalsByFamily(@PathVariable String family) {
        return unusualAnimalService.getAnimalsByFamily(family);
    }
    @GetMapping("/animals/genus/{genus}")
    public Object getAnimalsByGenus(@PathVariable String genus) {
        return unusualAnimalService.getAnimalsByGenus(genus);
    }
    @GetMapping("/animals/habitat/{habitat}")
    public Object getAnimalsByHabitat(@PathVariable String habitat) {
        return unusualAnimalService.getAnimalsByHabitat(habitat);
    }
    @GetMapping("/animals/diet/{diet}")
    public Object getAnimalsByDiet(@PathVariable String diet) {
        return unusualAnimalService.getAnimalsByDiet(diet);
    }
    @GetMapping("/animals/name-starting-with/{letter}")
    public Object getAnimalsByNameStartingWith(@PathVariable String letter) {
        return unusualAnimalService.getAnimalsByNameStartingWith(letter);
    }
    @GetMapping("/animals/living-in-water")
    public Object getAnimalsLivingInWater() {
        return unusualAnimalService.getAnimalsLivingInWater();
    }
    @PostMapping("/animals")
    public Object addAnimal(@RequestBody UnusualAnimal animal) {
        return unusualAnimalService.addAnimal(animal);
    }
    @PutMapping("/animals/{id}")
    public Object updateAnimal(@PathVariable Long id, @RequestBody UnusualAnimal animal) {
        return unusualAnimalService.updateAnimal(id, animal);
    }
    @DeleteMapping("/animals/{id}")
    public ResponseEntity<Void> deleteAnimal(@PathVariable Long id) {
        unusualAnimalService.deleteAnimal(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}