package DPObserver.Counter;

public class Display implements Observer<Integer> {
    private String label;

    public String getLabel() {
        return this.label;
    }

    public void update(Subject<Integer> s) {
        this.label = "Valeur : " + s.getValue();
    }
}