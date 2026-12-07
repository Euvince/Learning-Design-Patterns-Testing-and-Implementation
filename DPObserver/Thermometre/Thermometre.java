package DPObserver.Thermometre;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Thermometre implements Subject<Double> {
    private Double value = 0.0;
    private Set<Observer<Double>> observers = new LinkedHashSet<>();

    public void attach(Observer<Double> o) {
        this.observers.add(o);
    }

    public void detach(Observer<Double> o) {
        this.observers.remove(o);
    }

    public boolean isAttached(Observer<Double> o) {
        return this.observers.contains(o);
    }

    public Double getValue() {
        return this.value;
    }

    public void setValue(Double v) {
        this.value = v;
        this.notifyObservers();
    }

    public void notifyObservers() {
        for (Observer<Double> o: this.observers) {
            o.update(this);
        }
    }
}
