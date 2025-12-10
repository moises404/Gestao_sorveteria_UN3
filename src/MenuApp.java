

import java.util.InputMismatchException;
import java.util.Scanner;

import services.GerenciadorPreferencias;
import services.SaborService;
import entities.Sabor;
import entities.EntidadeBase;

public class MenuApp {
    private final Scanner scanner = new Scanner(System.in);
    private final SaborService saborService = new SaborService(); 
    private final GerenciadorPreferencias gerenciadorPreferencias = new GerenciadorPreferencias();

    public void iniciar() {
        gerenciadorPreferencias.carregarPreferenciasIniciais();
        System.out.println("Bem-vindo(a), " + gerenciadorPreferencias.getNomeExibicao() + "!");
        exibirMenuPrincipal();
    }
    
    private void exibirMenuPrincipal() {
        boolean sair = false;
        while (!sair) {
            System.out.println("\n===== 🍦 Gestão de Sorveteria Sorriso Feliz :D =====");
            System.out.println("Usuário: " + gerenciadorPreferencias.getNomeExibicao() + " | Tema: " + gerenciadorPreferencias.getTema());
            System.out.println("--- CRUDs de Entidades (8) ---");
            System.out.println("1. Gerenciar Sabores"); // Exemplo implementado
            System.out.println("2. Gerenciar Produtos");
            // ... outras 6 opções
            System.out.println("9. Configurar Preferências (Em Memória)");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                int opcao = scanner.nextInt();
                scanner.nextLine(); 

                switch (opcao) {
                    case 1:
                        menuCRUDSabor();
                        break;
                    // case 2: menuCRUDProduto(); // Adicionar a implementação do Produto
                    case 9:
                        configurarPreferencias();
                        break;
                    case 0:
                        sair = true;
                        System.out.println("Obrigado por usar o sistema! Encerrando. Dados da sessão PERDIDOS.");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.err.println("⚠️ Entrada inválida. Por favor, digite um número.");
                scanner.nextLine(); 
            } catch (Exception e) {
                System.err.println("🚨 Ocorreu um erro não esperado: " + e.getMessage());
            }
        }
    }
    
    // Menu CRUD específico para Sabores
    private void menuCRUDSabor() {
        boolean voltar = false;
        while (!voltar) {
            System.out.println("\n--- CRUD de SABORES ---");
            System.out.println("1. Criar"); 
            System.out.println("2. Listar Todos"); 
            System.out.println("3. Atualizar"); 
            System.out.println("4. Remover"); 
            System.out.println("0. Voltar");
            System.out.print("Opção: ");

            try {
                int opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1: // Criar
                        System.out.print("Nome do Sabor: ");
                        String nome = scanner.nextLine();
                        System.out.print("Preço Base (Ex: 5.50): ");
                        double preco = scanner.nextDouble();
                        Sabor novoSabor = new Sabor(0, nome, preco); 
                        saborService.criar(novoSabor); 
                        break;
                    case 2: // Listar
                        System.out.println("--- Lista de Sabores ---");
                        saborService.listarTodos().forEach(s -> System.out.println(s.getDadosParaExibicao()));
                        break;
                    case 3: // Atualizar
                        System.out.print("ID do Sabor para atualizar: ");
                        int idAtualizar = scanner.nextInt();
                        scanner.nextLine();
                        Sabor saborAtual = saborService.ler(idAtualizar);
                        if(saborAtual != null) {
                            System.out.print("Novo Nome (" + saborAtual.getNome() + "): ");
                            String novoNome = scanner.nextLine();
                            System.out.print("Novo Preço Base (" + saborAtual.getPrecoBase() + "): ");
                            double novoPreco = scanner.nextDouble();
                            scanner.nextLine();
                            saborAtual.setNome(novoNome);
                            saborAtual.setPrecoBase(novoPreco);
                            saborService.atualizar(saborAtual);
                        } else {
                            System.out.println("Sabor não encontrado.");
                        }
                        break;
                    case 4: // Remover
                        System.out.print("ID do Sabor para remover: ");
                        int idRemover = scanner.nextInt();
                        saborService.remover(idRemover);
                        break;
                    case 0:
                        voltar = true;
                        break;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (InputMismatchException e) {
                System.err.println("⚠️ Entrada inválida. Tente novamente com o tipo de dado correto.");
                scanner.nextLine(); 
            }
        }
    }
    
    private void configurarPreferencias() {
        String nomeAtual = gerenciadorPreferencias.getNomeExibicao();
        String temaAtual = gerenciadorPreferencias.getTema();
        
        System.out.println("\n--- Configurações de Preferências (Em Memória) ---");
        System.out.println("1. Mudar Nome de Exibição (Atual: " + nomeAtual + ")");
        System.out.println("2. Mudar Tema (Atual: " + temaAtual + ")");
        System.out.println("0. Voltar");
        System.out.print("Opção: ");
        
        try {
            int opcao = scanner.nextInt();
            scanner.nextLine();
            
            switch (opcao) {
                case 1:
                    System.out.print("Novo Nome de Exibição: ");
                    String novoNome = scanner.nextLine();
                    gerenciadorPreferencias.setNomeExibicao(novoNome);
                    break;
                case 2:
                    System.out.print("Novo Tema (claro/escuro): ");
                    String novoTema = scanner.nextLine().toLowerCase();
                    if (novoTema.equals("claro") || novoTema.equals("escuro")) {
                        gerenciadorPreferencias.setTema(novoTema);
                    } else {
                        System.out.println("Tema inválido.");
                    }
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Opção inválida.");
                    return;
            }
            System.out.println("Preferências atualizadas na sessão atual!");
        } catch (InputMismatchException e) {
             System.err.println("⚠️ Entrada inválida.");
             scanner.nextLine();
        }
    }
}