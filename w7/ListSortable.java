import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ListSortable<E> {
    private List<E> list;

    public ListSortable() {
        this.list = new ArrayList<>();
    }

    public void add(E element) {
        list.add(element);
    }

    public void print() {
        List<E> sortedList = new ArrayList<>(list);
        Collections.sort(sortedList, new Comparator<E>() {
            @Override
            public int compare(E o1, E o2) {
                String title1 = "";
                String title2 = "";

                if (o1 instanceof KLTN) {
                    title1 = ((KLTN<?, ?>) o1).getThesisTitle();
                }
                if (o2 instanceof KLTN) {
                    title2 = ((KLTN<?, ?>) o2).getThesisTitle();
                }

                if (title1.isEmpty() && title2.isEmpty()) {
                    return 0;
                }
                if (title1.isEmpty()) {
                    return 1;
                }
                if (title2.isEmpty()) {
                    return -1;
                }

                char firstChar1 = title1.trim().charAt(0);
                char firstChar2 = title2.trim().charAt(0);

                return Character.compare(Character.toLowerCase(firstChar1), Character.toLowerCase(firstChar2));
            }
        });

        for (E element : sortedList) {
            System.out.println(element);
        }
    }
}

