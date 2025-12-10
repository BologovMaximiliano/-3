import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Создаем список продуктов
        List<Product> products = new ArrayList<>();
        products.add(new Product("A001", "Product1", 100.0));
        products.add(new Product("A002", "Product2", 150.0));
        products.add(new Product("A003", "Product3", 200.0));
        products.add(new Product("A001", "Product1 Duplicate", 120.0)); // Продукт с тем же article
        products.add(new Product("A004", "Product4", 180.0));

        // Сортировка продуктов по имени (используется compareTo())
        Collections.sort(products);

        // Вывод отсортированных продуктов
        System.out.println("Sorted Products:");
        for (Product product : products) {
            System.out.println(product);
        }

        // Добавление продуктов в HashSet для проверки уникальности
        Set<Product> productSet = new HashSet<>(products);
        System.out.println("\nUnique Products (HashSet):");
        for (Product product : productSet) {
            System.out.println(product);
        }
    }
}