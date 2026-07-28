package com.utp.ventasMVC.service;
import com.utp.ventasMVC.model.Producto;
import org.springframework.data.domain.Page;
import java.util.List;
public interface ProductoService {
    Producto guardar(Producto producto);
   // List<Producto> listar();
    Page<Producto> listar(int page);
    Producto buscar(Integer id);
    void eliminar(Integer id);
}
