package DP;

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        Compteur c = new Compteur();
        Bouton b = new Bouton();
        Incrementer icr = new Incrementer(c);
        Decrementer dcr = new Decrementer(c);

        b.setCommand(new Incrementer(c));
        b.appuyer();
        b.setCommand(new Incrementer(c));
        b.appuyer();
        b.annuler();
        b.annuler();
        System.out.println(c.getValeur());
    }
}


// Command
interface Command {
    public void execute();
    public void undo();
}

// ConcreteCommand et Caretaker
class Incrementer implements Command {
    private Compteur compteur;
    private Compteur.Memento sauvegarde;

    Incrementer(Compteur c) { this.compteur = c; }

    public void execute() {
        this.sauvegarde = this.compteur.sauvegarder();
        this.compteur.incrementer();
    }

    public void undo() {
        this.compteur.restaurer(this.sauvegarde);
    }
}

// ConcreteCommand et Caretaker
class Decrementer implements Command {
    private Compteur compteur;
    private Compteur.Memento sauvegarde;

    Decrementer(Compteur c) { this.compteur = c; }

    public void execute() {
        this.sauvegarde = this.compteur.sauvegarder();
        this.compteur.decrementer();
    }

    public void undo() {
        this.compteur.restaurer(this.sauvegarde);
    }
}

// Receiver et Originator
class Compteur {
    private int valeur = 0;

    public int getValeur() { return this.valeur; }

    public void incrementer() { this.valeur++; }

    public void decrementer() { this.valeur--; }

    public Compteur.Memento sauvegarder() { return new Memento(this.valeur); }

    public void restaurer(Compteur.Memento m) { this.valeur = m.valeur; }

    // Memento
    public static class Memento {
        private final int valeur;

        private Memento(int v) { this.valeur = v; }
    }
}

// Invoker
class Bouton {
    private Command cmd;
    private Deque<Command> historique = new ArrayDeque<>();
    private Deque<Command> aRefaire = new ArrayDeque<>();

    public void setCommand(Command c) {
        this.cmd = c;
    }

    public void appuyer() {
        if (this.cmd == null) return;
        this.cmd.execute();
        this.historique.push(this.cmd);
        this.aRefaire.clear();
    }

    public void annuler() {
        if (this.historique.isEmpty()) return;
        Command c = historique.pop();
        c.undo();
        this.aRefaire.push(c);
    }

    public void refaire() {
        if (this.aRefaire.isEmpty()) return;
        Command c = aRefaire.pop();
        c.execute();
        this.historique.push(c);
    }
}