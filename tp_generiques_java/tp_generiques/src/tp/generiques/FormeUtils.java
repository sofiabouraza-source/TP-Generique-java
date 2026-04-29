package tp.generiques;

import java.util.List;

public class FormeUtils {

    public static void afficherSurfaces(List<?> formes) {
        for (Object f : formes) {
            if (f instanceof Forme) {
                System.out.println("Surface : " + ((Forme) f).surface());
            }
        }
    }

    public static double sommerSurfaces(List<? extends Forme> formes) {
        double total = 0;
        for (Forme f : formes) {
            total += f.surface();
        }
        return total;
    }

    public static void remplirCercles(List<? super Cercle> destination, int n) {
        for (int i = 0; i < n; i++) {
            destination.add(new Cercle(1.0));
        }
    }

    public static <T extends Forme> void copier(List<? extends T> source, List<? super T> destination) {
        for (T element : source) {
            destination.add(element);
        }
        // Si on essaie d'ajouter dans source ici, le compilateur refuse
        // car source est en "extends" (lecture seule)
    }
}
