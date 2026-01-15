package com.library.digital.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Date;

@Entity @Table(name="user")
@Getter @Setter
@EqualsAndHashCode @ToString
@AllArgsConstructor
@NoArgsConstructor
public class User{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message="username cannot be left null")
    private String username;

    @NotNull(message="password cannot be left null")
    private String password;

    @NotNull(message="role cannot be left null")
    private String role;
}
