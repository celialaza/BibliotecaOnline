package org.example.bibliotecaonline.exceptions;


/*
Excepción personalizada que se lanza cuando no se encuentra un item con un ID específico.
Extiende RuntimeException para permitir que sea una excepción no verificada.
 */
public class LibroNotFoundException extends RuntimeException {
    public LibroNotFoundException(String id) {
        super("No se ha encontrado el libro con ID: " + id);
    }
}