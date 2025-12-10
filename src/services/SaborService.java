package services;

import entities.Sabor;
import exeptions.ValidacaoException;

public class SaborService extends BaseCRUDService<Sabor> {
    
    private void validarSabor(Sabor sabor) throws ValidacaoException {
        if (sabor.getNome() == null || sabor.getNome().trim().isEmpty()) {
            throw new ValidacaoException("O nome do sabor não pode ser vazio.");
        }
        if (sabor.getPrecoBase() <= 0) {
            throw new ValidacaoException("O preço base deve ser positivo.");
        }
    }

    @Override
    public void criar(Sabor sabor) {
        try {
            validarSabor(sabor); 
            sabor.setId(proximoId++);
            repositorio.put(sabor.getId(), sabor);
            System.out.println("✅ Sabor " + sabor.getNome() + " criado com sucesso!");
        } catch (ValidacaoException e) {
            System.err.println("❌ ERRO ao criar sabor: " + e.getMessage());
        }
    }

    @Override
    public void atualizar(Sabor sabor) {
        if (repositorio.containsKey(sabor.getId())) {
            try {
                validarSabor(sabor); 
                repositorio.put(sabor.getId(), sabor);
                System.out.println("✅ Sabor ID " + sabor.getId() + " atualizado.");
            } catch (ValidacaoException e) {
                System.err.println("❌ ERRO ao atualizar sabor: " + e.getMessage());
            }
        } else {
            System.err.println("❌ ERRO: Sabor com ID " + sabor.getId() + " não encontrado.");
        }
    }
}