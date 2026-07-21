package com.sistemausuarios;

import com.sistemausuarios.dao.UsuarioDAO;
import com.sistemausuarios.model.Usuario;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public static void main(String[] args) {

        usuarioDAO.criarTabela();

        System.out.println();
        System.out.println("Banco de dados iniciado com sucesso!");

        int opcao;

        do {

            mostrarMenu();

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1 -> cadastrarUsuario();

                case 2 -> listarUsuarios();

                case 3 -> buscarUsuario();

                case 4 -> atualizarUsuario();

                case 5 -> excluirUsuario();

                case 0 -> System.out.println("\nPrograma encerrado.");

                default -> System.out.println("\nOpção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }

    private static void mostrarMenu() {

        System.out.println();
        System.out.println("====================================");
        System.out.println("       SISTEMA DE USUÁRIOS");
        System.out.println("====================================");
        System.out.println("1 - Cadastrar usuário");
        System.out.println("2 - Listar usuários");
        System.out.println("3 - Buscar usuário");
        System.out.println("4 - Atualizar usuário");
        System.out.println("5 - Excluir usuário");
        System.out.println("0 - Sair");
        System.out.println("====================================");
    }

    private static void cadastrarUsuario() {

        System.out.println();
        System.out.println("===== CADASTRAR USUÁRIO =====");

        String nome = lerNome("Digite o nome: ");

        int idade = lerIdade("Digite a idade: ");

        Usuario usuario = new Usuario(nome, idade);

        boolean cadastrou = usuarioDAO.cadastrar(usuario);

        if (cadastrou) {

            System.out.println();
            System.out.println("Usuário cadastrado com sucesso!");

        } else {

            System.out.println();
            System.out.println("Não foi possível cadastrar o usuário.");
        }
    }

    private static void listarUsuarios() {

        System.out.println();
        System.out.println("===== USUÁRIOS =====");

        List<Usuario> usuarios = usuarioDAO.listar();

        if (usuarios.isEmpty()) {

            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        for (Usuario usuario : usuarios) {

            System.out.println(usuario);
        }
    }

    private static void buscarUsuario() {

        System.out.println();
        System.out.println("===== BUSCAR USUÁRIO =====");

        int id = lerInteiro("Digite o ID: ");

        Usuario usuario = usuarioDAO.buscarPorId(id);

        if (usuario == null) {

            System.out.println();
            System.out.println("Usuário não encontrado.");

            return;
        }

        System.out.println();
        System.out.println("Usuário encontrado:");
        System.out.println(usuario);
    }

    private static void atualizarUsuario() {

        System.out.println();
        System.out.println("===== ATUALIZAR USUÁRIO =====");

        int id = lerInteiro("Digite o ID do usuário: ");

        Usuario usuario = usuarioDAO.buscarPorId(id);

        if (usuario == null) {

            System.out.println();
            System.out.println("Usuário não encontrado.");

            return;
        }

        System.out.println();
        System.out.println("Usuário atual:");
        System.out.println(usuario);

        System.out.println();

        String novoNome = lerNome("Digite o novo nome: ");

        int novaIdade = lerIdade("Digite a nova idade: ");

        usuario.setNome(novoNome);
        usuario.setIdade(novaIdade);

        boolean atualizou = usuarioDAO.atualizar(usuario);

        if (atualizou) {

            System.out.println();
            System.out.println("Usuário atualizado com sucesso!");

        } else {

            System.out.println();
            System.out.println("Não foi possível atualizar.");
        }
    }

    private static void excluirUsuario() {

        System.out.println();
        System.out.println("===== EXCLUIR USUÁRIO =====");

        int id = lerInteiro("Digite o ID do usuário: ");

        Usuario usuario = usuarioDAO.buscarPorId(id);

        if (usuario == null) {

            System.out.println();
            System.out.println("Usuário não encontrado.");

            return;
        }

        System.out.println();
        System.out.println("Usuário:");
        System.out.println(usuario);

        System.out.println();

        System.out.print("Tem certeza que deseja excluir? (S/N): ");

        String resposta = scanner.nextLine();

        if (!resposta.equalsIgnoreCase("S")) {

            System.out.println("Exclusão cancelada.");

            return;
        }

        boolean excluiu = usuarioDAO.excluir(id);

        if (excluiu) {

            System.out.println();
            System.out.println("Usuário excluído com sucesso!");

        } else {

            System.out.println();
            System.out.println("Não foi possível excluir.");
        }
    }

    private static int lerInteiro(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            String entrada = scanner.nextLine();

            try {

                return Integer.parseInt(entrada);

            } catch (NumberFormatException erro) {

                System.out.println("Digite um número válido.");
            }
        }
    }

    private static String lerNome(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            String nome = scanner.nextLine().trim();

            if (!nome.isBlank()) {

                return nome;
            }

            System.out.println("O nome não pode ficar vazio.");
        }
    }

    private static int lerIdade(String mensagem) {

        while (true) {

            int idade = lerInteiro(mensagem);

            if (idade >= 0 && idade <= 130) {

                return idade;
            }

            System.out.println("Digite uma idade válida.");
        }
    }
}