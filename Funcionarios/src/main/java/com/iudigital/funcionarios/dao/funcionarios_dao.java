
package com.iudigital.funcionarios.dao;

import com.iudigital.funcionarios.config.ConnectionConfig;
import com.iudigital.funcionarios.domain.funcionarios_domain;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class funcionarios_dao {
    
    // INSERT
    
    public boolean agregarFuncionario(funcionarios_domain f) {
        String sql = "INSERT INTO funcionarios (tipo_identificacion, numero_identificacion, nombres, apellidos, estado_civil, sexo, direccion, telefono, fecha_nacimiento) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexion = ConnectionConfig.getConexion();
            PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, f.getTipoIdentificacion());
            ps.setString(2, f.getNumeroIdentificacion());
            ps.setString(3, f.getNombres());
            ps.setString(4, f.getApellidos());
            ps.setString(5, f.getEstadoCivil());
            ps.setString(6, f.getSexo());
            ps.setString(7, f.getDireccion());
            ps.setString(8, f.getTelefono());
            ps.setString(9, f.getFechaNacimiento());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al agregar funcionario: " + e.getMessage());
            return false;
        }
    }

    // SELECT
    public List<funcionarios_domain> listarFuncionarios() {
        List<funcionarios_domain> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios";
        try (Connection conn = ConnectionConfig.getConexion();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                funcionarios_domain f = new funcionarios_domain();
                f.setIdFuncionario(rs.getInt("id_funcionario"));
                f.setTipoIdentificacion(rs.getString("tipo_identificacion"));
                f.setNumeroIdentificacion(rs.getString("numero_identificacion"));
                f.setNombres(rs.getString("nombres"));
                f.setApellidos(rs.getString("apellidos"));
                f.setEstadoCivil(rs.getString("estado_civil"));
                f.setSexo(rs.getString("sexo"));
                f.setDireccion(rs.getString("direccion"));
                f.setTelefono(rs.getString("telefono"));
                f.setFechaNacimiento(rs.getString("fecha_nacimiento"));
                lista.add(f);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar funcionarios: " + e.getMessage());
        }
        return lista;
    }

    // UPDATE
    public boolean actualizarFuncionario(funcionarios_domain f) {
        String sql = "UPDATE funcionarios SET tipo_identificacion=?, numero_identificacion=?, nombres=?, apellidos=?, estado_civil=?, sexo=?, direccion=?, telefono=?, fecha_nacimiento=? WHERE id_funcionario=?";
        try (Connection conn = ConnectionConfig.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, f.getTipoIdentificacion());
            ps.setString(2, f.getNumeroIdentificacion());
            ps.setString(3, f.getNombres());
            ps.setString(4, f.getApellidos());
            ps.setString(5, f.getEstadoCivil());
            ps.setString(6, f.getSexo());
            ps.setString(7, f.getDireccion());
            ps.setString(8, f.getTelefono());
            ps.setString(9, f.getFechaNacimiento());
            ps.setInt(10, f.getIdFuncionario());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al actualizar funcionario: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean eliminarFuncionario(int id) {
        String sql = "DELETE FROM funcionarios WHERE id_funcionario=?";
        try (Connection conn = ConnectionConfig.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error al eliminar funcionario: " + e.getMessage());
            return false;
        }
    }
}
