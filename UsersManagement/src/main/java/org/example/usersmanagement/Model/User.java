package org.example.usersmanagement.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Entity
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Integer id;

    @NotEmpty(message = "enter the name please")
    @Size(min = 4 , message = "the length of name must be greater than 5")
    @Column(columnDefinition = "VARCHAR(20) NOT NULL")
    private String name ;

    @Size(min = 4 , message = "the length of username must be greater than 5")
    @Column(columnDefinition = "VARCHAR(20) NOT NULL UNIQUE" )
    private String username ;


    @NotEmpty(message = "please enter the password ")
    @Size(min = 4 , message = "the length of password must be greater than 5")
    @Column(columnDefinition = "VARCHAR(30) NOT NULL")
    private String password;


    @NotEmpty(message = "please enter your email")
    @Email
    @Column(columnDefinition = "VARCHAR(30) NOT NULL UNIQUE")
    private  String email;

    @NotEmpty(message = "please enter your role")
    @Pattern(regexp = "^user|admin$")
    @Column(columnDefinition = "VARCHAR(8) NOT NULL")
    private  String role;

    @NotNull(message = "please enter your age")
    @Positive
    @Column(columnDefinition = "INT NOT NULL")
    private  int age ;



}
