// import Item.java;

package game;

public class Recompensa {
  private Item item;
  private int exp;

  public Recompensa(Item i, int e) {
    this.item = i;
    this.exp = e;
  }

  public Item item() { return item; }

  public int exp() { return exp; }
}