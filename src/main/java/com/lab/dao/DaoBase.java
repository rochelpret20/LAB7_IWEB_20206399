package com.lab.dao;

import com.lab.config.ConexionDB;

import java.sql.Connection;
import java.sql.SQLException;

public abstract class DaoBase {

    protected Connection getConnection() throws SQLException {
        return ConexionDB.getConnection();
    }

    public abstract void crear(Object entidad);

    public abstract void borrar(int id);
}