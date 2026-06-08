public class Auto extends Vehiculo {

    public Auto(String marca, int velocidadMaxima) {
        super(marca, velocidadMaxima);
    }

    @Override
    public void mover() {
        System.out.println(getMarca() + " se mueve por la carretera con 4 ruedas 🚗");
    }

    @Override
    public void tipoCombustible() {
        System.out.println(getMarca() + " usa gasolina o electrico ⛽");
    }
}
