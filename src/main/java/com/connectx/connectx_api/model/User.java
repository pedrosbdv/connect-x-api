package com.connectx.connectx_api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Email é obrigatorio")
    @Email(message = "Email inválido")
    @Size(max = 70, message = "Email deve ter no maximo 70 caracteres")
    @Column(nullable = false, length = 70, unique = true)
    private String email;

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 45, message = "Nome deve ter no máximo 45 caracteres")
    @Column(nullable = false, length = 45)
    private String name;

    @NotBlank(message = "Telefone é obrigatório")
    @Size(max = 20, message = "Telefone deve ter no máximo 20 caracteres")
    @Column(nullable = false, length = 20, unique = true)
    private String telephone;

    @NotBlank(message = "Senha é obrigatoria")
    @Size(max = 20, message = "Senha dever ter no máximo 20 caracteres")
    @Column(nullable = false, length = 20)
    private String password;

    //Quem eu adicionei
    @OneToMany(mappedBy = "owner")
    private List<Contact> contacts = new ArrayList<>();

}
