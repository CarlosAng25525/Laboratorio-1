public class Habilidad {
    private String nombre;
    private String efecto; 
    private int valorEfecto;
    private double probabilidad;

    public Habilidad(String nombre, String efecto, int valorEfecto, double probabilidad) {
        this.nombre = nombre;
        this.efecto = efecto;
        this.valorEfecto = valorEfecto;
        this.probabilidad = probabilidad;
    }

    public String getNombre() { return nombre; }
    public String getEfecto() { return efecto; }
    public int getValorEfecto() { return valorEfecto; }
    public double getProbabilidad() { return probabilidad; }
}
