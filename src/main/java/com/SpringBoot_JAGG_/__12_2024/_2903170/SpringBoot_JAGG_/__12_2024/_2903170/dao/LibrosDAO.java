package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao;


import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.Libros;

import java.sql.*;
import java.util.ArrayList;

public class LibrosDAO {
    private Connection conn;

    private void conectaBD(){
        this.conn = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.conn = DriverManager.getConnection("jdbc:mysql://localhost/libreriaJAGGbd2903170", "root", "1234");

        }catch (ClassNotFoundException | SQLException ex){
            System.out.println("Error" + ex.toString());
        }
    }

    public ArrayList<Libros> listadoLibros(){
        ArrayList<Libros> listado =null;
        Libros libro;
        Statement stmt;
        ResultSet rs;
        String sql = "SELECT isbn, titulo, fecha_pub, id_categoria, precio, portada, cantidad_stock, estado FROM tbl_libros";

        conectaBD();

        try{
            stmt = this.conn.createStatement();
            rs = stmt.executeQuery(sql);
            listado = new ArrayList<>();

            while (rs.next()){


                libro = new Libros(
                        rs.getString("titulo"),
                        rs.getDate("fecha_pub"),
                        rs.getInt("id_categoria"),
                        rs.getInt("precio"),
                        rs.getString("portada"),
                        rs.getInt("cantidad_stock"),
                        rs.getString("estado")

                );
                libro.setIsbn(rs.getInt("isbn"));
                listado.add(libro);
            }
            rs.close();
            stmt.close();
            this.conn.close();

        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }

        return listado;
    }

    public Libros consultarLibro(int idLibro){
        Libros libro = null;
        PreparedStatement psmt;
        ResultSet rs;
        String sql = "SELECT isbn, titulo, fecha_pub, id_categoria, precio, portada, cantidad_stock, estado FROM tbl_libros WHERE isbn = ?";

        conectaBD();

        try{
            psmt = this.conn.prepareStatement(sql);
            psmt.setInt(1, idLibro);
            rs = psmt.executeQuery();

            if (rs.next()){

                libro = new Libros(
                        rs.getString("titulo"),
                        rs.getDate("fecha_pub"),
                        rs.getInt("id_categoria"),
                        rs.getInt("precio"),
                        rs.getString("portada"),
                        rs.getInt("cantidad_stock"),
                        rs.getString("estado")

                );

                libro.setIsbn(rs.getInt("isbn"));

            }
            rs.close();
            psmt.close();
            this.conn.close();

        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }
        return libro;
    }


    public int crearLibro(Libros libro){
        int insertado = 0;
        PreparedStatement pstmt;
        String sql = "INSERT INTO tbl_libros (titulo, fecha_pub, id_categoria, precio, portada, cantidad_stock, estado) VALUES( ?, ?, ?, ?,?, ?, ?)";

        conectaBD();


        try{

            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, libro.getTitulo());
            pstmt.setDate(2, libro.getFechaPublicacion());
            pstmt.setInt(3, libro.getIdCategoria());
            pstmt.setInt(4, libro.getPrecio());
            pstmt.setString(5, libro.getPortada());
            pstmt.setInt(6, libro.getCantidadStock());
            pstmt.setString(7, libro.getEstado());


            insertado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();


        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }
        return insertado;
    }


    public int actualizarLibro(Libros libro) {
        int actualizado = 0;
        PreparedStatement pstmt;
        String sql = "UPDATE tbl_libros SET titulo= ?, fecha_pub = ?, id_categoria = ?, precio = ?, portada = ?, cantidad_stock = ?, estado = ? WHERE isbn = ?";

        conectaBD();
        try {
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, libro.getTitulo());
            pstmt.setDate(2, libro.getFechaPublicacion());
            pstmt.setInt(3, libro.getIdCategoria());
            pstmt.setInt(4, libro.getPrecio());
            pstmt.setString(5, libro.getPortada());
            pstmt.setInt(6, libro.getCantidadStock());
            pstmt.setString(7, libro.getEstado());
            pstmt.setInt(8, libro.getIsbn());

            actualizado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();

        } catch (SQLException sqle) {
            System.out.println("ERROR:" + sqle.toString());
        }
        return actualizado;
    }

    public int eliminarLibro(int IdLibro){
        int eliminado = 0;
        PreparedStatement pstmt;
        String sql = "DELETE FROM tbl_libros WHERE isbn = ?";
        conectaBD();

        try{
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setInt(1,IdLibro);
            eliminado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();

        }catch (SQLException sqle) {
            System.out.println("ERROR:" + sqle.toString());
        }

        return eliminado;
    }


}
