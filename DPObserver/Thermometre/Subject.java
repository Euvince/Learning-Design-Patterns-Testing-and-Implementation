package DPObserver.Thermometre;

public interface Subject<V> {
    public void attach(Observer<V> o);
    public void detach(Observer<V> o);
    public boolean isAttached(Observer<V> o);

    public V getValue();
    public void setValue(V value);
}
