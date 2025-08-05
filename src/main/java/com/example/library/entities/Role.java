package com.example.library.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "role")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {
    @Id
    private long id;

    private String name;
    private String permission;

    @OneToMany(mappedBy = "role")
    private List<User> users;
}