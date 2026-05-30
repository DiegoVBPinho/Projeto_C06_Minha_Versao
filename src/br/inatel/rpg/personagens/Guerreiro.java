
package br.inatel.rpg.personagens;
import br.inatel.rpg.itens.Arma;
import br.inatel.rpg.itens.Item;
import java.util.Random;
import java.util.Vector;



public class Guerreiro extends Personagem implements Heroi{



    //atributos
    Random random = new Random();
    Vector<Item>inventario;


    Guerreiro(Vector<Item> inventario, int força, int vida, Arma arma, String nome) throws Exception
    {

        super (nome, vida, força, arma);

        if(inventario.size() > 5)
        {
            throw new Exception("Inventário deve ser menor que 5!");
        }
        this.inventario = inventario;
    }


    // metodos

    @Override
    public boolean defender() {
        if(random.nextInt(10) <= 5){ // 50% de chance de defender
            System.out.printf("%s, o Guerreiro, defende.\n", this.nome);
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public float atacar() {
        float dado = random.nextInt(21);
        if(dado ==0 ){
            float danoMinimo = forca;
            System.out.printf("%s, o Guerreiro, causa somente dano de força. Dano = %f .\n", this.nome,danoMinimo);
            return danoMinimo;
        }
        else if (dado > 0 && dado < 11 ){
            float dano = arma.getDano() + forca;
            System.out.printf("%s, o Guerreiro, usa sua arma para dar %f de dano.\n", nome, dano);
            return dano;
        }
        else {
            float danoMaximo = 2 * (forca + arma.getDano());
            System.out.printf("%s, o Guerreiro, dá golpe duplo, resultando em %f.2 de dano.\n", nome, danoMaximo);
            return danoMaximo;
        }
    }

    @Override
    public void mostrarInfo() {
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        System.out.printf("Informações do %s, o Guerreiro:\n", nome);
        System.out.println("Nome: " + nome);
        System.out.printf("Vida: " + vida);
        System.out.println("Força: " + forca);
        System.out.println("-= Arma utilizada =-");
        System.out.println("Nome: " + arma.getNome());
        System.out.println("Dano: " + arma.getDano());
        System.out.println("-= Inventario =-");

        for(int i = 0; i< inventario.size();i++)
        {
            System.out.println("Item" + i + " : " + inventario.get(i).getNome());
        }
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
    }

public float bonusAtk()
{
    float dado = random.nextInt(11);
    return (float) (this.atacar() * (dado * 0.01));
}


    public int addItem (Item item) throws Exception // alterado para INT - Alterar o UML - //Retorna a posição do item no inventario
    {
        //  [ I ] [ I ] [ N ] [ I  ] [ I ]
        //primeiro tenta preencher um slot vazio.

        for(int i = 0; i < inventario.size();i++)
        {
            if (inventario.get(i) == null)
            {
                inventario.set(i, item);
                return i;
            }
        }

        //Verifica se ultrapassou o limite de 5 unidades
        if(inventario.size() == 5)
        {
            throw new Exception("I cannot carry any more!");
        }

        //se não ultrapassou, cria uma posição no final do vetor e retorna a posição.
        inventario.add(item);
        System.out.println("Item adicionado no inventario");
        return inventario.size() - 1;
    }

    public void usarInventario (int slot) throws Exception
    {

        if (slot < 0 || slot >= inventario.size())
        {
            throw new Exception("Slot Inexistente!");
        }


        if (inventario.get(slot) == null)
        {
            throw new Exception("Slot vazio!");
        }



        System.out.println("Usou o item: " + inventario.get(slot).getNome());
        inventario.set(slot, null); // esvaziei o slot usado pelo usuário

    }


}
