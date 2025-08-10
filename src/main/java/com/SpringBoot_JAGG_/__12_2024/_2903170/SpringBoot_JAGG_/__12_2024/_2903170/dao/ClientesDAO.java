package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao;



import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.Clientes;

import java.sql.*;
import java.util.ArrayList;


public class ClientesDAO {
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

    public ArrayList<Clientes> listadoClientes(){
        ArrayList<Clientes> listado =null;
        Clientes cliente;
        Statement stmt;
        ResultSet rs;
        String sql = "SELECT id_cliente, identificacion, nombres, apellidos, telefono, direccion, correo_electronico, estado FROM tbl_clientes";

        conectaBD();

        try{
            stmt = this.conn.createStatement();
            rs = stmt.executeQuery(sql);
            listado = new ArrayList<>();

            while (rs.next()){


                cliente = new Clientes(
                        rs.getString("identificacion"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("telefono"),
                        rs.getString("direccion"),
                        rs.getString("correo_electronico"),
                        rs.getString("estado")

                );
                cliente.setIdCliente(rs.getInt("id_cliente"));
                listado.add(cliente);
            }
            rs.close();
            stmt.close();
            this.conn.close();

        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }

        return listado;
    }

    public Clientes consultarCliente(int idCliente){
        Clientes cliente = null;
        PreparedStatement psmt;
        ResultSet rs;
        String sql = "SELECT id_cliente, identificacion, nombres, apellidos, telefono, direccion, correo_electronico, estado FROM tbl_clientes WHERE id_cliente = ?";

        conectaBD();

        try{
            psmt = this.conn.prepareStatement(sql);
            psmt.setInt(1, idCliente);
            rs = psmt.executeQuery();

            if (rs.next()){

                cliente = new Clientes(
                        rs.getString("identificacion"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("telefono"),
                        rs.getString("direccion"),
                        rs.getString("correo_electronico"),
                        rs.getString("estado")

                );

                cliente.setIdCliente(rs.getInt("id_cliente"));

            }
            rs.close();
            psmt.close();
            this.conn.close();

        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }
        return cliente;
    }


    public int crearCliente(Clientes cliente){
        int insertado = 0;
        PreparedStatement pstmt;
        String sql = "INSERT INTO tbl_clientes (identificacion, nombres, apellidos, telefono, direccion, correo_electronico,estado) VALUES( ?, ?, ?, ?,?, ?, ?)";

        conectaBD();


        try{

            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, cliente.getIdentificacion());
            pstmt.setString(2, cliente.getNombres());
            pstmt.setString(3, cliente.getApellidos());
            pstmt.setString(4, cliente.getTelefono());
            pstmt.setString(5, cliente.getDireccion());
            pstmt.setString(6, cliente.getCorreo());
            pstmt.setString(7, cliente.getEstado());


            insertado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();


        }catch (SQLException sqle){
            System.out.println("ERROR:" + sqle.toString());
        }
        return insertado;
    }


    public int actualizarCliente(Clientes cliente) {
        int actualizado = 0;
        PreparedStatement pstmt;
        String sql = "UPDATE tbl_clientes SET identificacion= ?, nombres = ?, apellidos = ?, telefono=?, direccion=?, correo_electronico=? ,estado = ? WHERE id_cliente = ?";

        conectaBD();
        try {
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, cliente.getIdentificacion());
            pstmt.setString(2, cliente.getNombres());
            pstmt.setString(3, cliente.getApellidos());
            pstmt.setString(4, cliente.getTelefono());
            pstmt.setString(5, cliente.getDireccion());
            pstmt.setString(6, cliente.getCorreo());
            pstmt.setString(7, cliente.getEstado());
            pstmt.setInt(8, cliente.getIdCliente());

            actualizado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();

        } catch (SQLException sqle) {
            System.out.println("ERROR:" + sqle.toString());
        }
        return actualizado;
    }

    public int eliminarCliente(int IdCliente){
        int eliminado = 0;
        PreparedStatement pstmt;
        String sql = "DELETE FROM tbl_clientes WHERE id_cliente = ?";
        conectaBD();

        try{
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setInt(1,IdCliente);
            eliminado = pstmt.executeUpdate();

            pstmt.close();
            this.conn.close();

        }catch (SQLException sqle) {
            System.out.println("ERROR:" + sqle.toString());
        }

        return eliminado;
    }

}
