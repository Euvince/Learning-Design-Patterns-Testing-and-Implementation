package DPObserver.Counter;

import java.util.HashSet;
import java.util.Set;

public class Counter implements Subject<Integer> {
    private Integer value = 0;
    private final Set<Observer<Integer>> observers = new HashSet();

    public void attach(Observer<Integer> o) {
        this.observers.add(o);
    }

    public void detach(Observer<Integer> o) {
        this.observers.remove(o);
    }

    public Integer getValue() {
        return this.value;
    }

    public void setValue(Integer v) {
        this.value = v;
        this.notifyObservers();
    }

    public boolean isAttached(Observer<Integer> o) {
        return this.observers.contains(o);
    }

    public void notifyObservers() {
        for (Observer<Integer> o: this.observers) {
            o.update(this);
        }
    }
}
