package com.example.bibliotecaduoc.repository;

import com.example.bibliotecaduoc.model.Libro;
import org.springframework.stereotype.Repository;

import  java.util.ArrayList;
import  java.util.List;
@Repository
public class LibroRepository {

    // Arreglo que guarda todos los libros
    private List<Libro> listaLibros = new ArrayList<>();

    // metodo que retorna todos los libros
    public List<Libro> obtenerLibros(){
        return listaLibros;
    }

    // Buscar por su id
    public Libro buscarPorId(int id){
        for(Libro libro : listaLibros){
            if(libro.getId()==id){
                return libro;
            }
        }
        return null;
    }

    // Buscar libros por su isbn
    public  Libro buscarPorIsbn(String isbn){
        for(Libro libro : listaLibros){
            if(libro.getIsbn().equals(isbn)){
                return libro;
            }
        }
        return null;
    }


    //Metodo que guarda el libro en el arreglo y retorna libro
    public  Libro guardar(Libro lib){
        listaLibros.add(lib);
        return  lib;
    }

    //Metodo que actualiza el libro por el id, retorna el libro actualizado
    public  Libro actualizar(Libro lib){
        int id = 0;
        int idPosicion = 0;

    // size() --> devuelve el numero de elementos actuales almacenados en la listaLibros
        for(int i = 0; 1 < listaLibros.size(); i++){
            if(listaLibros.get(i).getId() == lib.getId()){
                id = lib.getId();
                idPosicion = i;
            }
        }
        Libro libro1 = new Libro();// objeto libro1 guarda los nuevos cambios del libro
        libro1.setId(id);
        libro1.setTitulo(lib.getTitulo());
        libro1.setAutor(lib.getAutor());
        libro1.setFechaPublicacion(lib.getFechaPublicacion());
        libro1.setEditorial(lib.getEditorial());
        libro1.setIsbn(lib.getIsbn());

        listaLibros.set(idPosicion,libro1);
        return libro1;
    }

    // Metodo para eliminar un libro ingresando su id

    public void eliminar(int id){
        //usare la alternativa 2, las otras alternativas las buscare de una mejor manera para saber como funcionan.
        int idPosicion =0;
        for(int i = 0; i <listaLibros.size(); i ++){
            if(listaLibros.get(i).getId() == id){
                idPosicion = i;
                break;
            }
        }
        if(idPosicion > 0){
            listaLibros.remove(idPosicion);
        }
    }
}
