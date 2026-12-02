package com.udh.sops.model;

import java.io.Serializable;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
import androidx.room.ForeignKey;
import androidx.room.Index;

@Entity(tableName = "mascotas", foreignKeys = @ForeignKey(entity = Usuario.class,
        parentColumns = "id", childColumns = "usuarioId", onDelete = ForeignKey.CASCADE),
        indices = @Index("usuarioId"))
public class Mascota implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private long id;
    private Long usuarioId;

    public Long getUsuarioId() { return usuarioId; }
    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }
    private String nombre;
    private String tipo;
    private String raza;
    private String edad;
    private String sexo;
    private boolean esterilizado;
    private String fechaNacimiento;
    private String peso;
    private String fotoUri;

    public String getFotoUri() { return fotoUri; }
    public void setFotoUri(String fotoUri) { this.fotoUri = fotoUri; }

    public long getId() { return id; }

    public void setId(long id) { this.id = id; }

    public Mascota(String nombre, String tipo, String raza, String edad, String sexo,
                   boolean esterilizado, String fechaNacimiento, String peso) {
        this(nombre, tipo, raza, edad, sexo, esterilizado);
        this.fechaNacimiento = fechaNacimiento;
        this.peso = peso;
    }

    public String getFechaNacimiento() { return fechaNacimiento; }

    public String getPeso() { return peso; }

    @Ignore
    public Mascota(String nombre, String tipo, String raza, String edad, String sexo, boolean esterilizado) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.raza = raza;
        this.edad = edad;
        this.sexo = sexo;
        this.esterilizado = esterilizado;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public String getRaza() {
        return raza;
    }

    public String getEdad() {
        return edad;
    }

    public String getSexo() {
        return sexo;
    }

    public boolean isEsterilizado() {
        return esterilizado;
    }
}
