package DPMemento;

import java.util.ArrayDeque;
import java.util.Deque;

public class Main{
    public static void main(String[] args) {
        Editeur e = new Editeur();
        HistoriqueEditeur he = new HistoriqueEditeur();

        he.ajouter(e.sauvegarder()); // Texte vide
        e.ecrire("Hello World ");
        he.ajouter(e.sauvegarder());
        e.ecrire("Je n'aime pas les gens");
        he.ajouter(e.sauvegarder());
        // System.out.println(e.getTexte());
        e.restaurer(he.retirer());
        e.restaurer(he.retirer());
        // e.restaurer(h.retirer());
        // System.out.println(e.getTexte());

        Compteur c = new Compteur();
        HistoriqueCompteur hc = new HistoriqueCompteur();

        System.out.println(c.getValeur());
        hc.ajouter(c.sauvegarder());
        c.incrementer();
        hc.ajouter(c.sauvegarder());
        System.out.println(c.getValeur());
        c.incrementer();
        c.incrementer();
        c.incrementer();
        hc.ajouter(c.sauvegarder());
        System.out.println(c.getValeur());
        // Memento m = hc.retirer();
        c.restaurer(hc.retirer());
        c.restaurer(hc.retirer());
        c.restaurer(hc.retirer());
        System.out.println(c.getValeur());
        /* if (m != null) {
            c.restaurer(m);
            c.restaurer(m);
            c.restaurer(m);
            System.out.println(c.getValeur());
        } */
    }
}

// Originator -> Crée un Memento (sauvegarder) de son état et se restaure depuis un Memento
class Editeur {
    private String texte = "";

    public String getTexte() { return this.texte; }

    public void ecrire(String s) { this.texte += s; }

    public Memento sauvegarder() { return new Memento(this.texte); }

    public void restaurer(Memento m) { this.texte = m.texte; }

    // Memento
    public static class Memento {
        private final String texte;

        private Memento(String t) { this.texte = t; }
    }
}


// Caretaker -> Stocke les mementos(pile) sans jamais regarder dedans
class HistoriqueEditeur {
    private final Deque<Editeur.Memento> pile = new ArrayDeque<>();

    public void ajouter(Editeur.Memento m) { this.pile.push(m); }

    public Editeur.Memento retirer() { return this.pile.isEmpty() ? null : this.pile.pop(); }
}


// Originator -> Créer un Memento(sauvegarder) de son état et se restaure depuis un Memento
class Compteur {
    private Integer valeur = 0;

    public Integer getValeur() { return this.valeur; }

    public void incrementer() { this.valeur++; }

    public Compteur.Memento sauvegarder() { return new Memento(this.valeur); }

    public void restaurer(Compteur.Memento m) { this.valeur = m.valeur; }

    // Memento
    public static class Memento {
        private final Integer valeur;

        private Memento(Integer v) { this.valeur = v; }
    }
}


// Caretaker -> Stocke les mementos avec un pile sans jamais regarder dedans
class HistoriqueCompteur {
    private final Deque<Compteur.Memento> pile = new ArrayDeque<>();

    public void ajouter(Compteur.Memento m) { this.pile.push(m); }

    public Compteur.Memento retirer() { return this.pile.isEmpty() ? null : this.pile.pop(); }
}