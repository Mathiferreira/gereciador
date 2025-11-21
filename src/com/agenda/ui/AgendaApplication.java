package com.agenda.ui;

import com.agenda.exception.ContatoExistenteException;
import com.agenda.exception.ContatoNaoEncontradoException;
import com.agenda.model.Contato;
import com.agenda.service.AgendaManager;
import com.agenda.service.GerenciadorContatos;
import java.util.List;
import java.util.Scanner;

public class AgendaApplication {

    private static final GerenciadorContatos agenda = new AgendaManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();
            processarOpcao(opcao);
        } while (opcao != 9); 
    }

    private static void exibirMenu() {
        System.out.println("\n--- Agenda Eletrônica ---");
        System.out.println("1. Adicionar Contato");
        System.out.println("2. Buscar Contato");
        System.out.println("3. Remover Contato");
        System.out.println("4. Listar Todos os Contatos");
        System.out.println("5. Listar Contatos Ordenados por Nome");
        System.out.println("6. Buscar por Domínio de E-mail");
        System.out.println("7. Salvar em CSV");
        System.out.println("8. Carregar de CSV");
        System.out.println("9. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        while (!scanner.hasNextInt()) {
            System.out.println("Opção inválida. Por favor, insira um número.");
            scanner.next(); 
            System.out.print("Escolha uma opção: ");
        }
        int opcao = scanner.nextInt();
        scanner.nextLine(); 
        return opcao;
    }

    private static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                adicionarContato();
                break;
            case 2:
                buscarContato();
                break;
            case 3:
                removerContato();
                break;
            case 4:
                listarTodosContatos();
                break;
            case 5:
                listarContatosOrdenados();
                break;
            case 6:
                buscarPorDominioEmail();
                break;
            case 7:
                salvarContatos();
                break;
            case 8:
                carregarContatos();
                break;
            case 9:
                System.out.println("Saindo da aplicação.");
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }
    }

    private static void adicionarContato() {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        try {
            agenda.adicionarContato(new Contato(nome, telefone, email));
            System.out.println("Contato adicionado com sucesso!");
        } catch (ContatoExistenteException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    private static void buscarContato() {
        System.out.print("Digite o nome do contato para buscar: ");
        String nome = scanner.nextLine();
        try {
            Contato contato = agenda.buscarContato(nome);
            System.out.println("Contato encontrado: " + contato);
        } catch (ContatoNaoEncontradoException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    private static void removerContato() {
        System.out.print("Digite o nome do contato para remover: ");
        String nome = scanner.nextLine();
        try {
            agenda.removerContato(nome);
            System.out.println("Contato removido com sucesso!");
        } catch (ContatoNaoEncontradoException e) {
            System.err.println("Erro: " + e.getMessage());
        }
    }

    private static void listarTodosContatos() {
        List<Contato> contatos = agenda.listarTodosContatos();
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato na agenda.");
        } else {
            System.out.println("\n--- Lista de Contatos ---");
            contatos.forEach(System.out::println);
        }
    }

    private static void listarContatosOrdenados() {
        List<Contato> contatos = agenda.listarContatosOrdenados();
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato na agenda.");
        } else {
            System.out.println("\n--- Lista de Contatos (Ordenada por Nome) ---");
            contatos.forEach(System.out::println);
        }
    }

    private static void buscarPorDominioEmail() {
        System.out.print("Digite o domínio do e-mail (ex: gmail.com): ");
        String dominio = scanner.nextLine();
        List<Contato> contatos = agenda.buscarPorDominioEmail(dominio);
        if (contatos.isEmpty()) {
            System.out.println("Nenhum contato encontrado com o domínio @" + dominio);
        } else {
            System.out.println("\n--- Contatos com domínio @" + dominio + " ---");
            contatos.forEach(System.out::println);
        }
    }

    private static void salvarContatos() {
        System.out.print("Digite o nome do arquivo para salvar (ex: contatos.csv): ");
        String nomeArquivo = scanner.nextLine();
        agenda.salvarContatosCSV(nomeArquivo);
        System.out.println("Contatos salvos com sucesso em '" + nomeArquivo + "'.");
    }

    private static void carregarContatos() {
        System.out.print("Digite o nome do arquivo para carregar (ex: contatos.csv): ");
        String nomeArquivo = scanner.nextLine();
        agenda.carregarContatosCSV(nomeArquivo);
        System.out.println("Contatos carregados com sucesso de '" + nomeArquivo + "'.");
    }
}
