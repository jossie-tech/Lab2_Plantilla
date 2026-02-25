public class ObjetoCurativo extends Objeto{

    int vidaRestaurada;

    public ObjetoCurativo(String nombre, String descripcion, int vidaRestaurada) {
        super(nombre, descripcion);
        this.vidaRestaurada = vidaRestaurada;
    }
}
