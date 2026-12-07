package DPCommand;

import java.util.ArrayDeque;
import java.util.Deque;

public class Main {
    public static void main(String[] args) {
        Bouton b = new Bouton();

        Lampe l = new Lampe();

        Garage g = new Garage();

        AllumerLampe al = new AllumerLampe(l);
        EteindreLampe el = new EteindreLampe(l);
        OuvrirGarage og = new OuvrirGarage(g);

        /* b.setCommand(al);
        b.appuyer();
        b.annuler();

        b.setCommand(og);
        b.appuyer();
        b.annuler();
        b.refaire();
        b.annuler(); */

        b.setCommand(al);
        b.appuyer();  // Lampe allumée
        b.setCommand(og);
        b.appuyer();  // Garage ouvert
        b.annuler();   // Garage fermé
        b.annuler();   // Lampe éteinte
        b.annuler();   // rien (pile vide)
        b.refaire();   // Lampe allumée
        b.refaire();   // Garage ouvert
    }
}


//Command
interface Command {
    public void execute();
    public void undo();
}

// ConcreteCommand
class AllumerLampe implements Command {
    private Lampe lampe;

    AllumerLampe(Lampe l) {
        this.lampe = l;
    }

    public void execute() {
        this.lampe.allumer();
    }

    public void undo() {
        this.lampe.eteindre();
    }
}

// ConcreteCommand
class EteindreLampe implements Command {
    private Lampe lampe;

    EteindreLampe(Lampe l) {
        this.lampe = l;
    }

    public void execute() {
        this.lampe.eteindre();
    }

    public void undo() {
        this.lampe.allumer();
    }
}

//ConcreteCommand
class OuvrirGarage implements Command {
    private Garage garage;

    OuvrirGarage(Garage g) {
        this.garage = g;
    }

    public void execute() {
        this.garage.ouvrir();
    }

    public void undo() {
        this.garage.fermer();
    }
}

//ConcreteCommand
class FermerGarage implements Command {
    private Garage garage;

    FermerGarage(Garage g) {
        this.garage = g;
    }

    public void execute() {
        this.garage.fermer();
    }

    public void undo() {
        this.garage.ouvrir();
    }
}

// Receiver
class Lampe {
    public void allumer() {
        System.out.println("Lampe allumée");
    }

    public void eteindre() {
        System.out.println("Lampe éteinte");
    }
}

// Receiver
class Garage {
    public void ouvrir() {
        System.out.println("Garage ouvert");
    }

    public void fermer() {
        System.out.println("Garage fermé");
    }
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
        historique.push(this.cmd);
        aRefaire.clear(); // Une ouvelle action invalide le redo
    }

    public void annuler() {
        if (this.historique.isEmpty()) return;
        Command c = historique.pop();
        c.undo();
        aRefaire.push(c);
    }

    public void refaire() {
        if (this.aRefaire.isEmpty()) return;
        Command c = aRefaire.pop();
        c.execute();
        historique.push(c);
    }
}