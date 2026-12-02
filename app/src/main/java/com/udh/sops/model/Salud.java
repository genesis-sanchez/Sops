package com.udh.sops.model;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

@Entity(tableName = "salud",
        foreignKeys = @ForeignKey(entity = Mascota.class, parentColumns = "id",
                childColumns = "mascotaId", onDelete = ForeignKey.CASCADE))
public class Salud {
    @PrimaryKey
    private final long mascotaId;
    private final String alergias;
    private final String enfermedades;
    private final String antecedentes;
    private final String observaciones;

    public Salud(long mascotaId, String alergias, String enfermedades,
                 String antecedentes, String observaciones) {
        this.mascotaId = mascotaId;
        this.alergias = alergias;
        this.enfermedades = enfermedades;
        this.antecedentes = antecedentes;
        this.observaciones = observaciones;
    }

    public long getMascotaId() { return mascotaId; }
    public String getAlergias() { return alergias; }
    public String getEnfermedades() { return enfermedades; }
    public String getAntecedentes() { return antecedentes; }
    public String getObservaciones() { return observaciones; }
}
