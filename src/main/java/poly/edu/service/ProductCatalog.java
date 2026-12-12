package poly.edu.service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.springframework.stereotype.Service;

import poly.edu.model.Category;
import poly.edu.model.Product;

@Service
public class ProductCatalog {

    private static final List<Category> CATEGORIES = List.of(
            new Category("1", "Điện tử"),
            new Category("2", "Gia dụng"),
            new Category("3", "Thời trang"),
            new Category("4", "Sách & Văn phòng phẩm"));

    private static final List<Product> PRODUCTS = List.of(
            new Product("P01", "Laptop Dell Inspiron 15", 18500000, 12, "1", true),
            new Product("P02", "Tai nghe Bluetooth Sony", 2450000, 30, "1", true),
            new Product("P03", "Nồi cơm điện Toshiba", 1590000, 20, "2", true),
            new Product("P04", "Áo sơ mi nam cotton", 450000, 50, "3", true),
            new Product("P05", "Sách Lập trình Spring Boot", 320000, 40, "4", false));

    public List<Product> getProducts() {
        return PRODUCTS;
    }

    public List<Category> getCategories() {
        return CATEGORIES;
    }

    public Optional<Product> findById(String id) {
        return PRODUCTS.stream()
                .filter(product -> product.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public Optional<Category> findCategory(String id) {
        return CATEGORIES.stream()
                .filter(category -> category.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    public String getCategoryName(String categoryId) {
        return findCategory(categoryId)
                .map(Category::getName)
                .orElse("Không xác định");
    }

    public List<Product> search(String categoryId, String keyword) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);

        return PRODUCTS.stream()
                .filter(product -> product.getCategoryId().equalsIgnoreCase(categoryId))
                .filter(product -> normalizedKeyword.isEmpty()
                        || product.getName().toLowerCase(Locale.ROOT).contains(normalizedKeyword))
                .toList();
    }

    public Product getFeaturedProduct() {
        return PRODUCTS.stream()
                .filter(Product::isAvailable)
                .max((first, second) -> Double.compare(first.getPrice(), second.getPrice()))
                .orElse(PRODUCTS.get(0));
    }

    public double getTotalInventoryValue() {
        return PRODUCTS.stream()
                .mapToDouble(Product::getSubtotal)
                .sum();
    }
}
