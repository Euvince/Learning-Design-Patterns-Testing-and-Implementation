package DPObserver.Thermometre;

public class Alarmeur implements Observer<Double> {
    public void update(Subject<Double> s) {
        Double subjectValue = s.getValue();
        if (subjectValue > 30) System.out.println("ALERTE : " + s.getValue());
    }
}
