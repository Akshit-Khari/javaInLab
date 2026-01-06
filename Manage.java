
// manage a library shelf that should hold books, dvds, and magazines by generics
import java.util.List;
import java.util.ArrayList;

public class Manage<T> {
    private List<T> items;

    public Manage() {
        items = new ArrayList<>();
    }

    public void addItem(T item) {
        items.add(item);
    }

    public void removeItem(T item) {
        items.remove(item);
    }

    public List<T> getItems() {
        return items;
    }
}
