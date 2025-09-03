package com.guilhermejt.cadastro_usuario.controller;

import com.guilhermejt.cadastro_usuario.business.UserService;
import com.guilhermejt.cadastro_usuario.infrastructure.entitys.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;


    //ResponseEntity para retornar um codigo http
    @PostMapping()
    public ResponseEntity<Void> salvarUsuario(@RequestBody User user){
        service.salvarUsuario(user);
        return ResponseEntity.ok().build();

    }

    @GetMapping
    public ResponseEntity<User> buscarUsuarioPorEmail(@RequestParam String email){

        return ResponseEntity.ok(service.buscarUsuarioPorEmail(email));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email){

        service.deletarUsuarioPorEmail(email);

        return ResponseEntity.ok().build();
    }


}
