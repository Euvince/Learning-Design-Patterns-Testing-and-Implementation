package DPBuilder;

public class Main {
    public static void main(String[] args) {
        Pizza p = new Pizza.Builder()
            .taille("grande")
            .pate("fine")
            .fromage()
            .build();

        System.out.println(p.toString());

        Utilisateur u1 = new Utilisateur.Builder()
                .name("Euvince")
                .age(22)
                .email("contact.contact")
                .telephone("020202")
                .build();

        Utilisateur u2 = new Utilisateur.Builder()
                .name("Awa")
                .email("awa@mail.fr")
                .build();

        System.out.println(u1.toString());
        System.out.println(u2.toString());
    }
}


class Pizza {

    private final String taille;
    private final String pate;
    private final boolean fromage;
    private final boolean jambon;

    private Pizza(Builder b) {
        this.taille = b.taille;
        this.pate = b.pate;
        this.fromage = b.fromage;
        this.jambon = b.jambon;
    }

    public String toString() {
        return taille + ", pâte " + pate + ", fromage=" + fromage + ", jambon=" + jambon;
    }

    public static class Builder {
        private String taille = "moyenne"; // valeurs par défaut
        private String pate = "classique";
        private boolean fromage = false;
        private boolean jambon = false;

        public Builder taille(String t) { this.taille = t; return this; }
        public Builder pate(String p) { this.pate = p; return this; }
        public Builder fromage() { this.fromage = true; return this; }
        public Builder jambon() { this.jambon = true; return this; }

        public Pizza build() { return new Pizza(this); }
    }
}

class Pizzaiolo {
    Pizza margherita() { return new Pizza.Builder().fromage().build(); }
    Pizza reine()      { return new Pizza.Builder().fromage().jambon().build(); }
}

//-------------------------------------------------------------------------------------------------------------------------------------

class Utilisateur {
    private final String name;
    private final Integer age;
    private final String email;
    private final String telephone;

    private Utilisateur(Builder b) {
        this.name = b.name;
        this.age = b.age;
        this.email = b.email;
        this.telephone = b.telephone;
    }

    public String toString() {
        String s = "Nom : " + this.name + ", email : " + this.email;
        if (this.age != null) s += ", âge : " + this.age;
        if (this.telephone != null) s += ", tél : " + this.telephone;
        return s;
    }

    public static class Builder {
        private String name;                 // obligatoire
        private String email;                // obligatoire
        private Integer age = null;          // optionnel
        private String telephone = null;     // optionnel

        public Builder name(String n) { this.name = n; return this; }
        public Builder age(int a) { this.age = a; return this; }
        public Builder email(String e) { this.email = e; return this; }
        public Builder telephone(String t) { this.telephone = t; return this; }

        public Utilisateur build() {
            if (this.name == null | this.email == null) throw new IllegalStateException("Le nom ou l'email est absent");
            return new Utilisateur(this);
        }
    }
}