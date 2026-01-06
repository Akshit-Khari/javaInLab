import java.util.List;
import java.util.ArrayList;

// manage a library shelf that should hold books, dvds, and magazines by generics
public class ManageFixed<T> {
    private List<T> items;

    public ManageFixed() {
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

    // small smoke test
    public static void main(String[] args) {
        ManageFixed<String> shelf = new ManageFixed<>();
        shelf.addItem("Book: Java Basics");
        shelf.addItem("DVD: Inception");
        shelf.addItem("Magazine: Time");

        for (String s : shelf.getItems()) {
            System.out.println(s);
        }
    }
}
