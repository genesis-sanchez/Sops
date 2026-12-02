package com.udh.sops.model;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

@Dao
public interface SaludDao {
    // Cada mascota tiene una ficha; al guardar otra vez se actualiza.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void guardar(Salud salud);

    @Query("SELECT * FROM salud WHERE mascotaId = :mascotaId")
    Salud obtenerPorMascota(long mascotaId);

    @Query("DELETE FROM salud WHERE mascotaId = :mascotaId")
    int eliminarPorMascota(long mascotaId);
}
