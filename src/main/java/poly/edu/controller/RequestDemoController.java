package poly.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;

@Controller
@RequestMapping("/request-demo")
public class RequestDemoController {

    @GetMapping({"", "/"})
    public String index() {
        return "request-demo";
    }

    @GetMapping("/products")
    public String listProducts(HttpServletRequest request, Model model) {
        addRequestInfo(request, model,
                "GET",
                "RequestDemoController.listProducts",
                "Mở trang danh sách sản phẩm");
        return "request-demo-result";
    }

    @PostMapping("/products")
    public String addProduct(HttpServletRequest request,
            @RequestParam(name = "name", required = false) String name,
            Model model) {
        addRequestInfo(request, model,
                "POST",
                "RequestDemoController.addProduct",
                "Gửi yêu cầu thêm sản phẩm");
        model.addAttribute("paramInfo", "Tên sản phẩm gửi lên: "
                + (name == null || name.isBlank() ? "(không có)" : name));
        return "request-demo-result";
    }

    @GetMapping("/search")
    public String searchProduct(HttpServletRequest request,
            @RequestParam(name = "keyword", required = false) String keyword,
            Model model) {
        addRequestInfo(request, model,
                "GET",
                "RequestDemoController.searchProduct",
                "Gửi yêu cầu tìm kiếm sản phẩm");
        model.addAttribute("paramInfo", "Từ khóa: "
                + (keyword == null || keyword.isBlank() ? "(không có)" : keyword));
        return "request-demo-result";
    }

    @GetMapping("/products/{id}")
    public String productDetail(HttpServletRequest request,
            @PathVariable("id") String id,
            Model model) {
        addRequestInfo(request, model,
                "GET",
                "RequestDemoController.productDetail",
                "Gửi yêu cầu có kèm tham số trên URL");
        model.addAttribute("paramInfo", "Mã sản phẩm trên URL: " + id);
        return "request-demo-result";
    }

    private void addRequestInfo(HttpServletRequest request, Model model,
            String method, String controllerMethod, String action) {

        String url = request.getRequestURL().toString();
        if (request.getQueryString() != null) {
            url += "?" + request.getQueryString();
        }

        model.addAttribute("requestMethod", method);
        model.addAttribute("requestUrl", url);
        model.addAttribute("controllerMethod", controllerMethod);
        model.addAttribute("action", action);
    }
}
