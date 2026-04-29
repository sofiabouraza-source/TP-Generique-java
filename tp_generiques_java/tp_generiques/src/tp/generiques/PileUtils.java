package tp.generiques;

public class PileUtils {

    public static <T> Pile<T> inverser(Pile<T> source) {
        Pile<T> copie = new Pile<>();
        Pile<T> temp = new Pile<>();

        while (!source.estVide()) {
            temp.empiler(source.depiler());
        }

        while (!temp.estVide()) {
            T element = temp.depiler();
            source.empiler(element);
            copie.empiler(element);
        }

        return copie;
    }
}
