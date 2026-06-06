package com.lab.dao;

import com.lab.beans.Especie;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class EspecieDao extends DaoBase {

    public ArrayList<Especie> listarEspecies() {

        ArrayList<Especie> lista = new ArrayList<>();

        String sql = """
                SELECT *
                FROM especie
                ORDER BY idespecie
                """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Especie especie = new Especie();

                especie.setIdEspecie(
                        rs.getInt("idespecie"));

                especie.setNombre(
                        rs.getString("nombre"));

                lista.add(especie);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public void crear(Object entidad) {}

    @Override
    public void borrar(int id) {}
}