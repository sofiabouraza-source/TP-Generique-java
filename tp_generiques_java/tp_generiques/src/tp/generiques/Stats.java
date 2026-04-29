package tp.generiques;

import java.util.List;

public class Stats<T extends Number> {

    private List<T> valeurs;

    public Stats(List<T> valeurs) {
        this.valeurs = valeurs;
    }

    public double moyenne() {
        double total = 0;
        for (T n : valeurs) {
            total += n.doubleValue();
        }
        return total / valeurs.size();
    }

    public T min() {
        T min = valeurs.get(0);
        for (T n : valeurs) {
            if (n.doubleValue() < min.doubleValue()) {
                min = n;
            }
        }
        return min;
    }

    public T max() {
        T max = valeurs.get(0);
        for (T n : valeurs) {
            if (n.doubleValue() > max.doubleValue()) {
                max = n;
            }
        }
        return max;
    }

    public double ecartType() {
        double moy = moyenne();
        double somme = 0;
        for (T n : valeurs) {
            double diff = n.doubleValue() - moy;
            somme += diff * diff;
        }
        return Math.sqrt(somme / valeurs.size());
    }

    public static <T extends Number> double somme(List<T> liste) {
        double total = 0;
        for (T n : liste) {
            total += n.doubleValue();
        }
        return total;
    }
}
