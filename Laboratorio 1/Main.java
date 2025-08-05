public class Main {
    public static void main(String[] args) {
        Habilidad llamaFinal = new Habilidad("Llama Final", "ataque", 15, 30);
        Habilidad escudoNatural = new Habilidad("Escudo Natural", "defensa", 20, 40);

        Pokemon charmander = new Pokemon("Charmander", "Fuego", 50, 30, llamaFinal);
        Pokemon squirtle = new Pokemon("Squirtle", "Agua", 45, 40, escudoNatural);

        Entrenador ash = new Entrenador("Ash");
        Entrenador misty = new Entrenador("Misty");

        ash.agregarPokemon(charmander);
        misty.agregarPokemon(squirtle);

        Batalla batalla = new Batalla(ash, misty);
        batalla.iniciarBatalla();
    }
}
