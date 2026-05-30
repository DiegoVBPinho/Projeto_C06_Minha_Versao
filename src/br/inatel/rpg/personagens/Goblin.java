package br.inatel.rpg.personagens;

import br.inatel.rpg.itens.Arma;
import java.util.Random;

public class Goblin extends Personagem{
    private int ouro;
    Random random = new Random();

    public Goblin(String nome, float vida, int forca, Arma arma, int ouro) {
        super(nome, vida, forca,arma);
        this.ouro = ouro;
    }

    @Override
    public float getVida() {
        return vida;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public void setVida(float vida) {
        this.vida = vida;
    }

    @Override
    public boolean defender() {
        if(random.nextInt(10) <= 1){
            System.out.printf("%s, o goblin, escapa do ataque e sai ileso.\n", nome);
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public float atacar() {
        float dado = random.nextInt(21);
        if(dado == 0){
            System.out.printf("%s, o goblin, erra o ataque.\n", nome);
            return 0;
        }
        else if (dado == 20){
            float dano = arma.getDano() + forca;
            System.out.printf("%s, o goblin, acerta um ataque crítico no oponente resultando em %f de dano.\n", nome, dano);
            return dano;
        }
        else {
            float dano = (float) (dado * 0.05 * (forca + arma.getDano()));
            System.out.printf("%s, o goblin, acerta seu ataque resultando em %f.2 de dano.\n", nome, dano);
            return dano;
        }
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        System.out.printf("Informações do %s, o goblin:\n", nome);
        System.out.println("Nome: " + nome);
        System.out.printf("Vida: " + vida);
        System.out.println("Força: " + forca);
        System.out.println("-= Arma utilizada =-");
        System.out.println("Nome: " + arma.getNome());
        System.out.println("Dano: " + arma.getDano());
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
    }

    public int droprarOuro() {
        System.out.printf("%s, o goblin, deixa todo seu ouro cair ao ser derrotado, dropando %d de ouro", nome, ouro);
        return ouro;
    }
}
