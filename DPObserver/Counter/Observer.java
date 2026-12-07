package DPObserver.Counter;

public interface Observer<V> {
    public void update(Subject<V> s);
}
