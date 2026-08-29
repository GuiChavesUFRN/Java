// import Recompensa.java;
// import EstadoAtual.java;

package game;

public class Missao {
  private Recompensa rec;
  private EstadoAtual est;

  public Missao(Recompensa r) {
    this.rec = r;
    this.est = EstadoAtual.DISPONIVEL;
  }

  public void iniciar() {
    if (est != EstadoAtual.DISPONIVEL) {
      throw new IllegalStateException("missão não disponível");
    }

    est = EstadoAtual.EM_ANDAMENTO;
  }

  public Recompensa concluir() {
    if (est != EstadoAtual.EM_ANDAMENTO) {
      throw new IllegalStateException("esta não é a missão atual");
    }

    est = EstadoAtual.CONCLUIDA;
    return rec;
  }
}