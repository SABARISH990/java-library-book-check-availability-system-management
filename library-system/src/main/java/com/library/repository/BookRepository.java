package com.library.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.library.model.Book;

public interface BookRepository extends MongoRepository<Book, String> {}