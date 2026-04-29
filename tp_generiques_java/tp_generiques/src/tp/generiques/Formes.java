package tp.generiques;

abstract class Forme {
    abstract double surface();
}

class Cercle extends Forme {
    double rayon;

    Cercle(double r) {
        this.rayon = r;
    }

    public double surface() {
        return Math.PI * rayon * rayon;
    }
}

class Rectangle extends Forme {
    double largeur, hauteur;

    Rectangle(double l, double h) {
        largeur = l;
        hauteur = h;
    }

    public double surface() {
        return largeur * hauteur;
    }
}
