package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao;


import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.PedidoClientes;

import java.sql.*;
import java.util.ArrayList;
public class PedidoClientesDAO {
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

    public ArrayList<PedidoClientes> listadoPedidos() {
        ArrayList<PedidoClientes> listado = null;
        PedidoClientes pedidoCliente;
        Statement stmt;
        ResultSet rs;
        String sql = "SELECT id_pedido, nro_pedido, idcliente, ISBN, fecha_pedido, cantidad, sub_total, estado FROM tbl_pedido_clientes";

        conectaBD();

        try {
            stmt = this.conn.createStatement();
            rs = stmt.executeQuery(sql);
            listado = new ArrayList<>();

            while (rs.next()) {
                pedidoCliente = new PedidoClientes(
                        rs.getInt("nro_pedido"),
                        rs.getInt("idcliente"),
                        rs.getInt("ISBN"),
                        rs.getDate("fecha_pedido"),
                        rs.getInt("cantidad"),
                        rs.getInt("sub_total"),
                        rs.getString("estado")
                );
                pedidoCliente.setIdPedido(rs.getInt("id_pedido")); // Establece el ID del pedido
                listado.add(pedidoCliente);
            }
            rs.close();
            stmt.close();
            this.conn.close();
        } catch (SQLException sqle) {
            System.out.println("ERROR: " + sqle.toString());
        }

        return listado;
    }

    public PedidoClientes consultarPedido(int idPedido) {
        PedidoClientes pedidoCliente = null;
        PreparedStatement psmt;
        ResultSet rs;
        String sql = "SELECT id_pedido, nro_pedido, idcliente, ISBN, fecha_pedido, cantidad, sub_total, estado FROM tbl_pedido_clientes WHERE id_pedido = ?";

        conectaBD();

        try {
            psmt = this.conn.prepareStatement(sql);
            psmt.setInt(1, idPedido);
            rs = psmt.executeQuery();

            if (rs.next()) {
                pedidoCliente = new PedidoClientes(
                        rs.getInt("nro_pedido"),
                        rs.getInt("idcliente"),
                        rs.getInt("ISBN"),
                        rs.getDate("fecha_pedido"),
                        rs.getInt("cantidad"),
                        rs.getInt("sub_total"),
                        rs.getString("estado")
                );
                pedidoCliente.setIdPedido(rs.getInt("id_pedido"));
            }
            rs.close();
            psmt.close();
            this.conn.close();
        } catch (SQLException sqle) {
            System.out.println("ERROR: " + sqle.toString());
        }

        return pedidoCliente;
    }

    public int crearPedido(PedidoClientes pedidoCliente) {
        int insertado = 0;
        PreparedStatement pstmt;
        String sql = "INSERT INTO tbl_pedido_clientes (nro_pedido, idcliente, ISBN, fecha_pedido, cantidad, sub_total, estado) VALUES (?, ?, ?, ?, ?, ?, ?)";

        conectaBD();

        try {
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setInt(1, pedidoCliente.getNroPedido());
            pstmt.setInt(2, pedidoCliente.getIdCliente());
            pstmt.setInt(3, pedidoCliente.getIsbn());
            pstmt.setDate(4, new java.sql.Date(pedidoCliente.getFechaPedido().getTime()));
            pstmt.setInt(5, pedidoCliente.getCantidad());
            pstmt.setInt(6, pedidoCliente.getSubTotal());
            pstmt.setString(7, pedidoCliente.getEstado());

            insertado = pstmt.executeUpdate();
            pstmt.close();
            this.conn.close();
        } catch (SQLException sqle) {
            System.out.println("ERROR: " + sqle.toString());
        }

        return insertado;
    }

    public int actualizarPedido(PedidoClientes pedidoCliente) {
        int actualizado = 0;
        PreparedStatement pstmt;
        String sql = "UPDATE tbl_pedido_clientes SET estado = ? WHERE id_pedido = ?";

        conectaBD();

        try {
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setString(1, pedidoCliente.getEstado());
            pstmt.setInt(2, pedidoCliente.getIdPedido());

            actualizado = pstmt.executeUpdate();
            pstmt.close();
            this.conn.close();
        } catch (SQLException sqle) {
            System.out.println("ERROR: " + sqle.toString());
        }

        return actualizado;
    }

    public int eliminarPedido(int idPedido) {
        int eliminado = 0;
        PreparedStatement pstmt;
        String sql = "DELETE FROM tbl_pedido_clientes WHERE id_pedido = ?";

        conectaBD();

        try {
            pstmt = this.conn.prepareStatement(sql);
            pstmt.setInt(1, idPedido);

            eliminado = pstmt.executeUpdate();
            pstmt.close();
            this.conn.close();
        } catch (SQLException sqle) {
            System.out.println("ERROR: " + sqle.toString());
        }

        return eliminado;
    }


}
