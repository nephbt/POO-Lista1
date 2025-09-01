package Ex4;

import Ex1.Passageiro;
import Ex2.CentralDeInfo;
import Ex3.Persistencia;
import Ex5.Corrida;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        CentralDeInfo central = new CentralDeInfo();
        CentralDeInfo corridas = new CentralDeInfo();

        Passageiro p1 = new Passageiro("Bruno", Passageiro.Sexo.M, LocalDate.of(2004, 4, 4), "Bruno@email.com");
        Passageiro p2 = new Passageiro("Lucia", Passageiro.Sexo.F, LocalDate.of(2000, 3, 1), "Lucia@email.com");
        Passageiro p4 = new Passageiro("Junior", Passageiro.Sexo.M, LocalDate.of(2004, 10, 10), "Junior@email.com");

        central.salvarPassageiro(p1);
        central.salvarPassageiro(p2);
        central.salvarPassageiro(p4);

        Persistencia.salvarCentral(central, "central.xml");

        //************************************************************

        Corrida c1 = new Corrida("Partida", "Chegada", p1);
        Corrida c2 = new Corrida("Partida2", "Chegada3", p4);

        corridas.adicionarCorrida(c1);
        corridas.adicionarCorrida(c2);

        Persistencia.salvarCentral(corridas, "corridas.xml");

        System.out.println(corridas.recuperarCorridasDeUmPassageiro("Bruno@email.com"));
        System.out.println(corridas.recuperarCorridasDeUmPassageiro("Lucia@email.com"));
        System.out.println(corridas.getTodasAsCorridas());

    }

}
