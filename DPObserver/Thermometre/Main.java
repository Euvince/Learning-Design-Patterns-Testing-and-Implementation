package DPObserver.Thermometre;


public class Main {
    public static void main(String[] args) {
        Thermometre t = new Thermometre();

        Afficheur aff1 = new Afficheur();
        Alarmeur al1 = new Alarmeur();
        t.attach(aff1);
        t.attach(al1);
        t.setValue(20.0);
        t.setValue(100.0);

        t.detach(al1);
        t.setValue(40.0);
    }
}