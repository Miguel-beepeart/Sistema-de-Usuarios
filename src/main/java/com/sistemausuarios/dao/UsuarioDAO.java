package com.sistemausuarios.dao;

import com.sistemausuarios.database.Conexao;
import com.sistemausuarios.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void criarTabela() {

        String sql = """
                CREATE TABLE IF NOT EXISTS usuarios (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nome TEXT NOT NULL,
                    idade INTEGER NOT NULL
                );
                """;

        try (
                Connection conexao = Conexao.conectar();
                Statement statement = conexao.createStatement()
        ) {

            statement.execute(sql);

        } catch (SQLException erro) {

            System.out.println(
                    "Erro ao criar tabela: " + erro.getMessage()
            );
        }
    }

    public boolean cadastrar(Usuario usuario) {

        String sql = """
                INSERT INTO usuarios (nome, idade)
                VALUES (?, ?);
                """;

        try (
                Connection conexao = Conexao.conectar();
                PreparedStatement comando =
                        conexao.prepareStatement(sql)
        ) {

            comando.setString(1, usuario.getNome());
            comando.setInt(2, usuario.getIdade());

            int linhas = comando.executeUpdate();

            return linhas > 0;

        } catch (SQLException erro) {

            System.out.println(
                    "Erro ao cadastrar usuário: "
                            + erro.getMessage()
            );

            return false;
        }
    }

    public List<Usuario> listar() {

        List<Usuario> usuarios = new ArrayList<>();

        String sql = """
                SELECT id, nome, idade
                FROM usuarios
                ORDER BY id;
                """;

        try (
                Connection conexao = Conexao.conectar();
                Statement statement = conexao.createStatement();
                ResultSet resultado = statement.executeQuery(sql)
        ) {

            while (resultado.next()) {

                int id = resultado.getInt("id");

                String nome =
                        resultado.getString("nome");

                int idade =
                        resultado.getInt("idade");

                Usuario usuario =
                        new Usuario(id, nome, idade);

                usuarios.add(usuario);
            }

        } catch (SQLException erro) {

            System.out.println(
                    "Erro ao listar usuários: "
                            + erro.getMessage()
            );
        }

        return usuarios;
    }

    public Usuario buscarPorId(int id) {

        String sql = """
                SELECT id, nome, idade
                FROM usuarios
                WHERE id = ?;
                """;

        try (
                Connection conexao = Conexao.conectar();
                PreparedStatement comando =
                        conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, id);

            try (
                    ResultSet resultado =
                            comando.executeQuery()
            ) {

                if (resultado.next()) {

                    return new Usuario(
                            resultado.getInt("id"),
                            resultado.getString("nome"),
                            resultado.getInt("idade")
                    );
                }
            }

        } catch (SQLException erro) {

            System.out.println(
                    "Erro ao buscar usuário: "
                            + erro.getMessage()
            );
        }

        return null;
    }

    public boolean atualizar(Usuario usuario) {

        String sql = """
                UPDATE usuarios
                SET nome = ?, idade = ?
                WHERE id = ?;
                """;

        try (
                Connection conexao = Conexao.conectar();
                PreparedStatement comando =
                        conexao.prepareStatement(sql)
        ) {

            comando.setString(
                    1,
                    usuario.getNome()
            );

            comando.setInt(
                    2,
                    usuario.getIdade()
            );

            comando.setInt(
                    3,
                    usuario.getId()
            );

            int linhas =
                    comando.executeUpdate();

            return linhas > 0;

        } catch (SQLException erro) {

            System.out.println(
                    "Erro ao atualizar usuário: "
                            + erro.getMessage()
            );

            return false;
        }
    }

    public boolean excluir(int id) {

        String sql = """
                DELETE FROM usuarios
                WHERE id = ?;
                """;

        try (
                Connection conexao = Conexao.conectar();
                PreparedStatement comando =
                        conexao.prepareStatement(sql)
        ) {

            comando.setInt(1, id);

            int linhas =
                    comando.executeUpdate();

            return linhas > 0;

        } catch (SQLException erro) {

            System.out.println(
                    "Erro ao excluir usuário: "
                            + erro.getMessage()
            );

            return false;
        }
    }
}