package br.senai.sp.jandira.jokenpo;

import br.senai.sp.jandira.jokenpo.model.GameStatus;

public class JokenpoApp {
    public static void main(String[] args) {
        System.out.println("Iniciando a Aplicação...");

        System.out.println("-------------------------");
        System.out.println("** VAMOS JOGAR JOKENPO **");
        System.out.println("-------------------------");

        GameStatus jokenpo = new GameStatus();
        jokenpo.obterDados();
        jokenpo.reiniciar();
        jokenpo.escolherPelaMaquina();
        jokenpo.comparacao();
        jokenpo.tentarOutra();

    }
}
