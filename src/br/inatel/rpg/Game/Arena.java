package br.inatel.rpg.Game;

import br.inatel.rpg.personagens.Goblin;
import br.inatel.rpg.personagens.Guerreiro;
import br.inatel.rpg.personagens.Mago;
import br.inatel.rpg.personagens.Personagem;
import java.util.Random;
import java.util.Scanner;

public class Arena {
    private static boolean jogando = false;

    public static boolean getJogando() {
        return jogando;
    }

    public static void Jogar() {
        System.out.println();
    }

    public static void Combater(Personagem p1, Personagem p2) {
        Random random = new Random();
        p1.mostrarInfo();
        while(p1.getVida() > 0 && p2.getVida() > 0) {
            float dano = p1.atacar();
            if(!p2.defender()) {
                p2.setVida((p2.getVida()-dano));
            }
            if(!jogando) {
                if(random.nextInt() <= 3) {
                    if (p1 instanceof Mago || p1 instanceof Guerreiro) {
                        System.out.printf("%s irá usar um item", p1.getNome());
                    }
                }
            }
            else {
                if (usarItem()) {
                    System.out.printf("%s irá usar um item", p1.getNome());
                }
            }
        }
        if(p1 instanceof Goblin && p1.getVida() <= 0) {
            ((Goblin) p1).droprarOuro();
        }

        if(p1.getVida() > 0) {
            System.out.printf("%s saiu vencedor da batalha com %f.2 de vida restante", p1.getNome(), p1.getVida());
        }

    }

    public static boolean usarItem() {
        System.out.println("Pretende usar um item? [1 = Sim | 0 = Não]");
        Scanner scanner = new Scanner(System.in);
        int entrada = scanner.nextInt();
        if (entrada == 1) {
            return true;
        }
        else {
            return false;
        }
    }
}
