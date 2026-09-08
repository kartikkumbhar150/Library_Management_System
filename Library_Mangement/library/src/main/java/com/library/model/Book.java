package com.library.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Book {

    @Id
    private int book_id;
    private String name;
    private Integer totalCopies;
    private Integer availableCopies;


    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;
    
}
