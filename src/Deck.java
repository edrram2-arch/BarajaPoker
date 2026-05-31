import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {

    private List<Card> cartas;
    private List<Card> cartasEliminadas;


    public Deck() {
        cartas = new ArrayList<>();
        cartasEliminadas = new ArrayList<>();
        inicializarBaraja();
    }
    private void inicializarBaraja() {
        String[] palos = {"Tréboles", "Picas", "Corazones", "Diamantes"};
        String[] valores = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "A", "J", "Q", "K"};

        for (String palo : palos) {

            String color = (palo.equals("Corazones") || palo.equals("Diamantes")) ? "Rojo" : "Negro";

            for (String valor : valores) {
                cartas.add(new Card(palo, color, valor));
            }
        }
    }
    //mezcla
    public void shuffle() {
        Collections.shuffle(cartas);
        System.out.println("Se mezcló el Deck.");
    }


    public void head() {
        if (cartas.isEmpty()) {
            System.out.println("El deck está vacío.");
            return;
        }
        Card cartaRemovida = cartas.remove(0);
        cartasEliminadas.add(cartaRemovida);

        System.out.println(cartaRemovida);
        System.out.println("Quedan " + cartas.size());
    }

    // muestra y remueve una carta al azar
    public void pick() {
        if (cartas.isEmpty()) {
            System.out.println("El deck está vacío.");
            return;
        }
        Random random = new Random();
        int indiceAleatorio = random.nextInt(cartas.size());

        Card cartaRemovida = cartas.remove(indiceAleatorio);
        cartasEliminadas.add(cartaRemovida);

        System.out.println(cartaRemovida);
        System.out.println("Quedan " + cartas.size());
    }

    // regresa un arreglo de 5 cartas y las remueve
    public Card[] hand() {
        if (cartas.size() < 5) {
            System.out.println("No hay suficientes cartas en el deck para dar una mano.");
            return null;
        }

        Card[] mano = new Card[5];

        for (int i = 0; i < 5; i++) {
            Card cartaRemovida = cartas.remove(0);
            cartasEliminadas.add(cartaRemovida);
            mano[i] = cartaRemovida;
            System.out.println(cartaRemovida);
        }

        System.out.println("Quedan " + cartas.size());
        return mano;
    }

    public static void main(String[] args) {
        Deck miDeck = new Deck();

        System.out.println("--- EJECUTANDO SHUFFLE ---");
        miDeck.shuffle();
        System.out.println();

        System.out.println("--- EJECUTANDO HEAD ---");
        miDeck.head();
        System.out.println();

        System.out.println("--- EJECUTANDO PICK ---");
        miDeck.pick();
        System.out.println();

        System.out.println("--- EJECUTANDO HAND ---");
        miDeck.hand();
        System.out.println();
    }
}