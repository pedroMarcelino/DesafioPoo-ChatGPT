/*
Desafio: Sistema de Cadastro de Pessoas
Você vai criar um sistema simples para cadastrar diferentes tipos de pessoas.

📌 Requisitos:
Crie uma classe base chamada:
    Pessoa

Ela deve ter:
    Nome
    Idade

Crie duas classes que HERDAM de Pessoa:
👨‍🎓 Aluno
    Matrícula
    Curso

👨‍💼 Funcionario
    Salário
    Cargo

🔥 Regras do sistema:
O programa deve perguntar ao usuário:
Quantas pessoas deseja cadastrar

Para cada pessoa:
Perguntar se é:
Aluno ou Funcionário
Pedir os dados correspondentes


🎯 Objetivo principal:
Armazenar todas as pessoas em uma lista (ArrayList)
Usar polimorfismo para tratar todos como Pessoa
No final, mostrar todos os dados cadastrados


💡 Regras extras (pra subir o nível):

Se quiser deixar mais forte ainda:

⭐ Nível 2:
Crie um método exibirDados() na classe Pessoa
Sobrescreva (override) nas classes filhas

⭐⭐ Nível 3:
Para Funcionario, mostre:
Salário anual (salário * 12)

⭐⭐⭐ Nível HARD:
Permita que o usuário:
Busque uma pessoa pelo nome
Liste só alunos
Liste só funcionários


* */

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static String Scanner;

    public static void main(String[] args) {
        ArrayList<Pessoa> user = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int tipo = 0;



        System.out.println("Bem-vindo ao cadastros de usuario!");

        do{
            System.out.println("Digite se vamos cadastrar um 1-Aluno ou 2-Funcioario");
            System.out.println("Ou se deseja sair digite 3");
            tipo = sc.nextInt();
            sc.nextLine();

            if(tipo == 1){
                System.out.println("Digite o nome do Aluno : ");
                String alunoNome = sc.nextLine();
                sc.nextLine();

                System.out.println("Digite a idade do aluno : ");
                int idadeAluno = sc.nextInt();

                System.out.println("Gerando matricula!");
                int codigo = (int) (Math.random() * 900000) + 100000;
                System.out.println("Matricula gerada com suceso!");

                System.out.println("Qual curso o aluno está fazendo ? ");
                String cursoAluno = sc.nextLine();

                Aluno aluno = new Aluno(alunoNome, idadeAluno, codigo,cursoAluno);
                user.add(aluno);

            } else if (tipo ==2) {
                System.out.println("Digite o nome do funcionario : ");
                String funcionarioNome = sc.nextLine();

                System.out.println("Digite a idade do funcionario : ");
                int idadeFuncionario = sc.nextInt();

                System.out.println("Digite o salario do Funcionario : ");
                double salarioFuncionario = sc.nextDouble();

                System.out.println("Qual o cargo do funciorio ? ");
                String cargoFuncionario = sc.nextLine();

                Funcionario funcionario = new Funcionario(funcionarioNome, idadeFuncionario,
                        salarioFuncionario, cargoFuncionario);

                user.add(funcionario);
            }

        }while (tipo != 3);

        System.out.println(user);
    }
}