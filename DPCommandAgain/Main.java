package DPCommandAgain;

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        Compteur c = new Compteur();
        Bouton b = new Bouton();

        Incrementer icr = new Incrementer(c);
        Decrementer dcr = new Decrementer(c);
        b.setCommand(icr);
        b.appuyer();
        b.annuler();
        b.refaire();
        // b.setCommand(dcr);
    }
}


// Command
interface Command {
    public void execute();
    public void undo();
}

// ConcreteCommand
class Incrementer implements Command {
    private Compteur compteur;

    Incrementer(Compteur c) { this.compteur = c; }

    public void execute() { this.compteur.incrementer(); }
    public void undo() { this.compteur.decrementer(); }
}

// ConcreteCommand
class Decrementer implements Command {
    private Compteur compteur;

    Decrementer(Compteur c) { this.compteur = c; }

    public void execute() { this.compteur.decrementer(); }
    public void undo() { this.compteur.incrementer(); }
}

// Receiver
class Compteur {
    public void incrementer() { System.out.println("Incrémentation du compteur"); }
    public void decrementer() { System.out.println("Décrémentation du compteur"); }
}

// Invoker
class Bouton {
    private Command cmd;
    private final Deque<Command> historique = new ArrayDeque<>();
    private final Deque<Command> aRefaire = new ArrayDeque<>();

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