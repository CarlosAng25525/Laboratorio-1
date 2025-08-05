import java.util.ArrayList;

public class Entrenador {
    private String nombre;
    private ArrayList<Pokemon> pokemones = new ArrayList<>();
    private int rondasGanadas = 0;

    public Entrenador(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    public void agregarPokemon(Pokemon p) { pokemones.add(p); }

    public Pokemon seleccionarPokemon(int indice) { return pokemones.get(indice); }

    public void incrementarRondasGanadas() { rondasGanadas++; }

    public int getRondasGanadas() { return rondasGanadas; }

    public ArrayList<Pokemon> getPokemones() { return pokemones; }
}
