import java.util.*;

// generic class
public class WatchList<T extends Displayable> implements Displayable {

    // the purpose of this generic is to create a reusable repository for both Movie & other (Series) typed objects
    private final String name;
    private List<T> items = new ArrayList<>();

    public WatchList(String name) {
        this.name = name;
    }

    // generic method add
    public void add(T item) { items.add(item); }

    // generic method remove
    public void remove(T item) { items.remove(item); }

    // getter
    public List<T> getAll() { return items; }

    @Override
    public String getTitle(){
        return name;
    }
}
