package br.senai.sp.jandira.jokenpo.model;
import java.util.Scanner;
import java.util.Random;

public class GameStatus {
    int machinePick;
    String machineShowPick;
    int playerPick;
    String playerShowPick;
    String reinicio;


    public void obterDados(){
        Scanner leitorRPS = new Scanner(System.in);

        System.out.println("Escolha uma opção:");

        System.out.println("(1)Papel");
        System.out.println("(2)Tesoura");
        System.out.println("(3)Pedra");

        System.out.print("Digite sua escolha:");
        playerPick = leitorRPS.nextInt();
        if (playerPick == 1)
            playerShowPick = "papel";
        else if (playerPick == 2)
        {
            playerShowPick = "tesoura";
        }
        else playerShowPick = "pedra";

    }
    public void reiniciar(){
        if (playerPick < 1 | playerPick > 3){
            System.out.println("escolha uma opção válida!");
            System.out.println("Reiniciando...");
            System.out.println("-------------------------");
            obterDados();
            reiniciar();
        }
    }
    public void escolherPelaMaquina(){
        Random maquinaRPS = new Random();
        int escolhaPC = maquinaRPS.nextInt(3)+1;
        if (escolhaPC == 1)
            machineShowPick = "papel";
        else if (escolhaPC == 2)
            machineShowPick = "tesoura";
        else if (escolhaPC == 3)
            machineShowPick = "pedra";
        else
            System.out.println("erro da máquina, reinicie a aplicação!");

        machinePick = escolhaPC;
        System.out.println("A máquina escolheu: "+machineShowPick);
    }

    public void comparacao() {
        System.out.println("Você escolheu: " + playerShowPick);

        if (machinePick == playerPick)
            System.out.println("* * * EMPATOU! * * *");

        else if (machinePick == 3 && playerPick == 2) {
            System.out.println("* * * VOCÊ PERDEU! * * *");
        }
        else if (machinePick == 2 && playerPick == 1) {
            System.out.println("* * * VOCÊ PERDEU! * * *");
        }
        else if (machinePick == 1 && playerPick == 3) {
            System.out.println("* * * VOCÊ PERDEU! * * *");
        }
        else
            System.out.println("* * * VOCÊ GANHOU! * * *");
    }
    public void tentarOutra(){
        Scanner leitorReinicio = new Scanner(System.in);

        System.out.println("_______________________");
        System.out.println("Jogar novamente (S/N)? ");
        reinicio = leitorReinicio.nextLine();

        if (reinicio.equalsIgnoreCase("S")||reinicio.equalsIgnoreCase("s")){
            obterDados();
            reiniciar();
            escolherPelaMaquina();
            comparacao();
            tentarOutra();

        }
        else
            System.out.println("...............................");
            System.out.println("FINALIZANDO JOKENPO");
            System.out.println(".................................");
    }
}
