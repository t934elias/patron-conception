package portillon;
import java.util.ArrayList;

public abstract class AbstractModelListener {

    private ArrayList<ModelListener> listeners;

    public AbstractModelListener() {
        this.listeners = new ArrayList<>();
    }

    public void addListener(ModelListener listener) {
        listeners.add(listener);
    }
    public void removeListener(ModelListener listener) {
        listeners.remove(listener);

    }
    public void fireChange() {
        for (ModelListener listener : listeners) {
            listener.modelUpdated(this);
        }   
    }
}
