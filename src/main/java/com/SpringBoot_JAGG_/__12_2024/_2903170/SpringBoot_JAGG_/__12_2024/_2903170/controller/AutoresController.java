package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.controller;

import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao.AutoresDAO;
import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.Autores;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
@Controller

public class AutoresController {
    @RequestMapping("/autor")
    public String index(Model modeloJAGG){
        AutoresDAO personasDao = new AutoresDAO();
        ArrayList<Autores> listado;

        listado = personasDao.listadoAutores();
        modeloJAGG.addAttribute("autor", listado);
        modeloJAGG.addAttribute("mensaje", "");


        return "/Autores";

    }


    @RequestMapping("/eliminar/autor/{id}")
    public String eliminarAutor(Model modelo, @PathVariable int id){
        int eliminado;
        AutoresDAO autoresDAO = new AutoresDAO();
        ArrayList<Autores> listado;
        eliminado = autoresDAO.eliminarAutor(id);

        if (eliminado > 0){
            modelo.addAttribute("mensaje","El autor se elimino correctamente ");

        }else{
            modelo.addAttribute("mensaje","El autor no se elimino correctamente por un error");

        }
        return "/autor";

    }

    @RequestMapping("/editar/autor/{id}")
    public String editarAutor(Model modelo, @PathVariable int id){
        AutoresDAO autoresDAO= new AutoresDAO();
        Autores autor;

        autor = autoresDAO.consultarAutor(id);
        if(autor!=null){
            modelo.addAttribute("autor", autor);
        }
        return "/ActualizarAutor";
    }

    @RequestMapping("/actualizar/autor")
    public String actualizarAutor(Model modelo, Autores autor){
        int actualizado;
        AutoresDAO autoresDao = new AutoresDAO();
        ArrayList<Autores> listado;

        actualizado = autoresDao.actualizarAutor(autor);

        if (actualizado > 0){
            listado = autoresDao.listadoAutores();
            modelo.addAttribute("autor", listado);
            modelo.addAttribute("mensaje","Registro actualizado");
        }else{
            modelo.addAttribute("mensaje", "Ah courrido un error al intentar actualizar");
        }

        return "/autor";
    }
    // Ruta GET para mostrar el formulario
    @GetMapping("/insertar/autor")
    public String mostrarFormulario(Model modeloJAGG) {
        modeloJAGG.addAttribute("autor", new Autores()); // Crea un objeto vacío para el formulario
        return "InsertarAutor"; // El nombre del archivo HTML
    }

    // Ruta POST para procesar los datos del formulario
    @PostMapping("/insertar/autor")
    public String insertarAutor(Model modeloJAGG, @ModelAttribute Autores autor) {
        int insertado;
        AutoresDAO autoresDao = new AutoresDAO();
        ArrayList<Autores> listado;

        insertado = autoresDao.crearAutor(autor);
        if (insertado > 0) {
            listado = autoresDao.listadoAutores();
            modeloJAGG.addAttribute("autor", listado);
            modeloJAGG.addAttribute("mensaje", "Registro insertado correctamente");
        } else {
            modeloJAGG.addAttribute("mensaje", "Error al intentar insertar los datos");
        }

        return "redirect:/autor"; // El nombre de la vista de tu índice
    }

}
