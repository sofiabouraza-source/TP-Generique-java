package tp.generiques;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MainFormes {

    public static void main(String[] args) {

        List<Cercle> cercles = Arrays.asList(new Cercle(2.0), new Cercle(3.0));
        List<Rectangle> rectangles = Arrays.asList(new Rectangle(4.0, 5.0), new Rectangle(2.0, 3.0));

        System.out.println("-- Surfaces des cercles --");
        FormeUtils.afficherSurfaces(cercles);

        System.out.println("-- Surfaces des rectangles --");
        FormeUtils.afficherSurfaces(rectangles);

        System.out.println("Somme cercles : " + FormeUtils.sommerSurfaces(cercles));
        System.out.println("Somme rectangles : " + FormeUtils.sommerSurfaces(rectangles));

        List<Forme> destination = new ArrayList<>();
        FormeUtils.remplirCercles(destination, 3);
        System.out.println("Nb formes après remplirCercles : " + destination.size());

        List<Cercle> source = new ArrayList<>(cercles);
        List<Forme> cible = new ArrayList<>();
        FormeUtils.copier(source, cible);
        System.out.println("Nb formes après copie : " + cible.size());
    }
}
