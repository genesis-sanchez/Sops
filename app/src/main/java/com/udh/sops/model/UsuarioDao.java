package com.udh.sops.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
public interface UsuarioDao {
    @Insert
    long insertar(Usuario usuario);

    @Query("SELECT * FROM usuarios WHERE correo = :correo COLLATE NOCASE LIMIT 1")
    Usuario obtenerPorCorreo(String correo);

    @Query("SELECT * FROM usuarios WHERE id = :id")
    Usuario obtenerPorId(long id);
}
