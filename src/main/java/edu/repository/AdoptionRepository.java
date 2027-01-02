package edu.repository;

import edu.model.Adoption;
import org.bson.types.ObjectId;

import java.util.List;

// Klasa AdoptionRepository nasljeđuje metode iz BaseRepository
public class AdoptionRepository extends BaseRepository<Adoption> {

    // Naziv kolekcije u MongoDB bazi
    private static final String COLLECTION_NAME = "adoptions";

    // Konstruktor koji poziva konstruktor roditeljske klase
    public AdoptionRepository() {
        super(COLLECTION_NAME, Adoption.class);
    }

    // Dohvaćanje svih udomljenih prema ID-u životinje
    public List<Adoption> findByAnimalId(ObjectId zivotinjaId) {
        return findByField("zivotinjaId", zivotinjaId);
    }

    // Dohvaćanje svih udomljenih prema ID-u udomitelja
    public List<Adoption> findByAdopterId(ObjectId udomiteljId) {
        return findByField("udomiteljId", udomiteljId);
    }
}
