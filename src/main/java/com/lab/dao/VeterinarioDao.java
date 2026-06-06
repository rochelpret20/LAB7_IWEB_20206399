package com.lab.dao;

import com.lab.beans.Veterinario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class VeterinarioDao extends DaoBase {

    public ArrayList<Veterinario> listarVeterinarios() {

        ArrayList<Veterinario> lista = new ArrayList<>();

        String sql = """
                SELECT *
                FROM veterinario
                ORDER BY idveterinario
                """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Veterinario veterinario = new Veterinario();

                veterinario.setIdVeterinario(
                        rs.getInt("idveterinario"));

                veterinario.setNombre(
                        rs.getString("nombre"));

                veterinario.setEspecialidad(
                        rs.getString("especialidad"));

                lista.add(veterinario);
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