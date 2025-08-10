package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.controller;



import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao.LibroAutorDAO;
import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.LibroAutor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
@Controller
public class LibroAutorController {
    @RequestMapping("/libroAutor")
    public String index(Model modeloJAGG) {
        LibroAutorDAO librosAutorDao = new LibroAutorDAO();
        ArrayList<LibroAutor> listado;

        listado = librosAutorDao.listadoLibroAutor();
        modeloJAGG.addAttribute("libroAutor", listado);
        modeloJAGG.addAttribute("mensaje", "");

        return "/"; // Página principal
    }

    @RequestMapping("/eliminar/libroAutor/{idAutor}/{isbn}")
    public String eliminarLibroAutor(Model modelo, @PathVariable int idAutor, @PathVariable int isbn) {
        int eliminado;
        LibroAutorDAO librosAutorDao = new LibroAutorDAO();

        eliminado = librosAutorDao.eliminarLibroAutor(idAutor, isbn);

        if (eliminado > 0) {
            modelo.addAttribute("mensaje", "El registro se eliminó correctamente.");
        } else {
            modelo.addAttribute("mensaje", "El registro no se pudo eliminar debido a un error.");
        }

        return "/"; // Página principal
    }

    @RequestMapping("/editar/libroAutor/{idAutor}/{isbn}")
    public String editarLibroAutor(Model modelo, @PathVariable int idAutor, @PathVariable int isbn) {
        LibroAutorDAO librosAutorDao = new LibroAutorDAO();
        LibroAutor libroAutor;

        libroAutor = librosAutorDao.consultarLibroAutor(idAutor, isbn);

        if (libroAutor != null) {
            modelo.addAttribute("libroAutor", libroAutor);
        }
        return "/EditarLibro"; // Vista para editar
    }

    @RequestMapping("/actualizar/libroAutor")
    public String actualizarLibroAutor(Model modelo, LibroAutor libroAutor) {
        int actualizado;
        LibroAutorDAO librosAutorDao = new LibroAutorDAO();
        ArrayList<LibroAutor> listado;

        actualizado = librosAutorDao.actualizarLibroAutor(libroAutor);

        if (actualizado > 0) {
            listado = librosAutorDao.listadoLibroAutor();
            modelo.addAttribute("libroAutor", listado);
            modelo.addAttribute("mensaje", "Registro actualizado correctamente.");
        } else {
            modelo.addAttribute("mensaje", "Ocurrió un error al intentar actualizar el registro.");
        }

        return "/"; // Página principal
    }

    @GetMapping("/insertar/libroAutor")
    public String mostrarFormulario(Model modeloJAGG) {
        modeloJAGG.addAttribute("libroAutor", new LibroAutor()); // Crea un objeto vacío para el formulario
        return "/InsertarLibro"; // Vista para insertar
    }

    @PostMapping("/insertar/libroAutor")
    public String insertarLibroAutor(Model modeloJAGG, @ModelAttribute LibroAutor libroAutor) {
        int insertado;
        LibroAutorDAO librosAutorDao = new LibroAutorDAO();
        ArrayList<LibroAutor> listado;

        insertado = librosAutorDao.crearLibroAutor(libroAutor);
        if (insertado > 0) {
            listado = librosAutorDao.listadoLibroAutor();
            modeloJAGG.addAttribute("libroAutor", listado);
            modeloJAGG.addAttribute("mensaje", "Registro insertado correctamente.");
        } else {
            modeloJAGG.addAttribute("mensaje", "Error al intentar insertar los datos.");
        }

        return "/"; // Página principal
    }
}
