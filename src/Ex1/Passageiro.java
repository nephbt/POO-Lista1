package Ex1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Passageiro {
    public enum Sexo {
        M, F
    }

    private String nome;
    private Sexo sexo;
    private LocalDate dataNasc;
    private String email;


    public Passageiro(String nome, Sexo sexo, LocalDate dataNasc, String email) {
        this.nome = nome;
        this.sexo = sexo;
        this.dataNasc = dataNasc;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public LocalDate getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(LocalDate dataNasc) {
        this.dataNasc = dataNasc;
    }

    public String getEmail() {
        return email;
    }

    public String toString() {
        return "Nome: " + getNome() + "\n" +
                "Sexo: " + getSexo() + "\n" +
                "Data de nascimento: " + getDataNasc() + "\n" +
                "Email: " + getEmail() + "\n";
    }
}
