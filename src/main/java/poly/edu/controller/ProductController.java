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
        model.addAttribute("statusText", product.isAvailable() ? "Còn bán" : "Ngừng bán");
        model.addAttribute("subtotal", product.getSubtotal());
        model.addAttribute("error", validate(product));
        return "product-result";
    }

    private String validate(Product product) {
        if (product.getName() == null || product.getName().isBlank()) {
            return "Tên sản phẩm không được để trống.";
        }
        if (product.getPrice() <= 0) {
            return "Giá sản phẩm phải lớn hơn 0.";
        }
        return null;
    }
}
