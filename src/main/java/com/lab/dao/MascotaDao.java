package com.lab.dao;

import com.lab.beans.Mascota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MascotaDao extends DaoBase {

    public ArrayList<Mascota> listarMascotas() {

        ArrayList<Mascota> lista = new ArrayList<>();

        String sql = """
                SELECT m.idmascota,
                       m.nombre,
                       m.edad,
                       m.peso,
                       m.especie_id,
                       e.nombre    AS nombre_especie,
                       m.veterinario_id,
                       v.nombre    AS nombre_veterinario,
                       m.dueno_id,
                       d.nombre    AS nombre_dueno
                FROM mascota m
                INNER JOIN especie e
                    ON m.especie_id = e.idespecie
                INNER JOIN veterinario v
                    ON m.veterinario_id = v.idveterinario
                INNER JOIN dueno d
                    ON m.dueno_id = d.iddueno
                ORDER BY m.idmascota
                """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Mascota mascota = new Mascota();

                mascota.setIdMascota(
                        rs.getInt("idmascota"));

                mascota.setNombre(
                        rs.getString("nombre"));

                mascota.setEdad(
                        rs.getInt("edad"));

                mascota.setPeso(
                        rs.getBigDecimal("peso"));

                mascota.setEspecieId(
                        rs.getInt("especie_id"));

                mascota.setNombreEspecie(
                        rs.getString("nombre_especie"));

                mascota.setVeterinarioId(
                        rs.getInt("veterinario_id"));

                mascota.setNombreVeterinario(
                        rs.getString("nombre_veterinario"));

                mascota.setDuenoId(
                        rs.getInt("dueno_id"));

                mascota.setNombreDueno(
                        rs.getString("nombre_dueno"));

                lista.add(mascota);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    public ArrayList<Mascota> listarMascotasPorEspecie(int especieId) {

        ArrayList<Mascota> lista = new ArrayList<>();

        String sql = """
                SELECT m.idmascota,
                       m.nombre,
                       m.edad,
                       m.peso,
                       m.especie_id,
                       e.nombre    AS nombre_especie,
                       m.veterinario_id,
                       v.nombre    AS nombre_veterinario,
                       m.dueno_id,
                       d.nombre    AS nombre_dueno
                FROM mascota m
                INNER JOIN especie e
                    ON m.especie_id = e.idespecie
                INNER JOIN veterinario v
                    ON m.veterinario_id = v.idveterinario
                INNER JOIN dueno d
                    ON m.dueno_id = d.iddueno
                WHERE m.especie_id = ?
                ORDER BY m.idmascota
                """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, especieId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Mascota mascota = new Mascota();

                mascota.setIdMascota(
                        rs.getInt("idmascota"));

                mascota.setNombre(
                        rs.getString("nombre"));

                mascota.setEdad(
                        rs.getInt("edad"));

                mascota.setPeso(
                        rs.getBigDecimal("peso"));

                mascota.setEspecieId(
                        rs.getInt("especie_id"));

                mascota.setNombreEspecie(
                        rs.getString("nombre_especie"));

                mascota.setVeterinarioId(
                        rs.getInt("veterinario_id"));

                mascota.setNombreVeterinario(
                        rs.getString("nombre_veterinario"));

                mascota.setDuenoId(
                        rs.getInt("dueno_id"));

                mascota.setNombreDueno(
                        rs.getString("nombre_dueno"));

                lista.add(mascota);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public void crear(Object entidad) {

        Mascota mascota = (Mascota) entidad;

        String sql = """
                INSERT INTO mascota
                (nombre, edad, peso, especie_id, veterinario_id, dueno_id)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1,
                    mascota.getNombre());

            ps.setInt(2,
                    mascota.getEdad());

            ps.setBigDecimal(3,
                    mascota.getPeso());

            ps.setInt(4,
                    mascota.getEspecieId());

            ps.setInt(5,
                    mascota.getVeterinarioId());

            ps.setInt(6,
                    mascota.getDuenoId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void borrar(int id) {

        String sql = """
                DELETE FROM mascota
                WHERE idmascota = ?
                """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}