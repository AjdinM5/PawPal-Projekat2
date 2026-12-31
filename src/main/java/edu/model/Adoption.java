package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

// Klasa Adoption
public class Adoption {

    @BsonId
    private ObjectId id;
    private ObjectId zivotinjaId;
    private ObjectId udomiteljId;
    private String datumUdomljavanja;
    private String status;

    public Adoption() {}

    // Konstruktor
    public Adoption(ObjectId zivotinjaId, ObjectId udomiteljId, String datumUdomljavanja, String status) {
        this.zivotinjaId = zivotinjaId;
        this.udomiteljId = udomiteljId;
        this.datumUdomljavanja = datumUdomljavanja;
        this.status = status;
    }

    // Get metode
    public ObjectId getId() {
        return id;
    }
    public ObjectId getZivotinjaId() {
        return zivotinjaId;
    }
    public ObjectId getUdomiteljId() {
        return udomiteljId;
    }
    public String getDatumUdomljavanja() {
        return datumUdomljavanja;
    }
    public String getStatus() {
        return status;
    }

    // Set metode
    public void setId(ObjectId id) {
        this.id = id;
    }
    public void setZivotinjaId(ObjectId zivotinjaId) {
        this.zivotinjaId = zivotinjaId;
    }
    public void setUdomiteljId(ObjectId udomiteljId) {
        this.udomiteljId = udomiteljId;
    }
    public void setDatumUdomljavanja(String datumUdomljavanja) {
        this.datumUdomljavanja = datumUdomljavanja;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    // Tekstualni prikaz udomljenja
    @Override
    public String toString() {
        return "Adoption{id=" + id + ", zivotinjaId=" + zivotinjaId + ", udomiteljId=" + udomiteljId + ", datumUdomljavanja='" + datumUdomljavanja
                + "', status='" + status + "'}";
    }
}
