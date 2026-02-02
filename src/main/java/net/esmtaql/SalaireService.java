package net.esmtaql;

public class SalaireService {

    public double calculerParts(boolean marie, int enfants) {
        double parts = marie ? 2.0 : 1.5;
        parts += (enfants * 0.5);
        return Math.min(parts, 5.0);
    }

    public double calculerAbattement(double salaireBrut) {
        double abattement = salaireBrut * 0.30;
        return Math.min(abattement, 300000.0);
    }

    public double calculerSalaireNet(double salaireBrut, boolean marie, int enfants) {
        if (salaireBrut < 60000 || salaireBrut > 3000000) {
            throw new IllegalArgumentException("Salaire hors limites");
        }

        double abattement = calculerAbattement(salaireBrut);
        double parts = calculerParts(marie, enfants);

        //impot
        double impot = (salaireBrut - abattement) / parts;

        //net
        return salaireBrut - impot;
    }
}