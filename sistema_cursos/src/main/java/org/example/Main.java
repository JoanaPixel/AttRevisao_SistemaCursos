package org.example;

import org.example.dao.AlunoDAO;
import org.example.dao.CursoDAO;
import org.example.dao.MatriculaDAO;
import org.example.model.Aluno;
import org.example.model.Curso;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        boolean sair = false;

        System.out.println("=== ✨ Sistema de Cursos e Matrículas ✨ ===");
        System.out.println("1 - Listar todos os alunos");
        System.out.println("2 - Cadastrar novo aluno");
        System.out.println("3 - Cadastrar novo curso");
        System.out.println("4 - Matricular aluno em curso");
        System.out.println("5 - Listar todos os cursos com seus alunos");
        System.out.println("6 - Listar alunos não matriculados em nenhum curso");
        System.out.println("7 - Excluir aluno");
        System.out.println("8 - Excluir curso");
        System.out.println("0 - Sair");
        System.out.println("\n");

        int opcao = SC.nextInt();
        SC.nextLine();

        switch (opcao) {
            case 1:
                listarTodosAlunos();
                break;
            case 2:
                cadastrarAluno();
                break;
            case 3:
                cadastrarCurso();
                break;
            case 4:
                matricularAlunoCurso();
                break;
            case 5:
                listarCursosComAlunos();
                break;
            case 6:
                listarAlunosSemCurso();
                break;
            case 7:
                excluirAluno();
                break;
            case 8:
                excluirCurso();
                break;
            default:
                System.out.println("Opção inválida. Tente novamente!");
        } if (!sair) {
            inicio();
        }
    }

    private static void excluirCurso() {
    }

    private static void excluirAluno() {
    }

    private static void listarAlunosSemCurso() {
    }

    private static void listarCursosComAlunos() {
    }

    private static void matricularAlunoCurso() {
        System.out.println("\n");
        System.out.println("=== Matriculando aluno em um curso ===");
        System.out.println("\n");

        System.out.print("Insira o ID do aluno: ");
        int aluno_id = SC.nextInt();

        System.out.print("Insira o ID do curso: ");
        int idCurso = SC.nextInt();

        MatriculaDAO dao = new MatriculaDAO();
        dao.matricularAlunoEmCurso(aluno_id, curso_id);

    }

    private static void cadastrarCurso() {
        System.out.println("\n");
        System.out.println("=== Cadastrando novo curso ===");
        System.out.println("\n");

        System.out.println("Insira o nome do curso: ");
        String nome = SC.nextLine();

        System.out.println("Insira a descrição do curso: ");
        String descricao = SC.nextLine();

        Curso curso = new Curso(nome, descricao);
        CursoDAO dao = new CursoDAO();
        dao.cadastrarCurso(curso);

        System.out.println("Aluno cadastrado com sucesso!");
    }

    private static void cadastrarAluno() {
        System.out.println("\n");
        System.out.println("=== Cadastrando novo aluno ===");
        System.out.println("\n");

        System.out.println("Insira o nome do aluno: ");
        String nome = SC.nextLine();

        System.out.println("Insira o email do aluno: ");
        String email = SC.nextLine();

        Aluno aluno = new Aluno(nome, email);
        AlunoDAO dao = new AlunoDAO();
        dao.cadastrarAluno(aluno);

        System.out.println("Curso cadastrado com sucesso!");
    }

    private static void listarTodosAlunos() {
        AlunoDAO alunoDAO = new AlunoDAO();
        List<Aluno> alunos = alunoDAO.listarTodosAlunos();

        System.out.println("\n");
        System.out.println("=== Listando todos os alunos ===");
        System.out.println("\n");

        for (Aluno aluno : alunos) {
            System.out.println("Id: " + aluno.getId() + "\nNome: " + aluno.getNome() + "\nEmail: " + aluno.getEmail());
            System.out.println("\n");
        }
    }
}