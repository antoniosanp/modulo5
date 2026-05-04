package com.riwi.talent.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.io.IOException;

public class EmpleadoDAOImpl implements EmpleadoDAO {
    static {
        initTable();
    }

    private static void initTable() {
        String sql = """
            CREATE TABLE IF NOT EXISTS empleado (
                id SERIAL PRIMARY KEY,
                nombre VARCHAR(100) NOT NULL,
                salario DOUBLE PRECISION NOT NULL,
                edad INTEGER,
                departamento VARCHAR(50)
            )
            """;
        try (Connection conn = DatabaseUtil.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException | IOException e) {
            throw new RuntimeException("Failed to init table", e);
        }
    }

    @Override
    public void create(EmpleadoRecord empleado) {
        String sql = "INSERT INTO empleado (nombre, salario, edad, departamento) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, empleado.nombre());
            pstmt.setDouble(2, empleado.salario());
            pstmt.setInt(3, empleado.edad());
            pstmt.setString(4, empleado.departamento());
            pstmt.executeUpdate();
            // Update ID from generated
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    // Note: Record immutable, but for demo assume input id=0, not used
                }
            }
        } catch (SQLException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<EmpleadoRecord> readAll() {
        List<EmpleadoRecord> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, salario, edad, departamento FROM empleado";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                lista.add(new EmpleadoRecord(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getDouble("salario"),
                    rs.getInt("edad"),
                    rs.getString("departamento")
                ));
            }
        } catch (SQLException | IOException e) {
            throw new RuntimeException(e);
        }
        return lista;
    }

    @Override
    public void update(EmpleadoRecord empleado) {
        String sql = "UPDATE empleado SET nombre = ?, salario = ?, edad = ?, departamento = ? WHERE id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, empleado.nombre());
            pstmt.setDouble(2, empleado.salario());
            pstmt.setInt(3, empleado.edad());
            pstmt.setString(4, empleado.departamento());
            pstmt.setInt(5, empleado.id());
            pstmt.executeUpdate();
        } catch (SQLException | IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM empleado WHERE id = ?";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException | IOException e) {
            throw new RuntimeException(e);
        }
    }
}
