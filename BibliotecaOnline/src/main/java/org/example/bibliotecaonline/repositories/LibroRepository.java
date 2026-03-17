package org.example.bibliotecaonline.repositories;

import org.example.bibliotecaonline.entities.Libro;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LibroRepository extends MongoRepository<Libro, String> {}