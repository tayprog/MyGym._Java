package com.mygym.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mygym.demo.models.ContatoForm;
import com.mygym.demo.models.Plano;
import com.mygym.demo.models.Servico;
import com.mygym.demo.services.MyGymService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class GymController {

    @Autowired
    private MyGymService gymService; // CORRIGIDO: Nome alterado para bater com o resto do código abaixo

    @GetMapping("/servicos")
    public List<Servico> getServicos() {
        return gymService.listarServicos(); // Agora o Java encontra a variável!
    }

    @GetMapping("/planos")
    public List<Plano> getPlanos() {
        return gymService.listarPlanos(); // Agora o Java encontra a variável!
    }

    @PostMapping("/contato")
    public ResponseEntity<Object> receberContato(@RequestBody ContatoForm form) {
        if (form.getNome() == null || form.getEmail() == null || form.getMensagem() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("erro", "Todos os campos são obrigatórios."));
        }

        gymService.processarContato(form); // Agora o Java encontra a variável!

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("mensagem", "Mensagem recebida com sucesso!"));
    }
}