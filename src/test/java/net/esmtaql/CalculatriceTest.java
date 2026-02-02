package net.esmtaql;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.time.Duration;
import java.time.Instant;

class CalculatriceTest {

    private Calculatrice calculatrice;
    private static Instant debutSession;


    @BeforeAll
    public static void initAll() {
        debutSession = Instant.now();
        System.out.println("--- Démarrage de la session de tests unitaires ---");
    }

    @AfterAll
    public static void tearDownAll() {
        Instant finSession = Instant.now();
        long dureeTotale = Duration.between(debutSession, finSession).toMillis();
        System.out.println("--- Fin de la session ---");
        System.out.println("Temps de traitement total : " + dureeTotale + " ms");
    }

    @BeforeEach
    public void setUp() {
        calculatrice = new Calculatrice();
    }

    @AfterEach
    public void tearDown() {
        calculatrice = null;
    }

    @Test
    @DisplayName("Test de l'addition")
    public void addTest() {
        int actualResult = calculatrice.add(10, 20);
        assertEquals(30, actualResult, "10 + 20 devrait faire 30");
    }

    @Test
    @DisplayName("Test de la soustraction")
    public void soustraireTest() {
        assertEquals(15, calculatrice.soustraire(20, 5));
    }

    @Test
    @DisplayName("Test de la multiplication")
    public void multiplierTest() {
        assertEquals(50, calculatrice.multiplier(10, 5));
    }

    @Test
    @DisplayName("Test de la division")
    public void diviserTest() {
        assertEquals(4, calculatrice.diviser(20, 5));
    }

    @Test
    @DisplayName("Test de l'exception de division par zéro")
    public void diviserParZeroTest() {
        assertThrows(ArithmeticException.class, () -> {
            calculatrice.diviser(10, 0);
        });
    }
}