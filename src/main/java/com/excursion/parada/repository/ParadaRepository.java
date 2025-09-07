package com.excursion.parada.repository;

import com.excursion.parada.model.Parada;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
public class ParadaRepository {

    @Autowired
    private JdbcTemplate jdbc;

    public List<Parada> findAll() {
        return jdbc.query("SELECT * FROM TBL_PARADA", (rs, rowNum) -> {
            Parada p = new Parada();
            p.setIdParada(rs.getLong("ID_PARADA"));
            p.setNombre(rs.getString("NOMBRE"));
            p.setDireccion(rs.getString("DIRECCION"));
            p.setHoraLlegada(rs.getTimestamp("HORA_LLEGADA").toLocalDateTime());
            p.setIdExcursion(rs.getLong("ID_EXCURSION"));
            return p;
        });
    }

    public Parada findById(Long id) {
        return jdbc.queryForObject("SELECT * FROM TBL_PARADA WHERE ID_PARADA = ?",
            new Object[]{id},
            (rs, rowNum) -> {
                Parada p = new Parada();
                p.setIdParada(rs.getLong("ID_PARADA"));
                p.setNombre(rs.getString("NOMBRE"));
                p.setDireccion(rs.getString("DIRECCION"));
                p.setHoraLlegada(rs.getTimestamp("HORA_LLEGADA").toLocalDateTime());
                p.setIdExcursion(rs.getLong("ID_EXCURSION"));
                return p;
            });
    }

    public void save(Parada p) {
        jdbc.update("INSERT INTO TBL_PARADA (NOMBRE, DIRECCION, HORA_LLEGADA, ID_EXCURSION) VALUES (?, ?, ?, ?)",
            p.getNombre(), p.getDireccion(), Timestamp.valueOf(p.getHoraLlegada()), p.getIdExcursion());
    }

    public void update(Parada p) {
        jdbc.update("UPDATE TBL_PARADA SET NOMBRE = ?, DIRECCION = ?, HORA_LLEGADA = ?, ID_EXCURSION = ? WHERE ID_PARADA = ?",
            p.getNombre(), p.getDireccion(), Timestamp.valueOf(p.getHoraLlegada()), p.getIdExcursion(), p.getIdParada());
    }

    public void delete(Long id) {
        jdbc.update("DELETE FROM TBL_PARADA WHERE ID_PARADA = ?", id);
    }
}