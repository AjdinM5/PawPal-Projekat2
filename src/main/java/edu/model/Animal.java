package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

// Klasa Animal
public class Animal {

    @BsonId
    private ObjectId id;
    private String ime;
    private AnimalType tip;
    private int dob;
    private String spol;
    private String pasmina;
    private String status;
    private String velicina;
    private double tezinaKg;
    private Integer litaraAkvarij;
    private String datumDolaska;

    public Animal() {}

    // Konstruktor
    public Animal (String ime, AnimalType tip, int dob, String spol, String pasmina, String status, String velicina, double tezinaKg, Integer litaraAkvarij,
                   String datumDolaska) {
        this.ime = ime;
        this.tip = tip;
        this.dob = dob;
        this.spol = spol;
        this.pasmina = pasmina;
        this.status = status;
        this.velicina = velicina;
        this.tezinaKg = tezinaKg;
        this.litaraAkvarij = litaraAkvarij;
        this.datumDolaska = datumDolaska;
    }

    // Get metode
    public ObjectId getId() {
        return id;
    }
    public String getIme() {
        return ime;
    }
    public AnimalType getTip() {
        return tip;
    }
    public int getDob() {
        return dob;
    }
    public String getSpol() {
        return spol;
    }
    public String getPasmina() {
        return pasmina;
    }
    public String getStatus() {
        return status;
    }
    public String getVelicina() {
        return velicina;
    }
    public double getTezinaKg() {
        return tezinaKg;
    }
    public Integer getLitaraAkvarij() {
        return litaraAkvarij;
    }
    public String getDatumDolaska() {
        return datumDolaska;
    }

    // Set metode
    public void setId(ObjectId id) {
        this.id = id;
    }
    public void setIme(String ime) {
        this.ime = ime;
    }
    public void setTip(AnimalType tip) {
        this.tip = tip;
    }
    public void setDob(int dob) {
        this.dob = dob;
    }
    public void setSpol(String spol) {
        this.spol = spol;
    }
    public void setPasmina(String pasmina) {
        this.pasmina = pasmina;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setVelicina(String velicina) {
        this.velicina = velicina;
    }
    public void setTezinaKg(double tezinaKg) {
        this.tezinaKg = tezinaKg;
    }
    public void setLitaraAkvarij(Integer litaraAkvarij) {
        this.litaraAkvarij = litaraAkvarij;
    }
    public void setDatumDolaska(String datumDolaska) {
        this.datumDolaska = datumDolaska;
    }

    // Tekstualni prikaz životinje
    @Override
    public String toString() {
        return "Animal{id=" + id + ", ime='" + ime + "', tip=" + tip + ", dob=" + dob + ", spol='" + spol + "', pasmina='" + pasmina
                + "', status='" + status + "', velicina='" + velicina + "', tezinaKg=" + tezinaKg + ", litaraAkvarij=" + litaraAkvarij
                + ", datumDolaska='" + datumDolaska + "'}";
    }

}
