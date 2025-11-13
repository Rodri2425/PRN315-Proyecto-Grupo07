/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.softcontrol.bd;

/**
 *
 * @author Dell
 */
import com.softcontrol.modelo.Licencia;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContabilidadDAO {

    public List<Licencia> listarLicencias() {
        List<Licencia> lista = new ArrayList<>();
        
        String sql = "SELECT idlicencia, tipolicencia, costo, fechacompra, fechafin, vidautil FROM licencia ORDER BY idlicencia ASC";

        try (Connection conn = ConexionBD.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Licencia l = new Licencia();
                l.setIdLicencia(rs.getInt("idlicencia"));
                l.setTipoLicencia(rs.getString("tipolicencia"));
                l.setCosto(rs.getDouble("costo"));
                l.setFechaCompra(rs.getDate("fechacompra")); 
                l.setFechaFin(rs.getDate("fechafin")); 
                l.setVidaUtil(rs.getInt("vidautil"));
                lista.add(l);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar licencias: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizarLicencia(int idLicencia, double valorLibros, double valorPendiente) {
        String sql = "UPDATE licencia SET valorenlibros = ?, valorpendientes = ? WHERE idlicencia = ?";
        Connection conn = ConexionBD.conectar();
        if (conn == null) return false;
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, valorLibros);
            ps.setDouble(2, valorPendiente);
            ps.setInt(3, idLicencia);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar licencia: " + e.getMessage());
            return false;
        } finally {
            ConexionBD.desconectar(conn);
        }
    }
}