package com.guilhermejt.cadastro_usuario.infrastructure.entitys;


import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor // cria um construtor com todos os campos
@NoArgsConstructor  // cria um construtor vazio
@Builder
@Entity
@Table(name = "tab_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) //gera automaticamente o id
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "email", unique = true)
    private String email;

    @Column(nullable = false)
    private String password;


}
