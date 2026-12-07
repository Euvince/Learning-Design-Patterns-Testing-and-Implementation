package DPObserver.Thermometre;

public interface Observer<V> {
    public void update(Subject<V> s);
}
