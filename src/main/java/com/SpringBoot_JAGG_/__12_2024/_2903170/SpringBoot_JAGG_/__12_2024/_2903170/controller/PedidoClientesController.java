package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.controller;


import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao.PedidoClientesDAO;
import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.PedidoClientes;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
@Controller
public class PedidoClientesController {
    @RequestMapping("/pedidoCliente")
    public String index(Model modeloJAGG) {
        PedidoClientesDAO pedidoClientesDao = new PedidoClientesDAO();
        ArrayList<PedidoClientes> listado;

        listado = pedidoClientesDao.listadoPedidos(); // Listado de pedidos
        modeloJAGG.addAttribute("pedidoCliente", listado);
        modeloJAGG.addAttribute("mensaje", "");

        return "PedidoCliente"; // Página principal
    }

    @RequestMapping("/eliminar/pedidoCliente/{idPedido}")
    public String eliminarPedidoCliente(Model modelo, @PathVariable int idPedido) {
        int eliminado;
        PedidoClientesDAO pedidoClientesDao = new PedidoClientesDAO();

        eliminado = pedidoClientesDao.eliminarPedido(idPedido); // Eliminación de un pedido por idPedido

        if (eliminado > 0) {
            modelo.addAttribute("mensaje", "El pedido se eliminó correctamente.");
        } else {
            modelo.addAttribute("mensaje", "El pedido no se pudo eliminar debido a un error.");
        }

        return "/pedidoCliente"; // Página principal
    }

    @RequestMapping("/editar/pedidoCliente/{idPedido}")
    public String editarPedidoCliente(Model modelo, @PathVariable int idPedido) {
        PedidoClientesDAO pedidoClientesDao = new PedidoClientesDAO();
        PedidoClientes pedidoCliente;

        pedidoCliente = pedidoClientesDao.consultarPedido(idPedido); // Consultar el pedido por idPedido

        if (pedidoCliente != null) {
            modelo.addAttribute("pedidoCliente", pedidoCliente);
        }
        return "ActualizarPedidoCliente"; // Vista para editar el pedido
    }

    @RequestMapping("/actualizar/pedidoCliente")
    public String actualizarPedidoCliente(Model modelo, PedidoClientes pedidoCliente) {
        int actualizado;
        PedidoClientesDAO pedidoClientesDao = new PedidoClientesDAO();
        ArrayList<PedidoClientes> listado;

        actualizado = pedidoClientesDao.actualizarPedido(pedidoCliente); // Actualización del pedido

        if (actualizado > 0) {
            listado = pedidoClientesDao.listadoPedidos(); // Obtener el listado actualizado
            modelo.addAttribute("pedidoCliente", listado);
            modelo.addAttribute("mensaje", "Pedido actualizado correctamente.");
        } else {
            modelo.addAttribute("mensaje", "Ocurrió un error al intentar actualizar el pedido.");
        }

        return "/pedidoCliente"; // Página principal
    }

    @GetMapping("/insertar/pedidoCliente")
    public String mostrarFormulario(Model modeloJAGG) {
        modeloJAGG.addAttribute("pedidoCliente", new PedidoClientes()); // Crea un objeto vacío para el formulario
        return "InsertarPedidoCliente"; // Vista para insertar un nuevo pedido
    }

    @PostMapping("/insertar/pedidoCliente")
    public String insertarPedidoCliente(Model modeloJAGG, @ModelAttribute PedidoClientes pedidoCliente) {
        int insertado;
        PedidoClientesDAO pedidoClientesDao = new PedidoClientesDAO();
        ArrayList<PedidoClientes> listado;

        insertado = pedidoClientesDao.crearPedido(pedidoCliente); // Inserción del nuevo pedido
        if (insertado > 0) {
            listado = pedidoClientesDao.listadoPedidos(); // Obtener el listado actualizado
            modeloJAGG.addAttribute("pedidoCliente", listado);
            modeloJAGG.addAttribute("mensaje", "Pedido insertado correctamente.");
        } else {
            modeloJAGG.addAttribute("mensaje", "Error al intentar insertar el pedido.");
        }

        return "/pedidoCliente"; // Página principal
    }


}
