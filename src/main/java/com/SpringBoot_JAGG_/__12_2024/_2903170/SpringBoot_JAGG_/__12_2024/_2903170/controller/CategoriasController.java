package com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.controller;
import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.dao.CategoriasDAO;
import com.SpringBoot_JAGG_.__12_2024._2903170.SpringBoot_JAGG_.__12_2024._2903170.models.Categorias;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
@Controller
public class CategoriasController {
    @RequestMapping("/categoria")
    public String index(Model modeloJAGG){
        CategoriasDAO categoriasDao = new CategoriasDAO();
        ArrayList<Categorias> listado;

        listado = categoriasDao.listadoCategorias();
        modeloJAGG.addAttribute("categoria", listado);
        modeloJAGG.addAttribute("mensaje", "");


        return "/Categorias";

    }


    @RequestMapping("/eliminar/categoria/{id}")
    public String eliminarCategoria(Model modelo, @PathVariable int id){
        int eliminado;
        CategoriasDAO categoriasDao = new CategoriasDAO();
        ArrayList<Categorias> listado;
        eliminado = categoriasDao.eliminarCategoria(id);

        if (eliminado > 0){
            modelo.addAttribute("mensaje","La categoria se elimino correctamente ");

        }else{
            modelo.addAttribute("mensaje","La categoria no se elimino correctamente por un error");

        }
        return "/categoria";

    }

    @RequestMapping("/editar/categoria/{id}")
    public String editarCategoria(Model modelo, @PathVariable int id){
        CategoriasDAO categoriasDao= new CategoriasDAO();
        Categorias categoria;

        categoria = categoriasDao.consultarCategoria(id);
        if(categoria!=null){
            modelo.addAttribute("categoria", categoria);
        }
        return "/ActualizarCategoria";
    }

    @RequestMapping("/actualizar/categoria")
    public String actualizarCategoria(Model modelo, Categorias categoria){
        int actualizado;
        CategoriasDAO categoriasDao = new CategoriasDAO();
        ArrayList<Categorias> listado;

        actualizado = categoriasDao.actualizarCategoria(categoria);

        if (actualizado > 0){
            listado = categoriasDao.listadoCategorias();
            modelo.addAttribute("categoria", listado);
            modelo.addAttribute("mensaje","Categoria actualizada");
        }else{
            modelo.addAttribute("mensaje", "Ah courrido un error al intentar actualizar");
        }

        return "/categoria";
    }
    // Ruta GET para mostrar el formulario
    @GetMapping("/insertar/categoria")
    public String mostrarFormulario(Model modeloJAGG) {
        modeloJAGG.addAttribute("categoria", new Categorias()); // Crea un objeto vacío para el formulario
        return "/InsertarCategoria"; // El nombre del archivo HTML
    }

    // Ruta POST para procesar los datos del formulario
    @PostMapping("/insertar/categoria")
    public String insertarCategoria(Model modeloJAGG, @ModelAttribute Categorias categoria) {
        int insertado;
        CategoriasDAO categoriasDao = new CategoriasDAO();
        ArrayList<Categorias> listado;

        insertado = categoriasDao.crearCategoria(categoria);
        if (insertado > 0) {
            listado = categoriasDao.listadoCategorias();
            modeloJAGG.addAttribute("categoria", listado);
            modeloJAGG.addAttribute("mensaje", "categoria insertado correctamente");
        } else {
            modeloJAGG.addAttribute("mensaje", "Error al intentar insertar los datos");
        }

        return "/categoria"; // El nombre de la vista de tu índice
    }


}
