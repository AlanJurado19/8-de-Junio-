public abstract class Vehiculo {

    private String marca;
    private int velocidadMaxima;

    public Vehiculo(String marca, int velocidadMaxima) {
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }

    public String getMarca() { return marca; }
    public int getVelocidadMaxima() { return velocidadMaxima; }

    // Metodos abstractos - cada subclase los define a su manera
    public abstract void mover();
    public abstract void tipoCombustible();

    // Metodo concreto - igual para todos
    public void mostrarInfo() {
        System.out.println("Marca: " + marca + " | Velocidad maxima: " + velocidadMaxima + " km/h");
    }
}
