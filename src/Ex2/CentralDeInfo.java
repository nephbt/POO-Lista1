package Ex2;

import Ex1.Passageiro;
import Ex5.Corrida;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class CentralDeInfo {
    private List<Passageiro> passageiros = new ArrayList<>();
    private List<Corrida> todasAsCorridas = new ArrayList<>();


    // **** PASSAGEIRO ****
    public boolean salvarPassageiro(Passageiro passageiro){
        for (Passageiro p : passageiros){
            if (p.getEmail().equalsIgnoreCase(passageiro.getEmail())){
                System.out.println("Já existe alguém com esse email: "+ p.getEmail());
                return false;
            }
        }

        if (calcularIdade(passageiro) < 18) {
            System.out.println("Passageiro deve possuir mais de 18 anos.");
            return false;
        }
        passageiros.add(passageiro);
        System.out.println("Passageiro salvo com sucesso!");
        return true;
    }

    public String recuperarPorEmail(String email){
        for (Passageiro p : passageiros){
            if (p.getEmail().equalsIgnoreCase(email)){
                return p.toString();
            } else {
                System.out.println("Passageiro não registrado no sistema");
            }
        }

        return email;
    }

    public int calcularIdade(Passageiro passageiro) {
        return Period.between(passageiro.getDataNasc(), LocalDate.now()).getYears();
    }

    public List<Passageiro> getTodosPassageiros(){
        return passageiros;
    }


    // **** CORRIDA ****
    public boolean adicionarCorrida(Corrida corrida) {
        for (Corrida c : todasAsCorridas) {
            if (c.getId() == corrida.getId()) {
                System.out.println("Já existe uma corrida com este ID: " + c.getId());
                return false;
            }
        }
        todasAsCorridas.add(corrida);
        System.out.println("Corrida adicionada com sucesso!");
        return true;
    }

    public Corrida recuperarCorridaPeloId(long id) {
        for (Corrida c : todasAsCorridas) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public List<Corrida> recuperarCorridasDeUmPassageiro(String emailPassageiro) {
        // Primeiro, verifica se o passageiro existe
        Passageiro passageiro = null;
        for (Passageiro p : passageiros) {
            if (p.getEmail().equalsIgnoreCase(emailPassageiro)) {
                passageiro = p;
                break;
            }
        }
        if (passageiro == null) {
            return null; // passageiro não existe
        }

        // Recupera todas as corridas desse passageiro
        List<Corrida> corridasDoPassageiro = new ArrayList<>();
        for (Corrida c : todasAsCorridas) {
            if (c.getPassageiro().getEmail().equalsIgnoreCase(emailPassageiro)) {
                corridasDoPassageiro.add(c);
            }
        }
        return corridasDoPassageiro;
    }

    public List<Corrida> getTodasAsCorridas() {
        return todasAsCorridas;
    }
}
