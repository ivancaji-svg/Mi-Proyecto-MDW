package com.utp.ventasMVC.controller;

import com.utp.ventasMVC.model.Categoria;
import com.utp.ventasMVC.repository.CategoriaRepository;
import com.utp.ventasMVC.service.CategoriaService;
import com.utp.ventasMVC.service.impl.CategoriaServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.print.attribute.standard.PresentationDirection;

@Controller
@RequestMapping("/categorias")
public class CategoriaController {
    @Autowired
    private CategoriaService service ;
    @GetMapping
    public String listar(Model model){
        model.addAttribute("categorias",service.listar());
        return "categoria/listar";
    }
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("categoria",new Categoria());
        return "categoria/form";
    }
    @PostMapping("/guardar")
    public String guardar(@Valid Categoria categoria, BindingResult resultado){
      if(resultado.hasErrors()){
          return "categoria/form";
      }
      service.guardar(categoria);
      return "redirect:/categorias";
    }
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model){
        model.addAttribute("categoria",service.buscar(id));
        return "categoria/form";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id){
       service.eliminar(id);
        return "redirect:/categorias";
    }
}
