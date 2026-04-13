package br.com.fiap.main;

import br.com.fiap.bean.Aluno;
import javax.swing.JOptionPane;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MainAluno {
    public static void main(String[] args) {

        LocalDate dataAtual = LocalDate.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        Aluno aln1 = new Aluno();
        aln1.setRegistroMatricula(569574);
        aln1.setNomeCompleto("Carlos Eduardo Tsucamoto Chiarelli");
        aln1.setDataDeNascimento(LocalDate.parse("30/05/2000", dtf));

        Aluno aln2 = new Aluno();
        aln2.setRegistroMatricula(572942);
        aln2.setNomeCompleto("Thiago Vendrami Luca");
        aln2.setDataDeNascimento(LocalDate.parse("17/03/2006", dtf));

        int rm3 = Integer.parseInt(JOptionPane.showInputDialog("Digite o RM do Aluno 3:"));
        String nome3 = JOptionPane.showInputDialog("Digite o nome completo do Aluno 3:");
        LocalDate dataNasc3 = LocalDate.parse(JOptionPane.showInputDialog("Data de nascimento do Aluno 3 (dd/MM/yyyy):"), dtf);
        Aluno aln3 = new Aluno(rm3, nome3, dataNasc3);

        int rm4 = Integer.parseInt(JOptionPane.showInputDialog("Digite o RM do Aluno 4:"));
        String nome4 = JOptionPane.showInputDialog("Digite o nome completo do Aluno 4:");
        LocalDate dataNasc4 = LocalDate.parse(JOptionPane.showInputDialog("Data de nascimento do Aluno 4 (dd/MM/yyyy):"), dtf);
        Aluno aln4 = new Aluno(rm4, nome4, dataNasc4);

        String mensagem = String.format(
                "--- DADOS DOS ALUNOS ---\n" +
                        "Aluno 1: \nRM %d - %s\nIdade: %s\n\n" +
                        "Aluno 2: \nRM %d - %s\nIdade: %s\n\n" +
                        "Aluno 3: \nRM %d - %s\nIdade: %s\n\n" +
                        "Aluno 4: \nRM %d - %s\nIdade: %s",
                aln1.getRegistroMatricula(), aln1.getNomeCompleto(), aln1.calcularIdadeCompleta(dataAtual),
                aln2.getRegistroMatricula(), aln2.getNomeCompleto(), aln2.calcularIdadeCompleta(dataAtual),
                aln3.getRegistroMatricula(), aln3.getNomeCompleto(), aln3.calcularIdadeCompleta(dataAtual),
                aln4.getRegistroMatricula(), aln4.getNomeCompleto(), aln4.calcularIdadeCompleta(dataAtual)
        );
        JOptionPane.showMessageDialog(null, mensagem);
    }
}