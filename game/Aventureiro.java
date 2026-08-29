// import Inventario.java;

package game;
import java.util.List;
import java.util.ArrayList;

public class Aventureiro {
  private int exp;
  private String nome;
  private Inventario inv;
  private Missao missao;

  public Aventureiro(String n) {
    this.nome = n;
    this.exp = 0;
    this.inv = new Inventario();
  }

  public void ComecarMissao(Missao m) {
    missao = m;
    missao.iniciar();
  }

  public void ConcluirMissao() {
    Recompensa rec = missao.concluir();
    inv.AddItem(rec.item());
    exp = exp + rec.exp();
  }

  public int verExp() { return exp; }

  public void verInv() { 
    List<Item> itens = inv.VerItens();
    for (int i = 0; i < itens.size(); i++) {
      System.out.printf(itens.get(i).nome() + " ");
    }
    System.out.printf("\n");
  }
}