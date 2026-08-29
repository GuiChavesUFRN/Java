package game;

public class Item {
  private String nome;
  private int valor;

  public Item(String n, int v) {
    this.nome = n;
    this.valor = v;
  }

  public String nome() { return nome; }

  public int valor() { return valor; }
}