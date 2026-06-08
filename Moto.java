public class Moto extends Vehiculo {

    public Moto(String marca, int velocidadMaxima) {
        super(marca, velocidadMaxima);
    }

    @Override
    public void mover() {
        System.out.println(getMarca() + " se mueve rapido por la ciudad con 2 ruedas 🏍️");
    }

    @Override
    public void tipoCombustible() {
        System.out.println(getMarca() + " usa gasolina de alto octanaje ⛽");
    }
}
