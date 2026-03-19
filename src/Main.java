//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

       arqueiro jorge = new arqueiro(  100, 20*3,40, "jorge ");

       guerreiro rambo = new guerreiro( 100,50,80, "rambo" );

       mago juvenal = new mago(100,80,50,"juvenal");

       System.out.println("--- STATUS INICIAL ---");
       System.out.println(jorge.getNome() + " HP: " + jorge.getVida());
       System.out.println(rambo.getNome() + " HP: " + rambo.getVida());
       System.out.println(juvenal.getNome() + " HP: " + juvenal.getVida());
       System.out.println("----------------------\n");

        System.out.println(juvenal.getNome() + " lança uma bola de fogo em " + rambo.getNome() + "!");
                int danoDoMago = juvenal.atacar(rambo.getDefesa());

         int danoRecebido = danoDoMago - rambo.getDefesa();

        if (danoRecebido > 0) {
            int vidaAtual = rambo.getVida();
            rambo.setVida(vidaAtual - danoRecebido);
        } else {
            System.out.println("Rambo bloqueou o ataque!");
        }
                System.out.println("Status do " + rambo.getNome() + " após o ataque: " + rambo.getVida());

                System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
                int danoDoArqueiro = jorge.atacar();

                int danoReal = danoDoArqueiro - juvenal.getDefesa();
                juvenal.setVida(juvenal.getVida() - danoReal);

                System.out.println("Status do " + juvenal.getNome() + " após o ataque: " + juvenal.getVida());

                System.out.println("\n--- FIM DO TURNO ---");
                if (rambo.getVida() > 0) {
                    System.out.println(rambo.getNome() + " ainda está na luta!");
                } else {
                    System.out.println(rambo.getNome() + " foi derrotado...");
                }

        System.out.println(juvenal.getNome() + " lança uma bola de fogo em " + rambo.getNome() + "!");
         danoDoMago = juvenal.atacar(rambo.getDefesa());

        danoRecebido = danoDoMago - rambo.getDefesa();

        if (danoRecebido > 0) {
            int vidaAtual = rambo.getVida();
            rambo.setVida(vidaAtual - danoRecebido);
        } else {
            System.out.println("Rambo bloqueou o ataque!");
        }
        System.out.println("Status do " + rambo.getNome() + " após o ataque: " + rambo.getVida());

        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
         danoDoArqueiro = jorge.atacar();

         danoReal = danoDoArqueiro - juvenal.getDefesa();
        juvenal.setVida(juvenal.getVida() - danoReal);

        System.out.println("Status do " + juvenal.getNome() + " após o ataque: " + juvenal.getVida());

        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
        danoDoArqueiro = jorge.atacar();
        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");

        rambo.setVida(rambo.getVida() - (danoDoMago - rambo.getDefesa() > 0 ? danoDoMago - rambo.getDefesa() : 0));

        System.out.println("Status do " + rambo.getNome() + " após o ataque: " + rambo.getVida());

        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
         danoDoArqueiro = jorge.atacar();

         danoReal = danoDoArqueiro - juvenal.getDefesa();
        juvenal.setVida(juvenal.getVida() - danoReal);

        System.out.println("Status do " + juvenal.getNome() + " após o ataque: " + juvenal.getVida());
        System.out.println("\n--- FIM DO TURNO ---");

        if (rambo.getVida() > 0) {
            System.out.println(rambo.getNome() + " ainda está na luta!");
        } else {
            System.out.println(rambo.getNome() + " foi derrotado...");
        }

         danoRecebido = danoDoMago - rambo.getDefesa();

        if (danoRecebido > 0) {
            int vidaAtual = rambo.getVida();
            rambo.setVida(vidaAtual - danoRecebido);
        } else {
            // Opcional: printar que o ataque foi bloqueado
            System.out.println("Rambo bloqueou o ataque!");
        }
        System.out.println("Status do " + rambo.getNome() + " após o ataque: " + rambo.getVida());

        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
        danoDoArqueiro = jorge.atacar();

        danoReal = danoDoArqueiro - juvenal.getDefesa();
        juvenal.setVida(juvenal.getVida() - danoReal);

        System.out.println("Status do " + juvenal.getNome() + " após o ataque: " + juvenal.getVida());
        System.out.println("\n--- FIM DO TURNO ---");

         danoRecebido = danoDoMago - rambo.getDefesa();

        if (danoRecebido > 0) {
            int vidaAtual = rambo.getVida();
            rambo.setVida(vidaAtual - danoRecebido);
        } else {
            System.out.println("Rambo bloqueou o ataque!");
        }
        System.out.println("Status do " + rambo.getNome() + " após o ataque: " + rambo.getVida());

        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
        danoDoArqueiro = jorge.atacar();

        danoReal = danoDoArqueiro - juvenal.getDefesa();
        juvenal.setVida(juvenal.getVida() - danoReal);

        System.out.println("Status do " + juvenal.getNome() + " após o ataque: " + juvenal.getVida());
        System.out.println("\n--- FIM DO TURNO ---");

        danoRecebido = danoDoMago - rambo.getDefesa();

        if (danoRecebido > 0) {
            int vidaAtual = rambo.getVida();
            rambo.setVida(vidaAtual - danoRecebido);
        } else {
            System.out.println("Rambo bloqueou o ataque!");
        }
        System.out.println("Status do " + rambo.getNome() + " após o ataque: " + rambo.getVida());

        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
        danoDoArqueiro = jorge.atacar();

        danoReal = danoDoArqueiro - juvenal.getDefesa();
        juvenal.setVida(juvenal.getVida() - danoReal);

        System.out.println("Status do " + juvenal.getNome() + " após o ataque: " + juvenal.getVida());
        System.out.println("\n--- FIM DO TURNO ---");

        danoRecebido = danoDoMago - rambo.getDefesa();

        if (danoRecebido > 0) {
            int vidaAtual = rambo.getVida();
            rambo.setVida(vidaAtual - danoRecebido);
        } else {
            System.out.println("Rambo bloqueou o ataque!");
        }

        System.out.println("Status do " + rambo.getNome() + " após o ataque: " + rambo.getVida());

        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
        danoDoArqueiro = jorge.atacar();

        danoReal = danoDoArqueiro - juvenal.getDefesa();
        juvenal.setVida(juvenal.getVida() - danoReal);

        System.out.println("Status do " + juvenal.getNome() + " após o ataque: " + juvenal.getVida());
        System.out.println("\n--- FIM DO TURNO ---");

        danoRecebido = danoDoMago - rambo.getDefesa();

        if (danoRecebido > 0) {
            int vidaAtual = rambo.getVida();
            rambo.setVida(vidaAtual - danoRecebido);
        } else {
            System.out.println("Rambo bloqueou o ataque!");
        }
        System.out.println("Status do " + jorge.getNome() + "após o ataque: " + jorge.getVida());
        System.out.println("Status do " + rambo.getNome() + " após o ataque: " + rambo.getVida());

        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
        danoDoArqueiro = jorge.atacar();

        danoReal = danoDoArqueiro - juvenal.getDefesa();
        juvenal.setVida(juvenal.getVida() - danoReal);

        System.out.println("Status do " + juvenal.getNome() + " após o ataque: " + juvenal.getVida());
        System.out.println("\n--- FIM DO TURNO ---");

         danoRecebido = danoDoMago - rambo.getDefesa();

        if (danoRecebido > 0) {
            int vidaAtual = rambo.getVida();
            rambo.setVida(vidaAtual - danoRecebido);
        } else {
            System.out.println("Rambo bloqueou o ataque!");
        }
        System.out.println("Status do " + rambo.getNome() + " após o ataque: " + rambo.getVida());

        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
        danoDoArqueiro = jorge.atacar();

        danoReal = danoDoArqueiro - juvenal.getDefesa();
        juvenal.setVida(juvenal.getVida() - danoReal);

        System.out.println("Status do " + juvenal.getNome() + " após o ataque: " + juvenal.getVida());
        System.out.println("\n--- FIM DO TURNO ---");

        danoRecebido = danoDoMago - rambo.getDefesa();

        if (danoRecebido > 0) {
            int vidaAtual = rambo.getVida();
            rambo.setVida(vidaAtual - danoRecebido);
        } else {
            System.out.println("Rambo bloqueou o ataque!");
        }
        System.out.println("Status do " + juvenal.getNome() + "após o ataque" + juvenal.getVida());
        System.out.println("Status do " + rambo.getNome() + " após o ataque: " + rambo.getVida());

        System.out.println("\n" + jorge.getNome() + " dispara uma flecha crítica em " + juvenal.getNome() + "!");
        danoDoArqueiro = jorge.atacar();

        danoReal = danoDoArqueiro - juvenal.getDefesa();
        juvenal.setVida(juvenal.getVida() - danoReal);

        System.out.println("Status do " + juvenal.getNome() + " após o ataque: " + juvenal.getVida());
        System.out.println("\n--- FIM DO TURNO ---");

        IO.println("FIM DA BATALHA, RAMBO E JORGE WINS");

        if (rambo.getVida() > 0) {
            System.out.println(rambo.getNome() + " ainda está na luta!");
        } else {
            System.out.println(rambo.getNome() + " foi derrotado...");
        }
        if (jorge.getVida() > 0) {
            System.out.println(jorge.getNome() + " ainda está na luta!");
        } else {
            System.out.println(jorge.getNome() + " foi derrotado...");
        }
        if (juvenal.getVida() > 0) {
            System.out.println(juvenal.getNome() + " ainda está na luta!");
        } else {
            System.out.println(juvenal.getNome() + " foi derrotado...");
        }






    }
        }
        

