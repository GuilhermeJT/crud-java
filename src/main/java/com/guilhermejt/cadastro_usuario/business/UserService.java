package com.guilhermejt.cadastro_usuario.business;


import com.guilhermejt.cadastro_usuario.infrastructure.entitys.User;
import com.guilhermejt.cadastro_usuario.infrastructure.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(); //pra consegui criptografar a senha


    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void salvarUsuario (User user){
        String senhaCriptograda = passwordEncoder.encode(user.getPassword());
        user.setPassword(senhaCriptograda);
        repository.save(user);
    }

    public User buscarUsuarioPorEmail(String email){
        return repository.findByEmail(email).orElseThrow(
                () -> new RuntimeException("Email não encontrado")
        );

    }

    public User buscarUsuarioPorId(Integer id){
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuário não encontrado")
        );
    }

    public void deletarUsuarioPorEmail (String email){
        repository.deleteByEmail(email);
    }

    public User atualizarUsuario(Integer id, User novosDados) {
        User existente = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        // Atualiza só os campos desejados
        existente.setName(novosDados.getName());
        existente.setEmail(novosDados.getEmail());

        return repository.save(existente);
    }

}
