package org.example.dao;

import org.example.model.Aluno;
import org.example.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    public List<Aluno> listarTodosAlunos() {
        String sql = "SELECT id, nome, email FROM aluno";
        List<Aluno> alunos = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while(rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                Aluno aluno = new Aluno(id, nome, email);
                alunos.add(aluno);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return alunos;
    }

    public void cadastrarAluno(Aluno aluno) {
        String sql = "INSERT INTO aluno (nome, email) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
            PreparedStatement stmt =  conn.prepareStatement(sql)) {

            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
