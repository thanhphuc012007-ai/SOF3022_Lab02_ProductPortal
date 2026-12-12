package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import poly.edu.service.ProductCatalog;

@Controller
@RequestMapping("/navigation")
public class NavigationController {

    private final ProductCatalog productCatalog;

    public NavigationController(ProductCatalog productCatalog) {
        this.productCatalog = productCatalog;
    }

    @GetMapping({"", "/"})
    public String index() {
        return "navigation-success";
    }

    @GetMapping("/success")
    public String success(Model model) {
        model.addAttribute("message", "Thao tác sản phẩm đã thành công!");
        return "navigation-success";
    }

    @GetMapping("/intermediate")
    public String intermediate() {
        return "forward:/navigation/success";
    }

    @PostMapping("/add")
    public String add(RedirectAttributes redirectAttributes) {
        redirectAttributes.addFlashAttribute("message",
                "Đã thêm sản phẩm thành công. Bạn được chuyển về trang danh sách.");
        return "redirect:/navigation/list";
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("products", productCatalog.getProducts());
        if (!model.containsAttribute("message")) {
            model.addAttribute("message", "Danh sách sản phẩm hiện tại.");
        }
        return "navigation-list";
    }

    @GetMapping(value = "/status", produces = "text/plain;charset=UTF-8")
    @ResponseBody
    public String status() {
        return "OK - Hệ thống Product Portal đang hoạt động bình thường.";
    }

    @GetMapping("/compare")
    public String compare() {
        return "navigation-compare";
    }
}
