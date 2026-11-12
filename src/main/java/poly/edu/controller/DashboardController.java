package poly.edu.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import poly.edu.model.Category;
import poly.edu.model.Product;
import poly.edu.service.ProductCatalog;

@Controller
public class DashboardController {

    private final ProductCatalog productCatalog;

    public DashboardController(ProductCatalog productCatalog) {
        this.productCatalog = productCatalog;
    }

    @ModelAttribute("products")
    public List<Product> products() {
        return productCatalog.getProducts();
    }

    @ModelAttribute("categories")
    public List<Category> categories() {
        return productCatalog.getCategories();
    }

    @GetMapping("/product/dashboard")
    public String dashboard(Model model) {
        List<Product> products = productCatalog.getProducts();
        Map<String, String> categoryNames = productCatalog.getCategories().stream()
                .collect(Collectors.toMap(Category::getId, Category::getName));

        model.addAttribute("welcome", "Chào mừng bạn đến với trang quản lý sản phẩm!");
        model.addAttribute("featuredProduct", productCatalog.getFeaturedProduct());
        model.addAttribute("categoryNames", categoryNames);
        model.addAttribute("totalProducts", products.size());
        model.addAttribute("totalInventoryValue", productCatalog.getTotalInventoryValue());
        return "product-dashboard";
    }
}
