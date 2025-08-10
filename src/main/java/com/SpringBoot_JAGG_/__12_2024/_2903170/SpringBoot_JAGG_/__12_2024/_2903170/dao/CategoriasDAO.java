package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao;


import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.Categorias;

import java.sql.*;
import java.util.ArrayList;

public class CategoriasDAO {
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

    public ArrayList<Categorias> listadoCategorias(){
        ArrayList<Categorias> listado =null;
        Categorias categoria;
        Statement stmt;
        ResultSet rs;
        String sql = "SELECT id_categoria, categoria, estado FROM tbl_categorias";

        conectaBD();

        try{
            stmt = this.conn.createStatement();
            rs = stmt.executeQuery(sql);
            listado = new ArrayList<>();

            while (rs.next()){


                categoria = new Categorias(
                        rs.getString("categoria"),
                        rs.getString("estado")

                );
                categoria.setIdCategoria(rs.getInt("id_categoria"));
                listado.add(categoria);
            }
            rs.close();
            stmt.close();
            this.conn.close();

        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }

        return listado;
    }

    public Categorias consultarCategoria(int idCategoria){
        Categorias categoria = null;
        PreparedStatement psmt;
        ResultSet rs;
        String sql = "SELECT id_categoria, categoria, estado FROM tbl_categorias WHERE id_categoria = ?";

        conectaBD();

        try{
            psmt = this.conn.prepareStatement(sql);
            psmt.setInt(1, idCategoria);
            rs = psmt.executeQuery();

            if (rs.next()){

                categoria = new Categorias(

                        rs.getString("categoria"),
                        rs.getString("estado")

                );

                categoria.setIdCategoria(rs.getInt("id_categoria"));

            }
            rs.close();
            psmt.close();
            this.conn.close();

        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }
        return categoria;
    }


    public int crearCategoria(Categorias categoria){
        int insertado = 0;
        PreparedStatement pstmt;
        String sql = "INSERT INTO tbl_categorias (categoria, estado) VALUES(?, ?)";

        conectaBD();


        try{

            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, categoria.getCategoria());
            pstmt.setString(2, categoria.getEstado());


            insertado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();


        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }
        return insertado;
    }


    public int actualizarCategoria(Categorias categoria) {
        int actualizado = 0;
        PreparedStatement pstmt;
        String sql = "UPDATE tbl_categorias SET categoria=? ,estado = ? WHERE id_categoria = ?";

        conectaBD();
        try {
            pstmt = this.conn.prepareStatement(sql);

            pstmt.setString(1, categoria.getCategoria());
            pstmt.setString(2, categoria.getEstado());
            pstmt.setInt(3, categoria.getIdCategoria());

            actualizado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();

        } catch (SQLException sqle) {
            System.out.println("ERROR:" + sqle.toString());
        }
        return actualizado;
    }

    public int eliminarCategoria(int IdCategoria){
        int eliminado = 0;
        PreparedStatement pstmt;
        String sql = "DELETE FROM tbl_categorias WHERE id_categoria = ?";
        conectaBD();

        try{
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setInt(1,IdCategoria);
            eliminado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();

        }catch (SQLException sqle) {
            System.out.println("ERROR:" + sqle.toString());
        }

        return eliminado;
    }


}
