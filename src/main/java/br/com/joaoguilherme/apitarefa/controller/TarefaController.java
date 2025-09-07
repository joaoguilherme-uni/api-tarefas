package br.com.joaoguilherme.apitarefa.controller;

import br.com.joaoguilherme.apitarefa.model.Tarefa;
import br.com.joaoguilherme.apitarefa.repository.TarefaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // Criar
    @PostMapping
    public ResponseEntity<Tarefa> criar(@RequestBody Tarefa nova) {
        Tarefa salva = repository.save(nova);
        return ResponseEntity.created(URI.create("/api/tarefas/" + salva.getId())).body(salva);
    }

    // Listar todas
    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @RequestBody Tarefa atualizada) {
        return repository.findById(id).map(t -> {
            t.setNome(atualizada.getNome());
            t.setDataEntrega(atualizada.getDataEntrega());
            t.setResponsavel(atualizada.getResponsavel());
            return ResponseEntity.ok(repository.save(t));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Remover
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
