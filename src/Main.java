import java.util.ArrayList;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    System.out.print("*** Bienvenido a Zombiweb, donde la mayor pesadilla esta por llegar. ***");
    System.out.println();
    System.out.print(
        "En la primera etapa vas a configurar tu partida y en la segunda los zombies van a ir a por ti buahaha.");
    System.out.println();

    boolean finInicio = false;
    boolean finjuego = false;
    Scanner scanner = new Scanner(System.in);
    ArrayList<Objeto> objetos = new ArrayList<>();
    ArrayList<Ente> entes = new ArrayList<>();
    AppController controller = new AppController();

    while (!finInicio) {
      System.out.println();
      System.out.println("Elige la opcion que desees: ");
      System.out.println("1. Añadir objetos a la lista");
      System.out.println("2. Añadir un superviviente");
      System.out.println("3. Añadir un zombie");
      System.out.println("4. Empezar el juego");
      System.out.println();
      String opcion = scanner.nextLine();
      System.out.println();

      switch (opcion) {
        case "1" -> controller.agregarObjeto(objetos);
        case "2" -> controller.agregarSuperviviente(entes, objetos);
        case "3" -> controller.agregarZombie(entes);
        case "4" -> {
          int res = controller.verificarListaPura(entes);
          switch (res) {
            case 1:
              System.out.println("No se tienen supervivientes");
              break;

            case 2:
              System.out.println("No se tienen zombies");
              break;

            case 3:
              System.out.println("No se tienen elementos en la lista");
              break;

            case 4:
              System.out.println("La lista contiene supervivientes y zombies");
              finInicio = true;
              break;
          }
        }
        default -> System.out.println("Opción no valida");
      }
    }
    System.out.println();
    System.out.println("*** Juego iniciado ***");
    System.out.println();

    while (!finjuego) {
      Superviviente supervivienteActivo = controller.obtenerSupervivienteMasValiente(entes);
      System.out.println(
          "El superviviente " + supervivienteActivo.getNombre() + " ha decidido pelear");
      Zombie zombieActivo = controller.obtenerZombieMasDebil(entes);
      System.out.println("Se realizara el combate contra el zombie  " + zombieActivo.getNombre());
      System.out.println();
      boolean terminoBatalla = false;
      System.out.println("*** La batalla a iniciado ***");

      while (!terminoBatalla) {
        System.out.println();

        while (supervivienteActivo.getVida() > 0 && zombieActivo.getVida() > 0) {
          if (supervivienteActivo.getVelocidad() > zombieActivo.getVelocidad()) {
            System.out.println("*** Ataque del superviviente ***");
            controller.atacarZombie(supervivienteActivo.getPoder(), zombieActivo);
            if (zombieActivo.getVida() > 0) {
              System.out.println("*** Ataque del zombie ***");
              controller.defenderseDeZombie(zombieActivo.getPoder(), supervivienteActivo);
            }
          } else {
            System.out.println("*** Ataque del zombie ***");
            controller.defenderseDeZombie(zombieActivo.getPoder(), supervivienteActivo);
            if (supervivienteActivo.getVida() > 0) {
              System.out.println("*** Ataque del superviviente ***");
              controller.atacarZombie(supervivienteActivo.getPoder(), zombieActivo);
            }
          }
        }

        if (zombieActivo.getVida() <= 0) {

          supervivienteActivo.declararVictoria();

          System.out.println();
          System.out.println("El zombie " + zombieActivo.getNombre() + " ha muerto");

          entes.remove(zombieActivo);

          int kills = supervivienteActivo.getKills() + 1;
          supervivienteActivo.setKills(kills);

          supervivienteActivo.curarse();

          System.out.println();
          System.out.println(
              "A "
                  + supervivienteActivo.getNombre()
                  + " le queda "
                  + supervivienteActivo.getVida()
                  + " de vida.");
          System.out.println();

          boolean foundZombie = false;

          for (Ente ente : entes) {
            if (ente instanceof Zombie) {
              foundZombie = true;
              break;
            }
          }

          if (!foundZombie) {
            System.out.println("*** Fin de la batalla. ***");
            System.out.println(
                "No queda ningun zombie. El mundo se ha salvado de esta crisis, pero aun hay mucho que trabajar.");
            System.out.println();
            terminoBatalla = true;
            finjuego = true;
            System.out.println("*** Fin del juego. ***");
          } else {
            System.out.println("*** Fin de la batalla. ***");
            terminoBatalla = true;
          }
        } else if (supervivienteActivo.getVida() <= 0) {

          zombieActivo.declararVictoria();

          System.out.println("El superviviente " + supervivienteActivo.getNombre() + " ha muerto");
          System.out.println("logro elimiar " + supervivienteActivo.getKills() + " zombies");
          entes.remove(supervivienteActivo);
          System.out.println(
              "A "
                  + zombieActivo.getNombre()
                  + " le queda "
                  + zombieActivo.getVida()
                  + " de vida.");
          boolean foundSuperViviente = false;

          for (Ente ente : entes) {
            if (ente instanceof Superviviente) {
              foundSuperViviente = true;
              break;
            }
          }

          if (!foundSuperViviente) {
            System.out.println("*** Fin de la batalla. ***");
            System.out.println(
                "No queda ningun superviviente vivo. Los zombies arrasaron con el mundo.  GAME OVER");
            System.out.println();
            terminoBatalla = true;
            finjuego = true;
            System.out.println("*** Fin del juego. ***");
          } else {
            System.out.println("*** Fin de la batalla. ***");
            terminoBatalla = true;
          }
        }
      }
    }
  }
}
