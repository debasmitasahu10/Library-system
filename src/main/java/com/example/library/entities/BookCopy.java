package com.example.library.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "book_copy")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookCopy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private boolean isAvailable;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Books book;
}