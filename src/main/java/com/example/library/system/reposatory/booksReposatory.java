package com.example.library.system.reposatory;

import com.example.library.system.model.books;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.JpaBaseConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;

public interface booksReposatory extends JpaRepository<books, Long> {
}
