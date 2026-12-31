package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

// Klasa Feeding
public class Feeding {

    @BsonId
    private ObjectId id;
    private ObjectId zivotinjaId;
    private String vrstaHrane;
    private double kolicinaGrama;
    private String datum;
    private String vrijeme;
    private String napomena;

    public Feeding() {}

    // Konstruktor
    public Feeding(ObjectId zivotinjaId,String vrstaHrane, double kolicinaGrama, String datum, String vrijeme, String napomena ) {
        this.zivotinjaId = zivotinjaId;
        this.vrstaHrane = vrstaHrane;
        this.kolicinaGrama = kolicinaGrama;
        this.datum = datum;
        this.vrijeme = vrijeme;
        this.napomena = napomena;
    }

    // Get metode
    public ObjectId getId() {
        return id;
    }
    public ObjectId getZivotinjaId() {
        return zivotinjaId;
    }
    public String getVrstaHrane() {
        return vrstaHrane;
    }
    public double getKolicinaGrama() {
        return kolicinaGrama;
    }
    public String getDatum() {
        return datum;
    }
    public String getVrijeme() {
        return vrijeme;
    }
    public String getNapomena() {
        return napomena;
    }

    // Set metode
    public void setId(ObjectId id) {
        this.id = id;
    }
    public void setZivotinjaId(ObjectId zivotinjaId) {
        this.zivotinjaId = zivotinjaId;
    }
    public void setVrstaHrane(String vrstaHrane) {
        this.vrstaHrane = vrstaHrane;
    }
    public void setKolicinaGrama(double kolicinaGrama) {
        this.kolicinaGrama = kolicinaGrama;
    }
    public void setDatum(String datum) {
        this.datum = datum;
    }
    public void setVrijeme(String vrijeme) {
        this.vrijeme = vrijeme;
    }
    public void setNapomena(String napomena) {
        this.napomena = napomena;
    }

    // Tekstualni prikaz hranjenja
    @Override
    public String toString() {
        return "Feeding{id=" + id + ", zivotinjaId=" + zivotinjaId + ", vrstaHrane='" + vrstaHrane + "', kolicinaGrama=" + kolicinaGrama
                + ", datum='" + datum + "', vrijeme='" + vrijeme + "', napomena='" + napomena + "'}";
    }
}
