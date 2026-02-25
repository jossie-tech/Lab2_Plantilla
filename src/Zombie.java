public class Zombie extends Ente {

  public Zombie(String nombre, double fuerza, double defensa, double velocidad, double vida, String fraseVictoria) {
    setNombre(nombre);
    setFuerza(fuerza);
    setDefensa(defensa);
    setVelocidad(velocidad);
    setVida(vida);
    setFraseVictoria(fraseVictoria);
  }
  public double getPoder(){
    double poderZombie = getFuerza();
    return  poderZombie;
  }

  public void declararVictoria() {
    StringBuilder fraseVictoria = new StringBuilder();

    for (int i = 0; i < getFraseVictoria().length(); i++) {
      fraseVictoria.append("Raw");
    }
    System.out.println(fraseVictoria);
  }
}
