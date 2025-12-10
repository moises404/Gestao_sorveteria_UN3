package services;

import entities.EntidadeBase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Repositório em memória
public abstract class BaseCRUDService<T extends EntidadeBase> implements ICRUDService<T> {
    
    protected final Map<Integer, T> repositorio = new HashMap<>();
    protected int proximoId = 1;

    // Métodos concretos da interface ICRUDService
    @Override
    public T ler(int id) {
        return repositorio.get(id);
    }

    @Override
    public void remover(int id) {
        if (repositorio.containsKey(id)) {
            repositorio.remove(id);
            System.out.println("Registro ID " + id + " removido.");
        } else {
            System.err.println("ERRO: Registro ID " + id + " não encontrado para remoção.");
        }
    }

    @Override
    public List<T> listarTodos() {
        return new ArrayList<>(repositorio.values());
    }
    
    // Os métodos 'criar' e 'atualizar' devem ser implementados nas classes concretas
    // para garantir a validação específica de cada entidade.
}