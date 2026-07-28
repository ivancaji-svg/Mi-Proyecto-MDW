package com.utp.ventasMVC.service;

import com.utp.ventasMVC.model.Categoria;

import java.util.List;

public interface CategoriaService {
    Categoria guardar(Categoria categoria);
    List<Categoria> listar();
    Categoria buscar(Integer id);
    void eliminar(Integer id);
}
