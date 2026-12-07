package DPObserver.Thermometre;

public class Afficheur implements Observer<Double> {
    public void update(Subject<Double> s) {
        System.out.println("Valeur actuelle du thermomètre : " + s.getValue());
    }
}
