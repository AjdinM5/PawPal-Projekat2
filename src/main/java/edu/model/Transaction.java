package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

// Klasa Transaction
public class Transaction {

    @BsonId
    private ObjectId id;
    private String tip;
    private String kategorija;
    private double iznos;
    private String datum;
    private String opis;

    public Transaction() {}

    // Konstruktor
    public Transaction(String tip, String kategorija, double iznos, String datum, String opis) {
        this.tip = tip;
        this.kategorija = kategorija;
        this.iznos = iznos;
        this.datum = datum;
        this.opis = opis;
    }

    // Get metode
    public ObjectId getId() {
        return id;
    }
    public String getTip() {
        return tip;
    }
    public String getKategorija() {
        return kategorija;
    }
    public double getIznos() {
        return iznos;
    }
    public String getDatum() {
        return datum;
    }
    public String getOpis() {
        return opis;
    }

    // Set metode
    public void setId(ObjectId id) {
        this.id = id;
    }
    public void setTip(String tip) {
        this.tip = tip;
    }
    public void setKategorija(String kategorija) {
        this.kategorija = kategorija;
    }
    public void setIznos(double iznos) {
        this.iznos = iznos;
    }
    public void setDatum(String datum) {
        this.datum = datum;
    }
    public void setOpis(String opis) {
        this.opis = opis;
    }

    // Tekstualni prikaz transakcije
    @Override
    public String toString() {
        return "Transaction{id=" + id + ", tip='" + tip + "', kategorija='" + kategorija + "', iznos=" + iznos + ", datum='" + datum
                + "', opis='" + opis + "'}";
    }
}
