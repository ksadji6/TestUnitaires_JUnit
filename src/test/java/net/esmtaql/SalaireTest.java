package net.esmtaql;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SalaireTest {

    @ParameterizedTest(name = "Test {index} => Brut: {0}F, Marié: {1}, Enfants: {2}")
    @CsvSource({
            "200000,   false, 0,       106666.67",
            "200000,   false, 3,       153333.33",
            "500000,   true,  3,       400000.00",
            "1000000,  true,  8,       860000.00"
    })
    void testCalculSalaireNet(double brut, boolean marie, int enfants, double attendu) {
        SalaireService service = new SalaireService();

        double abattement = service.calculerAbattement(brut);
        double parts = service.calculerParts(marie, enfants);

        double impot = (brut - abattement) / parts;
        double netCalcule = service.calculerSalaireNet(brut, marie, enfants);

        System.out.println("****************************************************");
        System.out.println("SCÉNARIO : " + (marie ? "MARIÉ" : "CÉLIBATAIRE") + " AVEC " + enfants + " ENFANT(S)");
        System.out.println("-------------------------------------------------");
        System.out.printf("  1. Salaire Brut        : %.2f F CFA%n", brut);
        System.out.printf("  2. Abattement (max 300k): %.2f F CFA%n", abattement);
        System.out.printf("  3. Nombre de parts (max 5): %.2f%n", parts);
        System.out.println("-------------------------------------------------");
        System.out.printf("  FORMULE IMPÔT : (%.2f - %.2f) / %.2f%n", brut, abattement, parts);
        System.out.printf("  4. MONTANT IMPÔT       : %.2f F CFA%n", impot);
        System.out.println("-------------------------------------------------");
        System.out.printf("  NET CALCULÉ (Brut-Impôt): %.2f F CFA%n", netCalcule);
        System.out.printf("  NET ATTENDU             : %.2f F CFA%n", attendu);

        assertEquals(attendu, netCalcule, 0.01);

        System.out.println("****************************************************\n");
    }
}