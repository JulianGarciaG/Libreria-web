package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.controller;


import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao.ClientesDAO;
import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.Clientes;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@Controller
public class ClientesController {
    @RequestMapping("/cliente")
    public String index(Model modeloJAGG){
        ClientesDAO clientesDao = new ClientesDAO();
        ArrayList<Clientes> listado;

        listado = clientesDao.listadoClientes();
        modeloJAGG.addAttribute("cliente", listado);
        modeloJAGG.addAttribute("mensaje", "");


        return "/Clientes";

    }


    @RequestMapping("/eliminar/cliente/{id}")
    public String eliminarCliente(Model modelo, @PathVariable int id){
        int eliminado;
        ClientesDAO clientesDao = new ClientesDAO();
        ArrayList<Clientes> listado;
        eliminado = clientesDao.eliminarCliente(id);

        if (eliminado > 0){
            modelo.addAttribute("mensaje","El cliente se elimino correctamente ");

        }else{
            modelo.addAttribute("mensaje","El cliente no se elimino correctamente por un error");

        }
        return "/cliente";

    }

    @RequestMapping("/editar/cliente/{id}")
    public String editarCliente(Model modelo, @PathVariable int id){
        ClientesDAO clientesDao= new ClientesDAO();
        Clientes cliente;

        cliente = clientesDao.consultarCliente(id);
        if(cliente!=null){
            modelo.addAttribute("cliente", cliente);
        }
        return "/ActualizarCliente";
    }

    @RequestMapping("/actualizar/cliente")
    public String actualizarCliente(Model modelo, Clientes cliente){
        int actualizado;
        ClientesDAO clientesDao = new ClientesDAO();
        ArrayList<Clientes> listado;

        actualizado = clientesDao.actualizarCliente(cliente);

        if (actualizado > 0){
            listado = clientesDao.listadoClientes();
            modelo.addAttribute("cliente", listado);
            modelo.addAttribute("mensaje","Registro actualizado");
        }else{
            modelo.addAttribute("mensaje", "Ah courrido un error al intentar actualizar");
        }

        return "/cliente";
    }
    // Ruta GET para mostrar el formulario
    @GetMapping("/insertar/cliente")
    public String mostrarFormulario(Model modeloJAGG) {
        modeloJAGG.addAttribute("cliente", new Clientes()); // Crea un objeto vacío para el formulario
        return "/InsertarCliente"; // El nombre del archivo HTML
    }

    // Ruta POST para procesar los datos del formulario
    @PostMapping("/insertar/cliente")
    public String insertarAutor(Model modeloJAGG, @ModelAttribute Clientes cliente) {
        int insertado;
        ClientesDAO clientesDao = new ClientesDAO();
        ArrayList<Clientes> listado;

        insertado = clientesDao.crearCliente(cliente);
        if (insertado > 0) {
            listado = clientesDao.listadoClientes();
            modeloJAGG.addAttribute("cliente", listado);
            modeloJAGG.addAttribute("mensaje", "Registro insertado correctamente");
        } else {
            modeloJAGG.addAttribute("mensaje", "Error al intentar insertar los datos");
        }

        return "/cliente"; // El nombre de la vista de tu índice
    }


}
