package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        // 1. URL actualizada con el nombre de tu esquema: travel_online_prueba
        String url = "jdbc:mysql://localhost:3306/travel_online_prueba";
        String user = "root";
        String password = "Juan199213"; // Asegúrate de que esta sea tu clave real

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();

            // --- OPERACIÓN: INSERT ---
            // Usamos formato de fecha YYYY-MM-DD para evitar errores en MySQL
            String insertQuery = "INSERT INTO clientes (nombre, fecha, correo) VALUES ('Carlos Ramirez', '2026-04-04', 'carlos@travel.com')";
            int rowsAffected = stmt.executeUpdate(insertQuery);

            if (rowsAffected > 0) {
                System.out.println(">>> Registro insertado correctamente");
            }

            // --- OPERACIÓN: UPDATE ---
            String updateQuery = "UPDATE clientes SET nombre = 'Carlos R. Editado' WHERE nombre = 'Carlos Ramirez'";
            int rowsUpdated = stmt.executeUpdate(updateQuery);

            if (rowsUpdated > 0) {
                System.out.println(">>> " + rowsUpdated + " fila(s) actualizada(s)");
            }

            // --- OPERACIÓN: DELETE ---
            // Ajustamos la lógica para borrar registros con IDs altos si existen
            String deleteQuery = "DELETE FROM clientes WHERE id >= 10";
            int rowsDeleted = stmt.executeUpdate(deleteQuery);
            System.out.println(">>> " + rowsDeleted + " fila(s) eliminada(s)");

            // --- CONSULTA FINAL: SELECT ---
            System.out.println("\n--- LISTADO ACTUAL DE CLIENTES ---");
            ResultSet rs = stmt.executeQuery("SELECT * FROM clientes");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Correo: " + rs.getString("correo"));
                System.out.println("Fecha: " + rs.getDate("fecha"));
                System.out.println("---------------------------------");
            }

        } catch (Exception e) {
            System.out.println("Error en la conexión: " + e.getMessage());
        }
    }
}