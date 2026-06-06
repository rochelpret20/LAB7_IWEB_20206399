package com.lab.dao;

import com.lab.beans.Dueno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DuenoDao extends DaoBase {

    public ArrayList<Dueno> listarDuenos() {

        ArrayList<Dueno> lista = new ArrayList<>();

        String sql = """
                SELECT *
                FROM dueno
                ORDER BY iddueno
                """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Dueno dueno = new Dueno();

                dueno.setIdDueno(
                        rs.getInt("iddueno"));

                dueno.setNombre(
                        rs.getString("nombre"));

                dueno.setTelefono(
                        rs.getString("telefono"));

                lista.add(dueno);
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