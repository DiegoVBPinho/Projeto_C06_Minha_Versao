package br.inatel.rpg.personagens;

import br.inatel.rpg.itens.Item;

public interface Heroi {
    public int addItem (Item item) throws Exception;

    public void usarInventario (int slot) throws Exception;


}
