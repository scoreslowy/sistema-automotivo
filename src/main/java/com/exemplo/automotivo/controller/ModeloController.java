package com.exemplo.automotivo.controller;

import com.exemplo.automotivo.model.Modelo;
import com.exemplo.automotivo.repository.ModeloRepository;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/modelos")
@CrossOrigin("*")
public class ModeloController {

    private final ModeloRepository modeloRepository;

    public ModeloController(ModeloRepository modeloRepository) {
        this.modeloRepository = modeloRepository;
    }

    @GetMapping
    public List<Modelo> listar() {
        return modeloRepository.findAll();
    }

    @PostMapping
    public Modelo salvar(@RequestBody Modelo modelo) {
        return modeloRepository.save(modelo);
    }
}
