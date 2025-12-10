import java.util.Objects;

public class Product implements Comparable<Product> {
    private String article; // артикул товара
    private String name;    // название товара
    private double price;   // цена товара

    // Конструктор
    public Product(String article, String name, double price) {
        this.article = article;
        this.name = name;
        this.price = price;
    }

    // Геттеры и сеттеры
    public String getArticle() {
        return article;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setArticle(String article) {
        this.article = article;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Переопределение toString() для вывода информации о товаре
    @Override
    public String toString() {
        return "Product{article='" + article + "', name='" + name + "', price=" + price + "}";
    }

    // Переопределение equals() и hashCode() для корректной работы с HashSet
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return article.equals(product.article); // Сравниваем по артикулу
    }

    @Override
    public int hashCode() {
        return Objects.hash(article); // Используем только article для hashCode
    }

    // Реализация метода compareTo для сортировки по имени
    @Override
    public int compareTo(Product other) {
        return this.name.compareTo(other.name); // Сортируем по имени в алфавитном порядке
    }
}