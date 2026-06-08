public class Avion extends Vehiculo {

    public Avion(String marca, int velocidadMaxima) {
        super(marca, velocidadMaxima);
    }

    @Override
    public void mover() {
        System.out.println(getMarca() + " despega y vuela por el cielo ✈️");
    }

    @Override
    public void tipoCombustible() {
        System.out.println(getMarca() + " usa queroseno (combustible de aviacion) 🛢️");
    }
}
