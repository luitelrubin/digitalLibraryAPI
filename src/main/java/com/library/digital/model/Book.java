package com.library.digital.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name="book")
@NoArgsConstructor
public class Book {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;

        @NotNull(message = "Book title cannot be left blank")
        @Size(min = 3, message = "Book title must be at least 3 characters long.")
        private String title;

        @NotNull(message = "Book author cannot be left blank")
        private String author;

        @NotNull(message = "Publication date cannot be left blank")
        @PastOrPresent(message = "Publication date must be in the past or present")
        @Column(name="publication_date")
        private Date publicationDate;

        @NotNull(message = "Availability must be specified cannot be left blank")
        @Column(name="is_available")
        private boolean isAvailable=true;

        public Book(String title, String author, Date publicationDate) {
                this.title = title;
                this.author = author;
                this.publicationDate = publicationDate;
        }
}
