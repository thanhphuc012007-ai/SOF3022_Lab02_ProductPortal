package poly.edu.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import poly.edu.model.Product;
import poly.edu.service.ProductCatalog;

@Controller
@RequestMapping("/search")
public class SearchController {

    private final ProductCatalog productCatalog;

    public SearchController(ProductCatalog productCatalog) {
        this.productCatalog = productCatalog;
    }

    @GetMapping({"", "/"})
    public String searchForm(Model model) {
        model.addAttribute("categories", productCatalog.getCategories());
        model.addAttribute("result", false);
        return "search";
    }

    @GetMapping("/{categoryId}")
    public String search(@PathVariable("categoryId") String categoryId,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "page") Optional<Integer> page,
            @RequestParam(name = "size") Optional<Integer> size,
            Model model) {

        int currentPage = page.orElse(0);
        int pageSize = size.orElse(5);
        String searchKeyword = keyword == null ? "" : keyword.trim();

        List<Product> matchedProducts = productCatalog.getProducts().stream()
                .filter(product -> product.getCategoryId().equalsIgnoreCase(categoryId))
                .filter(product -> searchKeyword.isEmpty()
                        || product.getName().toLowerCase().contains(searchKeyword.toLowerCase()))
                .toList();

        String categoryName = productCatalog.getCategoryName(categoryId);
        String displayKeyword = searchKeyword.isEmpty() ? "(không có)" : searchKeyword;

        model.addAttribute("categories", productCatalog.getCategories());
        model.addAttribute("result", true);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("categoryName", categoryName);
        model.addAttribute("keyword", searchKeyword);
        model.addAttribute("page", currentPage);
        model.addAttribute("size", pageSize);
        model.addAttribute("matchedProducts", matchedProducts);
        model.addAttribute("searchMessage", String.format(
                "Đang tìm sản phẩm thuộc loại %s, từ khóa %s, trang %d, kích thước trang %d",
                categoryName, displayKeyword, currentPage, pageSize));
        return "search";
    }
}
