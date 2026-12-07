package DPObserver.Counter;


//Rôle Principal -> Propager les changements d'états d'un objet vers d'autres objets

// Implémentons un counter qui change de valeur et se met à jour -> Il devra notifier son changement à tous ses observateurs

public class Main {
    public static void main(String[] args) {
        Counter c = new Counter();
        Display d1 = new Display();
        Display d2 = new Display();
        c.attach(d1);
        c.attach(d2);

        c.setValue(100);
        System.out.println(d1.getLabel());

        c.setValue(500);
        System.out.println(d1.getLabel());

        c.setValue(536000);
        System.out.println(d2.getLabel());
    }
} 
