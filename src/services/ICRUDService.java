package services;

import java.util.List;

public interface ICRUDService<T> {
    void criar(T entidade);          
    T ler(int id);                  
    void atualizar(T entidade);      
    void remover(int id);            
    List<T> listarTodos();
}