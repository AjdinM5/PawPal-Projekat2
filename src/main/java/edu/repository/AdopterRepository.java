package edu.repository;

import edu.model.Adopter;

// Klasa AdopterRepository nasljeđuje metode iz BaseRepository
public class AdopterRepository extends BaseRepository<Adopter> {

    // Naziv kolekcije u MongoDB bazi
    private static final String COLLECTION_NAME = "adopters";

    // Konstruktor koji poziva konstruktor roditeljske klase
    public AdopterRepository() {
        super(COLLECTION_NAME, Adopter.class);
    }

}
