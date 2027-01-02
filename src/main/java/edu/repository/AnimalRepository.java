package edu.repository;

import edu.model.Animal;
import edu.model.AnimalType;

import java.util.List;

// Klasa AnimalRepository nasljeđuje metode iz BaseRepository
public class AnimalRepository extends BaseRepository<Animal>{

    // Naziv kolekcije u MongoDB bazi
    private static final String COLLECTION_NAME = "animals";

    // Konstruktor koji poziva konstruktor roditeljske klase
    public AnimalRepository() {
        super(COLLECTION_NAME, Animal.class);
    }

    // Dohvaćanje svih životinja prema tipu
    public List<Animal> findByType(AnimalType tip){
        return findByField("tip", tip);
    }

}
