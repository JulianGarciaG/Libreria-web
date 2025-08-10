package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao;

import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.Autores;

import java.sql.*;
import java.util.ArrayList;

public class AutoresDAO {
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

    public ArrayList<Autores> listadoAutores(){
        ArrayList<Autores> listado=null;
        Autores autor;
        Statement stmt;
        ResultSet rs;
        String sql = "SELECT id_autor, nombres, apellidos, estado FROM tbl_autores";

        conectaBD();

        try{
            stmt = this.conn.createStatement();
            rs = stmt.executeQuery(sql);
            listado = new ArrayList<>();

            while (rs.next()){


                autor = new Autores(rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("estado")
                );
                autor.setIdAutor(rs.getInt("id_autor"));
                listado.add(autor);
            }
            rs.close();
            stmt.close();
            this.conn.close();

        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }

        return listado;
    }

    public Autores consultarAutor(int idAutor){
        Autores autor = null;
        PreparedStatement psmt;
        ResultSet rs;
        String sql = "SELECT id_autor, nombres, apellidos, estado FROM tbl_autores WHERE id_autor = ?";

        conectaBD();

        try{
            psmt = this.conn.prepareStatement(sql);
            psmt.setInt(1, idAutor);
            rs = psmt.executeQuery();

            if (rs.next()){

                autor = new Autores(
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("estado"));
                autor.setIdAutor(rs.getInt("id_autor"));

            }
            rs.close();
            psmt.close();
            this.conn.close();

        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }
        return autor;
    }


    public int crearAutor(Autores autor){
        int insertado = 0;
        PreparedStatement pstmt;
        String sql = "INSERT INTO tbl_autores (nombres, apellidos, estado) VALUES(?, ?, ?)";

        conectaBD();


        try{

            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, autor.getNombres());
            pstmt.setString(2, autor.getApelldos());
            pstmt.setString(3, autor.getEstado());


            insertado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();


        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }
        return insertado;
    }


    public int actualizarAutor(Autores autor) {
        int actualizado = 0;
        PreparedStatement pstmt;
        String sql = "UPDATE tbl_autores SET nombres = ?, apellidos = ?, estado = ? WHERE id_autor = ?";

        conectaBD();
        try {
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, autor.getNombres());
            pstmt.setString(2, autor.getApelldos());
            pstmt.setString(3, autor.getEstado());
            pstmt.setInt(4, autor.getIdAutor());

            actualizado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();

        } catch (SQLException sqle) {
            System.out.println("ERROR:" + sqle.toString());
        }
        return actualizado;
    }

    public int eliminarAutor(int IdAutor){
        int eliminado = 0;
        PreparedStatement pstmt;
        String sql = "DELETE FROM tbl_autores WHERE id_autor = ?";
        conectaBD();

        try{
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setInt(1,IdAutor);
            eliminado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();

        }catch (SQLException sqle) {
            System.out.println("ERROR:" + sqle.toString());
        }

        return eliminado;
    }


}
