package org.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/travel_online_prueba";
        String user = "root";
        String password = "TU_PASSWORD";

        try {
            Connection conn = DriverManager.getConnection(url, user, password);
            Statement stmt = conn.createStatement();

            String query = "SELECT * FROM clientes";
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String correo = rs.getString("correo");
                String fecha = rs.getString("fecha");

                System.out.println(id + " - " + nombre + " - " + correo + " - " + fecha);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}