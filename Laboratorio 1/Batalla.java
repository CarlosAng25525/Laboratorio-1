public class Batalla {
    private Entrenador entrenador1;
    private Entrenador entrenador2;
    private int rondaActual = 1;

    public Batalla(Entrenador e1, Entrenador e2) {
        this.entrenador1 = e1;
        this.entrenador2 = e2;
    }

    public void iniciarBatalla() {
        // Aquí iría la lógica para jugar 4 rondas
        System.out.println("Iniciando batalla entre " + entrenador1.getNombre() + " y " + entrenador2.getNombre());
    }

    private int calcularAtaqueTotal(Pokemon atacante, Pokemon defensor, boolean usoHabilidad) {
        int ataqueTotal = atacante.getAtaque();

        // Ejemplo de cálculo de ventaja por tipo
        if (atacante.getTipo().equals("Fuego") && defensor.getTipo().equals("Planta")) {
            ataqueTotal += 20;
        } else if (atacante.getTipo().equals("Planta") && defensor.getTipo().equals("Agua")) {
            ataqueTotal += 20;
        } else if (atacante.getTipo().equals("Agua") && defensor.getTipo().equals("Fuego")) {
            ataqueTotal += 20;
        } else if (atacante.getTipo().equals("Eléctrico") && defensor.getTipo().equals("Agua")) {
            ataqueTotal += 20;
        }

        // Debilidad
        if (atacante.getTipo().equals("Fuego") && defensor.getTipo().equals("Agua")) {
            ataqueTotal -= 10;
        } else if (atacante.getTipo().equals("Agua") && defensor.getTipo().equals("Planta")) {
            ataqueTotal -= 10;
        } else if (atacante.getTipo().equals("Planta") && defensor.getTipo().equals("Fuego")) {
            ataqueTotal -= 10;
        }

        // Aplicar defensa
        ataqueTotal -= defensor.getDefensa();

        // Aplicar habilidad
        if (usoHabilidad) {
            if (atacante.usarHabilidad()) {
                if (atacante.getHabilidad().getEfecto().equals("ataque")) {
                    ataqueTotal += atacante.getHabilidad().getValorEfecto();
                } else if (atacante.getHabilidad().getEfecto().equals("defensa")) {
                    ataqueTotal -= atacante.getHabilidad().getValorEfecto();
                }
            }
        }

        return ataqueTotal;
    }
}
