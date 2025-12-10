import java.util.ArrayList;
import java.util.List;

public class SimpleStorage<T> {
    private List<T> elements;

    // Конструктор
    public SimpleStorage() {
        this.elements = new ArrayList<>();
    }

    // Метод для додавання елемента
    public void add(T item) {
        elements.add(item);
    }

    // Метод для отримання елемента за індексом
    public T get(int index) {
        if (index >= 0 && index < elements.size()) {
            return elements.get(index);
        }
        throw new IndexOutOfBoundsException("Index out of range");
    }

    // Метод для виведення вмісту списку
    public void printStorage() {
        System.out.println("Storage contains: " + elements);
    }
}