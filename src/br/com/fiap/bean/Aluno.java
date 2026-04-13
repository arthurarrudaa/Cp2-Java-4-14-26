package br.com.fiap.bean;

import java.time.LocalDate;
import java.time.Period;

public class Aluno {
    private int registroMatricula;
    private String nomeCompleto;
    private LocalDate dataDeNascimento;

    public Aluno() {
    }
    public Aluno(int registroMatricula, String nomeCompleto, LocalDate dataDeNascimento) {
        this.registroMatricula = registroMatricula;
        this.nomeCompleto = nomeCompleto;
        this.dataDeNascimento = dataDeNascimento;
    }
    public int getRegistroMatricula() {
        return registroMatricula;
    }
    public void setRegistroMatricula(int registroMatricula) {
        try {
            if (registroMatricula >= 80000 && registroMatricula <= 599999) {
                this.registroMatricula = registroMatricula;
            } else {
                throw new Exception("Matricula inválida!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) {
        this.nomeCompleto = nomeCompleto;
    }
    public LocalDate getDataDeNascimento() {
        return dataDeNascimento;
    }
    public void setDataDeNascimento(LocalDate dataDeNascimento) {
        LocalDate hoje = LocalDate.now();
        LocalDate dataMinima = LocalDate.parse("1960-01-01");
        try {
            if ((dataDeNascimento.isEqual(dataMinima) || dataDeNascimento.isAfter(dataMinima)) && (dataDeNascimento.isEqual(hoje) || dataDeNascimento.isBefore(hoje))) {
                this.dataDeNascimento = dataDeNascimento;
            } else {
                throw new Exception("Data de nascimento inválida!");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public String calcularIdadeCompleta(LocalDate dataAtual) {
        Period tempo = Period.between(dataDeNascimento, dataAtual);
        return String.format("Quantidade de anos: %d\nQuantidade de meses: %d\nQuantidade de dias: %d\n", tempo.getYears(), tempo.getMonths(), tempo.getDays());
    }
}
