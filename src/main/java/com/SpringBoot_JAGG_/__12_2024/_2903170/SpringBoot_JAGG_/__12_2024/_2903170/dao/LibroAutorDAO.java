package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao;


import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.LibroAutor;

import java.sql.*;
import java.util.ArrayList;
public class LibroAutorDAO {

    private Connection conn;

    private void conectaBD() {
        this.conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.conn = DriverManager.getConnection("jdbc:mysql://localhost/libreriaJAGGbd2903170", "root", "1234");
        } catch (ClassNotFoundException | SQLException ex) {
            System.out.println("Error: " + ex.toString());
        }
    }

    public ArrayList<LibroAutor> listadoLibroAutor() {
        ArrayList<LibroAutor> listado = null;
        LibroAutor libroAutor;
        Statement stmt;
        ResultSet rs;
        String sql = "SELECT id_autor, isbn, estado FROM tbl_libro_por_autor";

        conectaBD();

        try {
            stmt = this.conn.createStatement();
            rs = stmt.executeQuery(sql);
            listado = new ArrayList<>();

            while (rs.next()) {
                libroAutor = new LibroAutor(
                        rs.getInt("id_autor"),
                        rs.getInt("isbn"),
                        rs.getString("estado")
                );
                listado.add(libroAutor);
            }
            rs.close();
            stmt.close();
            this.conn.close();
        } catch (SQLException sqle) {
            System.out.println("ERROR: " + sqle.toString());
        }

        return listado;
    }

    public LibroAutor consultarLibroAutor(int idAutor, int isbn) {
        LibroAutor libroAutor = null;
        PreparedStatement psmt;
        ResultSet rs;
        String sql = "SELECT id_autor, isbn, estado FROM tbl_libro_por_autor WHERE id_autor = ? AND isbn = ?";

        conectaBD();

        try {
            psmt = this.conn.prepareStatement(sql);
            psmt.setInt(1, idAutor);
            psmt.setInt(2, isbn);
            rs = psmt.executeQuery();

            if (rs.next()) {
                libroAutor = new LibroAutor(
                        rs.getInt("id_autor"),
                        rs.getInt("isbn"),
                        rs.getString("estado")
                );
            }
            rs.close();
            psmt.close();
            this.conn.close();
        } catch (SQLException sqle) {
            System.out.println("ERROR: " + sqle.toString());
        }
        return libroAutor;
    }

    public int crearLibroAutor(LibroAutor libroAutor) {
        int insertado = 0;
        PreparedStatement pstmt;
        String sql = "INSERT INTO tbl_libro_por_autor (id_autor, isbn, estado) VALUES (?, ?, ?)";

        conectaBD();

        try {
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setInt(1, libroAutor.getIdAutor());
            pstmt.setInt(2, libroAutor.getIsbn());
            pstmt.setString(3, libroAutor.getEstado());

            insertado = pstmt.executeUpdate();
            pstmt.close();
            this.conn.close();
        } catch (SQLException sqle) {
            System.out.println("ERROR: " + sqle.toString());
        }
        return insertado;
    }

    public int actualizarLibroAutor(LibroAutor libroAutor) {
        int actualizado = 0;
        PreparedStatement pstmt;
        String sql = "UPDATE tbl_libro_por_autor SET estado = ? WHERE id_autor = ? AND isbn = ?";

        conectaBD();

        try {
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, libroAutor.getEstado());
            pstmt.setInt(2, libroAutor.getIdAutor());
            pstmt.setInt(3, libroAutor.getIsbn());

            actualizado = pstmt.executeUpdate();
            pstmt.close();
            this.conn.close();
        } catch (SQLException sqle) {
            System.out.println("ERROR: " + sqle.toString());
        }
        return actualizado;
    }

    public int eliminarLibroAutor(int idAutor, int isbn) {
        int eliminado = 0;
        PreparedStatement pstmt;
        String sql = "DELETE FROM tbl_libro_por_autor WHERE id_autor = ? AND isbn = ?";

        conectaBD();

        try {
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setInt(1, idAutor);
            pstmt.setInt(2, isbn);

            eliminado = pstmt.executeUpdate();
            pstmt.close();
            this.conn.close();
        } catch (SQLException sqle) {
            System.out.println("ERROR: " + sqle.toString());
        }
        return eliminado;
    }

}
