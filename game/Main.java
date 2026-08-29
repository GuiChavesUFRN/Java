// import Java.Aventureiro.java;
// import Java.Missao.java;

package game;

public class Main {
  public static void main(String[] args) {
    Aventureiro bob = new Aventureiro("bob");

    Item bolo = new Item("bolo", 10);
    Item ouro = new Item("ouro", 500);

    Recompensa r1 = new Recompensa(bolo, 5);
    Recompensa r2 = new Recompensa(ouro, 80);

    Missao carga = new Missao(r1);
    Missao padaria = new Missao(r1);
    Missao dragao = new Missao(r2);

    bob.verInv();

    bob.ComecarMissao(carga);
    bob.ConcluirMissao();
    bob.verInv();

    bob.ComecarMissao(dragao);
    bob.ConcluirMissao();
    bob.verInv();

    bob.ComecarMissao(padaria);
    bob.ConcluirMissao();
    bob.verInv();
  }
}