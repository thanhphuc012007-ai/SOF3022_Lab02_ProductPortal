package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import poly.edu.model.Product;
import poly.edu.service.ProductCatalog;

@Controller
@RequestMapping("/product")
public class ProductController {

    private final ProductCatalog productCatalog;

    public ProductController(ProductCatalog productCatalog) {
        this.productCatalog = productCatalog;
    }

    @GetMapping("/create")
    public String showForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", productCatalog.getCategories());
        return "product-form";
    }

    @PostMapping("/create")
    public String create(@ModelAttribute("product") Product product, Model model) {
        String error = null;

        if (product.getName() == null || product.getName().isBlank()) {
            error = "Tên sản phẩm không được để trống.";
        } else if (product.getPrice() <= 0) {
            error = "Giá sản phẩm phải lớn hơn 0.";
        }

        model.addAttribute("product", product);
        model.addAttribute("statusText", product.isAvailable() ? "Còn bán" : "Ngừng bán");
        model.addAttribute("subtotal", product.getPrice() * product.getQuantity());
        model.addAttribute("error", error);
        return "product-result";
    }
}
