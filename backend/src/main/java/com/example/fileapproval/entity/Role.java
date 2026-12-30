package com.example.fileapproval.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class Role {


@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

 @Column(name = "name", nullable = false, unique = true)
    private String name;
                @Column(name = "description")
private String description;


public Role() {
}
public Role(String name, String description) {
    this.name = name;
    this.description = description;
}

}