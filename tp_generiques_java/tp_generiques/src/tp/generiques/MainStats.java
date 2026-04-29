package tp.generiques;

import java.util.Arrays;
import java.util.List;

public class MainStats {

    public static void main(String[] args) {

        List<Integer> notes = Arrays.asList(10, 12, 15, 8, 20);
        Stats<Integer> stats = new Stats<>(notes);

        System.out.println("Moyenne : " + stats.moyenne());
        System.out.println("Min : " + stats.min());
        System.out.println("Max : " + stats.max());
        System.out.println("Ecart-type : " + stats.ecartType());
        System.out.println("Somme : " + Stats.somme(notes));

    }
}
