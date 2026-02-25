import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class AppController {

  Scanner scanner = new Scanner(System.in);

  public void agregarObjeto(ArrayList<Objeto> lista) {
    boolean nombreValido = false;
    String nombre = null;
    while (!nombreValido) {
      System.out.println("Indique el nombre del objeto");
      nombre = scanner.nextLine();
      if (nombre != null && !nombre.isEmpty()) {
        nombreValido = true;
      } else {
        System.out.println("Error: El nombre del objeto no puede estar vacio");
      }
    }

    System.out.println();
    boolean descripcionValida = false;
    String descripcion = null;

    while (!descripcionValida) {
      System.out.println("Indique el uso del objeto");
      descripcion = scanner.nextLine();
      if (descripcion != null && !descripcion.isEmpty()) {
        descripcionValida = true;
      } else {
        System.out.println("Error: El objeto debe tener una descripción");
      }
    }

    boolean opcionValida = false;

    while (!opcionValida) {
      System.out.println();
      System.out.println("Elija el tipo de objeto:");
      System.out.println("1. Arma");
      System.out.println("2. Objeto curativo");
      System.out.println("3. Otro");
      System.out.println();
      String opcion = scanner.nextLine();
      System.out.println();

      switch (opcion) {
        case "1":
          double poder = 0;
          boolean poderValido = false;

          while (!poderValido) {
            try {
              System.out.println("Indique el poder del arma:");
              poder = Double.parseDouble(scanner.nextLine());
              if (poder > 0 && poder < 1000) {
                poderValido = true;
              } else {
                System.out.println("El poder debe ser mayor a 0 y menor a 1000");
                System.out.println();
              }
            } catch (NumberFormatException e) {
              System.out.println("Error: El poder del arma debe ser un número." + e);
              System.out.println();
            }
          }

          System.out.println();
          Arma arma = new Arma(nombre, descripcion, poder);
          lista.add(arma);
          System.out.println("Tu " + nombre + " fue guardado exitosamente");
          System.out.println();
          opcionValida = true;
          break;

        case "2":
          int vidaRestaurada = 0;
          boolean vidaValida = false;

          while (!vidaValida) {
            try {
              System.out.println("Indique la vida que restaura el objeto:");
              vidaRestaurada = Integer.parseInt(scanner.nextLine());
              vidaValida = true;
            } catch (NumberFormatException e) {
              System.out.println("Error: La cantidad de vida restaurada debe ser un número." + e);
              System.out.println();
            }
          }
          System.out.println();
          ObjetoCurativo objetoCurativo = new ObjetoCurativo(nombre, descripcion, vidaRestaurada);
          lista.add(objetoCurativo);
          System.out.println();
          System.out.println("Tu " + nombre + " fue guardado exitosamente");
          System.out.println();
          opcionValida = true;
          break;

        case "3":
          Objeto objeto = new Objeto(nombre, descripcion);
          lista.add(objeto);
          System.out.println();
          System.out.println("Tu " + nombre + " fue guardado exitosamente");
          System.out.println();
          opcionValida = true;
          break;

        default:
          System.out.println("Opción no valida");
      }
    }
    System.out.println("Lista de objetos:");

    for (Objeto objeto : lista) {
      System.out.println(objeto.getNombre() + ": " + objeto.getDescripcion());
    }
  }

  public void agregarSuperviviente(ArrayList<Ente> lista, ArrayList<Objeto> objetos) {
    boolean nombreValido = false;
    String nombre = null;

    while (!nombreValido) {
      System.out.println("Indique el nombre del superviviente");
      nombre = scanner.nextLine();
      if (nombre != null && !nombre.isEmpty()) {
        nombreValido = true;
      } else {
        System.out.println("Error: El nombre del superviviente no puede estar vacio");
      }
    }

    System.out.println();
    double fuerza = 0;
    boolean fuerzaValida = false;

    while (!fuerzaValida) {
      try {
        System.out.println("Indique la fuerza del superviviente");
        fuerza = Double.parseDouble(scanner.nextLine());
        fuerzaValida = true;
        System.out.println();
      } catch (NumberFormatException e) {
        System.out.println("Error: La fuerza debe ser un número." + e);
      }
    }

    double defensa = 0;
    boolean defensaValida = false;

    while (!defensaValida) {
      try {
        System.out.println("Indique la defensa del superviviente");
        defensa = Double.parseDouble(scanner.nextLine());
        defensaValida = true;
        System.out.println();
      } catch (NumberFormatException e) {
        System.out.println("Error: La defensa debe ser un número." + e);
      }
    }

    double velocidad = 0;
    boolean velocidadValida = false;

    while (!velocidadValida) {
      try {
        System.out.println("Indique la velocidad del superviviente");
        velocidad = Double.parseDouble(scanner.nextLine());
        velocidadValida = true;
        System.out.println();
      } catch (NumberFormatException e) {
        System.out.println("Error: La velocidad debe ser un número." + e);
      }
    }

    int valentia = 0;
    boolean valentiaValida = false;

    while (!valentiaValida) {
      try {
        System.out.println("Indique la valentia del superviviente");
        valentia = Integer.parseInt(scanner.nextLine());
        valentiaValida = true;
        System.out.println();
      } catch (NumberFormatException e) {
        System.out.println("Error: La valentia debe ser un número." + e);
      }
    }

    int sanidad = (int) (255 - fuerza - defensa);
    System.out.println("Capacidad de sanidad del superviviente: " + sanidad);
    System.out.println();

    double vida = 0;
    boolean vidaValida = false;

    while (!vidaValida) {
      try {
        System.out.println("Indique la vida del superviviente");
        vida = Double.parseDouble(scanner.nextLine());
        vidaValida = true;
        System.out.println();
      } catch (NumberFormatException e) {
        System.out.println("Error: La vida debe ser un número." + e);
      }
    }

    String fraseVictoria = null;
    boolean fraseValida = false;

    while (!fraseValida) {
      System.out.println("Indique la frase de victoria del superviviente");
      fraseVictoria = scanner.nextLine();
      if (fraseVictoria != null && !fraseVictoria.isEmpty()) {
        fraseValida = true;
      } else {
        System.out.println("Error: El superviviente debe tener una frase de victoria");
      }
    }
    System.out.println();

    int cantidadObjetos = 0;
    boolean cantidadObjetosValida = false;

    while (!cantidadObjetosValida) {
      try {
        System.out.println("Indique la cantidad de objetos del superviviente");
        cantidadObjetos = Integer.parseInt(scanner.nextLine());
        if (objetos.size() != 0) {
          if (!(cantidadObjetos <= 0) && !(cantidadObjetos > objetos.size())) {
            cantidadObjetosValida = true;
            System.out.println();
          } else {
            if (cantidadObjetos <= 0) {
              System.out.println(
                  "El puperviviente debe llevar al menos un objeto en su inventario");
              System.out.println();
            } else if (cantidadObjetos > 0) {
              System.out.println(
                  "El superviviente no puede llevar mas objetos de los que tiene en su inventario");
              System.out.println();
            }
          }
        } else {
          System.out.println("No hay objetos que poner en el inventario");
          System.out.println();
          cantidadObjetosValida = true;
        }
      } catch (NumberFormatException e) {
        System.out.println("Error: La cantidad de objetos debe ser un número." + e);
      }
    }

    System.out.println("Lista de inventario: ");
    Collections.shuffle(objetos, new Random());
    cantidadObjetos = Math.min(cantidadObjetos, objetos.size());
    List<Objeto> subLista = objetos.subList(0, cantidadObjetos);
    ArrayList<Objeto> inventario = new ArrayList<>(subLista);

    for (Objeto objeto : inventario) {
      System.out.println(objeto.getNombre());
    }

    Superviviente superviviente =
        new Superviviente(
            nombre, fuerza, defensa, velocidad, vida, fraseVictoria, inventario, valentia, sanidad);
    lista.add(superviviente);
    System.out.println();
    System.out.println("Superviviente " + nombre + " añadido exitosamente");
    System.out.println();
  }

  public void agregarZombie(ArrayList<Ente> lista) {
    boolean nombreValido = false;
    String nombre = null;

    while (!nombreValido) {
      System.out.println("Indique el nombre del zombie");
      nombre = scanner.nextLine();
      if (nombre != null && !nombre.isEmpty()) {
        nombreValido = true;
      } else {
        System.out.println("Error: El nombre del zombie no puede estar vacio");
      }
    }

    System.out.println();
    double fuerza = 0;
    boolean fuerzaValida = false;

    while (!fuerzaValida) {
      try {
        System.out.println("Indique la fuerza del zombie");
        fuerza = Double.parseDouble(scanner.nextLine());
        fuerzaValida = true;
        System.out.println();
      } catch (NumberFormatException e) {
        System.out.println("Error: La fuerza debe ser un número." + e);
      }
    }

    double defensa = 0;
    boolean defensaValida = false;

    while (!defensaValida) {
      try {
        System.out.println("Indique la defensa del zombie");
        defensa = Double.parseDouble(scanner.nextLine());
        defensaValida = true;
        System.out.println();
      } catch (NumberFormatException e) {
        System.out.println("Error: La defensa debe ser un número." + e);
      }
    }

    double velocidad = 0;
    boolean velocidadValida = false;

    while (!velocidadValida) {
      try {
        System.out.println("Indique la velocidad del zombie");
        velocidad = Double.parseDouble(scanner.nextLine());
        velocidadValida = true;
        System.out.println();
      } catch (NumberFormatException e) {
        System.out.println("Error: La velocidad debe ser un número." + e);
      }
    }

    double vida = 0;
    boolean vidaValida = false;

    while (!vidaValida) {
      try {
        System.out.println("Indique la vida del zombie");
        vida = Double.parseDouble(scanner.nextLine());
        vidaValida = true;
        System.out.println();
      } catch (NumberFormatException e) {
        System.out.println("Error: La vida debe ser un número." + e);
      }
    }

    boolean fraseValida = false;
    String fraseVictoria = null;

    while (!fraseValida) {
      System.out.println("Indique la frase de victoria del zombie");
      fraseVictoria = scanner.nextLine();
      if (fraseVictoria != null && !fraseVictoria.isEmpty()) {
        fraseValida = true;
      } else {
        System.out.println("Error: El zombie debe tener una frase de victoria");
      }
    }

    System.out.println();
    Zombie zombie = new Zombie(nombre, fuerza, defensa, velocidad, vida, fraseVictoria);
    lista.add(zombie);
    System.out.println();
    System.out.println("Zombie " + nombre + " añadido exitosamente");
    System.out.println();
  }

  public int verificarListaPura(ArrayList<Ente> lista) {

    System.out.println("Lista de Entes:");
    boolean contieneSuperviviente = false;
    boolean contieneZombie = false;
    int caso = 0;

    if (lista.size() != 0) {
      for (Ente ente : lista) {
        if (ente instanceof Superviviente) {
          contieneSuperviviente = true;
        }
        if (ente instanceof Zombie) {
          contieneZombie = true;
        }
      }
      if (!contieneSuperviviente) {
        caso = 1;
      }
      if (!contieneZombie) {
        caso = 2;
      }
      if (contieneSuperviviente && contieneZombie) {
        caso = 4;
      }
    } else {
      caso = 3;
    }
    return caso;
  }

  public Superviviente obtenerSupervivienteMasValiente(ArrayList<Ente> lista) {
    Superviviente supervivienteMasValiente = null;

    for (Ente ente : lista) {
      if (ente instanceof Superviviente) {
        Superviviente superviviente = (Superviviente) ente;
        if (supervivienteMasValiente == null
            || superviviente.getValentia() > supervivienteMasValiente.getValentia()) {
          supervivienteMasValiente = superviviente;
        }
      }
    }

    return supervivienteMasValiente;
  }

  public Zombie obtenerZombieMasDebil(ArrayList<Ente> lista) {
    Zombie zombieMasDebil = null;

    for (Ente ente : lista) {
      if (ente instanceof Zombie) {
        Zombie zombie = (Zombie) ente;
        if (zombieMasDebil == null || zombie.getFuerza() < zombieMasDebil.getFuerza()) {
          zombieMasDebil = zombie;
        }
      }
    }

    return zombieMasDebil;
  }

  public void atacarZombie(double poder, Zombie zombie) {
    double vidaZombie = zombie.getVida() - Math.max(0, poder - zombie.getDefensa());
    double dano = ((zombie.getVida() - vidaZombie) / zombie.getVida()) * 100;
    double defensaZombie = 0;
    System.out.println(
        "El zombie "
            + zombie.getNombre()
            + " ha recibido "
            + (zombie.getVida() - vidaZombie)
            + " de daño");
    if (dano > 0.10) {
      defensaZombie = zombie.getDefensa() - (zombie.getDefensa() * 0.25);
      System.out.println("Al zombie " + zombie.getNombre() + " se le rompio la defensa");
    }
    zombie.setVida(vidaZombie);
    zombie.setDefensa(defensaZombie);
    System.out.println();
  }

  public void defenderseDeZombie(double poder, Superviviente superviviente) {

    double vidaSuperviviente =
        superviviente.getVida() - Math.max(0, poder - superviviente.getDefensa());
    System.out.println(
        "El superviviente "
            + superviviente.getNombre()
            + " ha recibido "
            + (superviviente.getVida() - vidaSuperviviente)
            + " de daño");
    superviviente.setVida(vidaSuperviviente);
    double susto = Math.random();

    if (susto == 1) {
      int sanidad = (int) (superviviente.getSanidad() - superviviente.getFuerza());
      if (sanidad < 0) {
        superviviente.setTrauma(true);
        System.out.println(
            "El superviviente " + superviviente.getNombre() + " ha quedado traumado");
        System.out.println();
      }
      System.out.println();
    }
  }
}
