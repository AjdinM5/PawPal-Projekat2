package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

// Klasa VeterinaryRecord
public class VeterinaryRecord {

    @BsonId
    private ObjectId id;
    private ObjectId zivotinjaId;
    private String datumPregleda;
    private String veterinar;
    private String dijagnoza;
    private String terapija;
    private String nazivVakcine;
    private String datumIstekaVakcine;

    public VeterinaryRecord() {}

    // Konstruktor
    public VeterinaryRecord(ObjectId zivotinjaId, String datumPregleda, String veterinar, String dijagnoza, String terapija,
                            String nazivVakcine, String datumIstekaVakcine) {
        this.zivotinjaId = zivotinjaId;
        this.datumPregleda = datumPregleda;
        this.veterinar = veterinar;
        this.dijagnoza = dijagnoza;
        this.terapija = terapija;
        this.nazivVakcine = nazivVakcine;
        this.datumIstekaVakcine = datumIstekaVakcine;
    }

    // Get metode
    public ObjectId getId() {
        return id;
    }
    public ObjectId getZivotinjaId() {
        return zivotinjaId;
    }
    public String getDatumPregleda() {
        return datumPregleda;
    }
    public String getVeterinar() {
        return veterinar;
    }
    public String getDijagnoza() {
        return dijagnoza;
    }
    public String getTerapija() {
        return terapija;
    }
    public String getNazivVakcine() {
        return nazivVakcine;
    }
    public String getDatumIstekaVakcine() {
        return datumIstekaVakcine;
    }

    // Set metode
    public void setId(ObjectId id) {
        this.id = id;
    }
    public void setZivotinjaId(ObjectId zivotinjaId) {
        this.zivotinjaId = zivotinjaId;
    }
    public void setDatumPregleda(String datumPregleda) {
        this.datumPregleda = datumPregleda;
    }
    public void setVeterinar(String veterinar) {
        this.veterinar = veterinar;
    }
    public void setDijagnoza(String dijagnoza) {
        this.dijagnoza = dijagnoza;
    }
    public void setTerapija(String terapija) {
        this.terapija = terapija;
    }
    public void setNazivVakcine(String nazivVakcine) {
        this.nazivVakcine = nazivVakcine;
    }
    public void setDatumIstekaVakcine(String datumIstekaVakcine) {
        this.datumIstekaVakcine = datumIstekaVakcine;
    }

    // Tekstualni prikaz veterinarskog kartona
    @Override
    public String toString() {
        return "VeterinaryRecord{id=" + id + ", zivotinjaId=" + zivotinjaId + ", datumPregleda='" + datumPregleda + "', veterinar='" + veterinar
                + "', dijagnoza='" + dijagnoza + "', terapija='" + terapija + "', nazivVakcine='" + nazivVakcine + "', datumIstekaVakcine='"
                + datumIstekaVakcine + "'}";
    }
}
