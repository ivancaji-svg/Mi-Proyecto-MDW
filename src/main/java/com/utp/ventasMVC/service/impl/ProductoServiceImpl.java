package com.utp.ventasMVC.service.impl;

import com.utp.ventasMVC.model.Categoria;
import com.utp.ventasMVC.model.Producto;
import com.utp.ventasMVC.repository.CategoriaRepository;
import com.utp.ventasMVC.repository.ProductoRepository;
import com.utp.ventasMVC.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    @Autowired
    private ProductoRepository repository;
    @Override
    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    @Override
    public Page<Producto> listar(int page) {
        Pageable pageable= PageRequest.of(page,5);
        return repository.findAll(pageable);
    }

//    @Override
//    public List<Producto> listar() {
//        return repository.findAll();
//    }

    @Override
    public Producto buscar(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repository.deleteById(id);
    }
}
