package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.controller;


import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao.LibrosDAO;
import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.Libros;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
@Controller
public class LibrosController {
    @RequestMapping("/")
    public String index(Model modeloJAGG){
        LibrosDAO librosDao = new LibrosDAO();
        ArrayList<Libros> listado;

        listado = librosDao.listadoLibros();
        modeloJAGG.addAttribute("libro", listado);
        modeloJAGG.addAttribute("mensaje", "");


        return "/index";

    }


    @RequestMapping("/eliminar/libro/{id}")
    public String eliminarLibro(Model modelo, @PathVariable int id){
        int eliminado;
        LibrosDAO librosDao = new LibrosDAO();
        ArrayList<Libros> listado;
        eliminado = librosDao.eliminarLibro(id);

        if (eliminado > 0){
            modelo.addAttribute("mensaje","El libro se elimino correctamente ");

        }else{
            modelo.addAttribute("mensaje","El libro no se elimino correctamente por un error");

        }
        return "/index";

    }

    @RequestMapping("/editar/libro/{id}")
    public String editarLibro(Model modelo, @PathVariable int id){
        LibrosDAO librosDao= new LibrosDAO();
        Libros libro;

        libro = librosDao.consultarLibro(id);
        if(libro!=null){
            modelo.addAttribute("libro", libro);
        }
        return "/ActualizarLibro";
    }

    @RequestMapping("/actualizar/libro")
    public String actualizarLibro(Model modelo, Libros libro){
        int actualizado;
        LibrosDAO librosDao = new LibrosDAO();
        ArrayList<Libros> listado;

        actualizado = librosDao.actualizarLibro(libro);

        if (actualizado > 0){
            listado = librosDao.listadoLibros();
            modelo.addAttribute("libro", listado);
            modelo.addAttribute("mensaje","libro actualizado");
        }else{
            modelo.addAttribute("mensaje", "Ah courrido un error al intentar actualizar");
        }

        return "/";
    }
    // Ruta GET para mostrar el formulario
    @GetMapping("/insertar/libro")
    public String mostrarFormulario(Model modeloJAGG) {
        modeloJAGG.addAttribute("libro", new Libros()); // Crea un objeto vacío para el formulario
        return "InsertarLibro"; // El nombre del archivo HTML
    }

    // Ruta POST para procesar los datos del formulario
    @PostMapping("/insertar/libro")
    public String insertarLibro(Model modeloJAGG, @ModelAttribute Libros libro) {
        int insertado;
        LibrosDAO librosDao = new LibrosDAO();
        ArrayList<Libros> listado;

        insertado = librosDao.crearLibro(libro);
        if (insertado > 0) {
            listado = librosDao.listadoLibros();
            modeloJAGG.addAttribute("libro", listado);
            modeloJAGG.addAttribute("mensaje", "libro insertado correctamente");
        } else {
            modeloJAGG.addAttribute("mensaje", "Error al intentar insertar los datos");
        }

        return "/"; // El nombre de la vista de tu índice
    }



}
