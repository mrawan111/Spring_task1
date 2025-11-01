package com.example.library.system.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@Getter
@Setter
@Entity
public class books {
    @Id
private Long id;
    private String title;
    private String author;
    private String isbn;
}
