package com.exemplo.automotivo.controller;

import com.exemplo.automotivo.model.StatusVeiculo;
import com.exemplo.automotivo.model.Veiculo;
import com.exemplo.automotivo.repository.VeiculoRepository;
import com.exemplo.automotivo.service.VeiculoService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/veiculos")
@CrossOrigin("*")
public class VeiculoController {

    private final VeiculoService veiculoService;
    private final VeiculoRepository veiculoRepository;

    public VeiculoController(VeiculoService veiculoService, VeiculoRepository veiculoRepository) {
        this.veiculoService = veiculoService;
        this.veiculoRepository = veiculoRepository;
    }

    @GetMapping
    public List<Veiculo> listarTodos() {
        return veiculoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Veiculo buscarPorId(@PathVariable Long id) {
        return veiculoService.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));
    }

    @PostMapping
    public Veiculo salvar(@RequestBody Veiculo veiculo) {
        return veiculoService.salvar(veiculo);
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo veiculo) {
        return veiculoService.atualizar(id, veiculo);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        veiculoService.deletar(id);
    }

    @GetMapping("/filtro/marca")
    public List<Veiculo> filtrarPorMarca(@RequestParam String nome) {
        return veiculoRepository.findByMarcaNomeContainingIgnoreCase(nome);
    }

    @GetMapping("/filtro/modelo")
    public List<Veiculo> filtrarPorModelo(@RequestParam String nome) {
        return veiculoRepository.findByModeloNomeContainingIgnoreCase(nome);
    }

    @GetMapping("/filtro/ano")
    public List<Veiculo> filtrarPorAno(@RequestParam Integer ano) {
        return veiculoRepository.findByAnoFabricacao(ano);
    }

    @GetMapping("/filtro/status")
    public List<Veiculo> filtrarPorStatus(@RequestParam StatusVeiculo status) {
        return veiculoRepository.findByStatus(status);
    }

    @GetMapping("/filtro/preco")
    public List<Veiculo> filtrarPorPreco(@RequestParam BigDecimal maximo) {
        return veiculoRepository.findByPrecoLessThanEqual(maximo);
    }
}
