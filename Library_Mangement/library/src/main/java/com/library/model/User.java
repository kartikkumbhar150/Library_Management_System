package com.library.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @Column(name = "roll_no")
    private int rollNo;
    @Column(name = "name")
    private String name;
    private Integer phoneNo;
    private String clas;


    @OneToMany(mappedBy = "user")
    private List<Book> books;
    
}
