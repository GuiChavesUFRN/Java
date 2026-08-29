// import Item.java;
package game;
import java.util.List;
import java.util.ArrayList;

public class Inventario {
  private List<Item> itens = new ArrayList<Item>();
  private int max = 10;

  public List<Item> VerItens() {
    return List.copyOf(itens);
  }

  public void AddItem(Item i) {
    if (itens.size() >= this.max) {
      throw new ArithmeticException("Inventário cheio!");
    } else {
      itens.add(i);
    }
  }
}