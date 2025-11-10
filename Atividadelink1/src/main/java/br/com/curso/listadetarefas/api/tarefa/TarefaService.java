package br.com.curso.listadetarefas.api.tarefa;

import org.springframework.stereotype.Service;
import org.springframework.lang.NonNull;

import java.util.List;
import java.util.Optional;
import java.util.Objects;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    public Tarefa criarTarefa(@NonNull Tarefa tarefa) {
        Objects.requireNonNull(tarefa, "Tarefa não pode ser nula");
        return tarefaRepository.save(tarefa);
    }

    public Optional<Tarefa> atualizarTarefa(@NonNull Long id, @NonNull Tarefa tarefaAtualizada) {
        Objects.requireNonNull(id, "ID não pode ser nulo");
        Objects.requireNonNull(tarefaAtualizada, "Tarefa atualizada não pode ser nula");

        return tarefaRepository.findById(id)
                .map(tarefaExistente -> {
                    tarefaExistente.setTitulo(tarefaAtualizada.getTitulo());
                    tarefaExistente.setDescricao(tarefaAtualizada.getDescricao());
                    tarefaExistente.setConcluida(tarefaAtualizada.isConcluida());
                    return tarefaRepository.save(tarefaExistente);
                });
    }

    public boolean deletarTarefa(@NonNull Long id) {
        Objects.requireNonNull(id, "ID não pode ser nulo");

        if (tarefaRepository.existsById(id)) {
            tarefaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
