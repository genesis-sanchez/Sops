package com.udh.sops.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ColumnInfo;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "usuarios", indices = @Index(value = "correo", unique = true))
public class Usuario {
    @PrimaryKey(autoGenerate = true)
    private long id;
    private final String nombre;
    @NonNull
    @ColumnInfo(collate = ColumnInfo.NOCASE)
    private final String correo;
    private final String contrasenaHash;
    private final String fechaRegistro;

    public Usuario(String nombre, @NonNull String correo, String contrasenaHash, String fechaRegistro) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasenaHash = contrasenaHash;
        this.fechaRegistro = fechaRegistro;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getNombre() { return nombre; }
    @NonNull public String getCorreo() { return correo; }
    public String getContrasenaHash() { return contrasenaHash; }
    public String getFechaRegistro() { return fechaRegistro; }
}
