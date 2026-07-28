package com.utp.ventasMVC.controller;
import com.utp.ventasMVC.model.Producto;
import com.utp.ventasMVC.service.CategoriaService;
import com.utp.ventasMVC.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/productos")
public class ProductoController {
    @Autowired
    private ProductoService service ;
    @Autowired
    private CategoriaService categoriaService ;
    @GetMapping
    public String listar(Model model){
       // model.addAttribute("productos",service.listar());
        return "producto/listar";
    }
    @GetMapping("/nuevo")
    public String nuevo(Model model){
        model.addAttribute("producto",new Producto());
        model.addAttribute("categoria",categoriaService.listar());
        return "producto/form";
    }
    @PostMapping("/guardar")
    public String guardar(@Valid Producto producto, BindingResult resultado){
        if(resultado.hasErrors()){
            return "producto/form";
        }
        service.guardar(producto);
        return "redirect:/productos";
    }
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model){
        model.addAttribute("producto",service.buscar(id));
        model.addAttribute("categoria",categoriaService.listar());
        return "producto/form";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id){
        service.eliminar(id);
        return "redirect:/productos";
    }
}
