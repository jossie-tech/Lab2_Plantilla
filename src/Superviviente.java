import java.util.ArrayList;

public class Superviviente extends Ente {

    private ArrayList<Objeto> inventario;
    private int kills = 0;
    private int sanidad;
    private int valentia;
    private boolean trauma = false;

    public Superviviente(String nombre, double fuerza, double defensa, double velocidad, double vida, String fraseVictoria, ArrayList<Objeto> inventario, int valentia, int sanidad) {
        setNombre(nombre);
        setFuerza(fuerza);
        setDefensa(defensa);
        setVelocidad(velocidad);
        setVida(vida);
        setFraseVictoria(fraseVictoria);
        this.inventario = inventario;
        this.valentia = valentia;
        this.sanidad = sanidad;
    }

    public ArrayList<Objeto> getInventario() {
        return inventario;
    }

    public void setInventario(ArrayList<Objeto> inventario) {
        this.inventario = inventario;
    }

    public int getKills() {
        return kills;
    }

    public void setKills(int kills) {
        this.kills = kills;
    }

    public int getSanidad() {
        return sanidad;
    }

    public void setSanidad(int sanidad) {
        this.sanidad = sanidad;
    }

    public int getValentia() {
        return valentia;
    }

    public void setValentia(int valentia) {
        this.valentia = valentia;
    }

    public boolean isTrauma() {
        return trauma;
    }

    public void setTrauma(boolean trauma) {
        this.trauma = trauma;
    }

    public double getPoder() {
        double poderSuperViviente = getFuerza();
        ArrayList<Arma> armas = new ArrayList<>();

        for (Objeto objeto : inventario) {
            if (objeto instanceof Arma) {
                Arma arma = (Arma) objeto;
                armas.add(arma);
            }
        }

        int limite = Math.min(armas.size(), 2);

        for (int i = 0; i < limite; i++) {
            poderSuperViviente += armas.get(i).poder;
            System.out.println( getNombre() + " : usa una " + armas.get(i).getNombre());
        }

        return poderSuperViviente;
    }

    public void declararVictoria() {
        System.out.println(getFraseVictoria());

        if (trauma) {
            System.out.println("Pero igual este mundo no tiene esperanza");
        double newVida = getVida() / 2;
        setVida(newVida);
        }
    }
    public void curarse() {
        ArrayList<ObjetoCurativo> curas = new ArrayList<>();

        for (Objeto objeto : inventario) {
            if (objeto instanceof ObjetoCurativo) {
                ObjetoCurativo objetoCurativo = (ObjetoCurativo) objeto;
                curas.add(objetoCurativo);
            }
        }

        if (curas.size() > 0) {
            for (int i = 0; i < curas.size(); i++) {
                double newVida = getVida() + curas.get(i).vidaRestaurada;
                setVida(newVida);
                inventario.remove(curas.get(i));
                return;
            }
        } else {
            System.out.printf("No hay objetos curativos en el inventario");
        }
    }
}
