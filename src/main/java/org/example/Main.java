package org.example;
import java.util.Scanner;
import java.sql.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String contraseña = "ribera";



        try (Connection conn = DriverManager.getConnection(url, usuario, contraseña)){
            System.out.println("Indica la nacionalidad para filtrar");
            String pais = sc.nextLine();

            String sql = "SELECT CICLISTA.ID_CICLISTA AS IDCICLISTA, " +
                    "CICLISTA.NOMBRE AS NOMBRE, CICLISTA.NACIONALIDAD AS NACIONALIDAD, " +
                    "CICLISTA.EDAD AS EDAD, EQUIPO.NOMBRE AS EQUIPO " +
                    "FROM CICLISTA " +
                    "JOIN EQUIPO ON CICLISTA.ID_EQUIPO = EQUIPO.ID_EQUIPO " +
                    "WHERE CICLISTA.NACIONALIDAD = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1,pais);
            ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    int idCiclista = rs.getInt("IDCICLISTA");

                    String CNombre = rs.getString("NOMBRE");
                    String Nacionalidad = rs.getString("NACIONALIDAD");
                    int Edad = rs.getInt("EDAD");
                    String ENombre = rs.getString("EQUIPO");

                System.out.println("id; " +idCiclista+ " Nombre ;"  +ENombre+ "" +
                        " Nacionalidad ; " + Nacionalidad+ " Edad ; "+Edad+"" +
                        " Equipo ; " +ENombre);
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

