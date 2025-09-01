package Ex5;

import Ex1.Passageiro;

public class Corrida {
    private Long id;
    private String partida;
    private String destino;
    private Passageiro passageiro;

    public Corrida() {
        this.id = System.currentTimeMillis();
    }

    public Corrida(String partida, String destino, Passageiro passageiro) {
        this.id = System.currentTimeMillis();
        this.partida = partida;
        this.destino = destino;
        this.passageiro = passageiro;
    }

    public Long getId() {
        return id;
    }

    public Passageiro getPassageiro() {
        return passageiro;
    }

    public String getPartida() {
        return partida;
    }

    public void setPartida(String partida) {
        this.partida = partida;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    @Override
    public String toString() {
        String primeiroNome = passageiro.getNome().split(" ")[0];
        String verbo = passageiro.getSexo() == Passageiro.Sexo.F ? "pede para pegá-la em" : "pede para pegá-lo em";
        return primeiroNome + " " + verbo + " " + partida;
    }
}
