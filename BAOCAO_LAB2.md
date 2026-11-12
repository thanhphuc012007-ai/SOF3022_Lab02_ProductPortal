# BÁO CÁO LAB 2 - SOF3022: XÂY DỰNG CONTROLLER VÀ XỬ LÝ REQUEST

**Học phần:** SOF3022 - Spring Boot MVC
**Dự án:** SOF3022_ProductPortal (Hệ thống Quản lý Sản phẩm)
**Học kỳ:** Summer 2026

---

## Tổng quan

Toàn bộ bài Lab 2 được tích hợp vào dự án `SOF3022_ProductPortal` hiện có (không tách project riêng), dùng chung model `Product`, `Category` và service dữ liệu mẫu `ProductCatalog`.

Cấu trúc bổ sung:

```
src/main/java/poly/edu
├── model
│   ├── Product.java
│   └── Category.java
├── service
│   └── ProductCatalog.java
└── controller
    ├── RequestDemoController.java   (Bài 1)
    ├── SearchController.java        (Bài 2)
    ├── ProductController.java       (Bài 3)
    ├── DashboardController.java     (Bài 4)
    └── NavigationController.java    (Bài 5)
```

---

## BÀI 1: BỘ ĐIỀU HƯỚNG REQUEST

**Controller:** `RequestDemoController` (`/request-demo`)

| Thao tác | Phương thức | URL / Controller method |
| :--- | :--- | :--- |
| Mở danh sách sản phẩm | GET | `/request-demo/products` → `listProducts()` |
| Thêm sản phẩm | POST | `/request-demo/products` → `addProduct()` |
| Tìm kiếm sản phẩm | GET | `/request-demo/search` → `searchProduct()` |
| Tham số trên URL | GET | `/request-demo/products/{id}` → `productDetail(@PathVariable id)` |

Sau mỗi thao tác, `request-demo-result.html` hiển thị: loại request (GET/POST), URL đầy đủ, tên phương thức Controller và tham số đi kèm.

---

## BÀI 2: XỬ LÝ DỮ LIỆU TÌM KIẾM SẢN PHẨM

**Controller:** `SearchController`

- `GET /search`: hiển thị form tìm kiếm.
- `GET /search/{categoryId}`:
  - `@PathVariable String categoryId` — mã loại sản phẩm trên URL.
  - `@RequestParam(required = false) String keyword` — từ khóa.
  - `@RequestParam Optional<Integer> page`, `@RequestParam Optional<Integer> size` — tham số không bắt buộc.
  - Mặc định: `page = page.orElse(0)`, `size = size.orElse(5)`.

Thông báo hiển thị dạng:
> Đang tìm sản phẩm thuộc loại **Điện tử**, từ khóa **laptop**, trang **0**, kích thước trang **5**.

Ngoài ra trang còn lọc và hiển thị danh sách sản phẩm phù hợp từ `ProductCatalog`.

---

## BÀI 3: NHẬP SẢN PHẨM BẰNG FORM VÀ `@ModelAttribute`

**Controller:** `ProductController`

- `GET /product/create`: trả form nhập sản phẩm (`product-form.html`).
- `POST /product/create`: nhận toàn bộ form thành object `Product` bằng `@ModelAttribute`.

Class `Product` gồm: `id`, `name`, `price`, `quantity`, `categoryId`, `available`.

Sau khi submit, `product-result.html` hiển thị: mã, tên, giá, số lượng, mã loại, trạng thái ("Còn bán"/"Ngừng bán") và **thành tiền tạm tính = price × quantity**.

Kiểm tra dữ liệu (không dùng validation annotation):
- Tên sản phẩm rỗng → thông báo "Tên sản phẩm không được để trống."
- Giá sản phẩm `<= 0` → thông báo "Giá sản phẩm phải lớn hơn 0."

Thông báo lỗi được đưa vào `Model` với attribute `error`.

---

## BÀI 4: DASHBOARD VÀ CHIA SẺ DỮ LIỆU VỚI VIEW

**Controller:** `DashboardController` (`GET /product/dashboard`)

Dữ liệu truyền sang View:
- `welcome`: thông báo chào mừng — truyền bằng **Model**.
- `featuredProduct`: sản phẩm nổi bật trong ngày — truyền bằng **Model**.
- `products`: danh sách 5 sản phẩm mẫu — chia sẻ bằng **`@ModelAttribute`**.
- `categories`: danh sách 4 loại sản phẩm mẫu — chia sẻ bằng **`@ModelAttribute`**.
- `totalProducts`: tổng số sản phẩm.
- `totalInventoryValue`: tổng giá trị tồn kho tạm tính (Σ price × quantity).

View `product-dashboard.html` hiển thị: khu vực chào mừng, sản phẩm nổi bật, bảng sản phẩm, danh sách loại, tổng số sản phẩm và tổng giá trị tồn kho.

---

## BÀI 5: VIEW, FORWARD, REDIRECT VÀ `@ResponseBody`

**Controller:** `NavigationController` (`/navigation`)

| Tình huống | Route | Cơ chế |
| :--- | :--- | :--- |
| Mở trang thông báo thành công | `GET /navigation/success` | Trả View thường + `message` qua Model |
| URL trung gian | `GET /navigation/intermediate` | `forward:/navigation/success` |
| Thêm sản phẩm thành công | `POST /navigation/add` | `redirect:/navigation/list` |
| Kiểm tra trạng thái | `GET /navigation/status` | `@ResponseBody` trả chuỗi |

### Bảng so sánh

| Tiêu chí | View thường | forward | redirect | @ResponseBody |
| :--- | :--- | :--- | :--- | :--- |
| URL trên trình duyệt | Giữ nguyên | Giữ nguyên URL ban đầu | Đổi sang URL đích | Giữ nguyên |
| Số request | 1 | 1 (chuyển tiếp phía server) | 2 (browser gọi lại) | 1 |
| Dữ liệu Model | Giữ nguyên | Giữ nguyên | Mất, cần flash attribute | Không dùng Model/View |
| View được render | Có | Có (View của URL đích) | Có (View của request mới) | Không, trả dữ liệu thô |
| Trường hợp dùng | Hiển thị trang | Chia sẻ xử lý nội bộ | Tránh submit lại form (PRG) | API trả chuỗi/JSON/XML |

Trang so sánh trực quan: `http://localhost:8080/navigation/compare`

---

## Danh sách URL kiểm thử

| URL | Mô tả |
| :--- | :--- |
| `/home/index` | Trang chủ (Lab 1, giữ nguyên) |
| `/request-demo` | Bài 1 - bộ điều hướng request |
| `/search` | Bài 2 - form tìm kiếm |
| `/search/1?keyword=laptop&page=0&size=5` | Bài 2 - kết quả tìm kiếm |
| `/product/create` | Bài 3 - form nhập sản phẩm |
| `/product/dashboard` | Bài 4 - dashboard sản phẩm |
| `/navigation` | Bài 5 - trang điều hướng |
| `/navigation/intermediate` | Bài 5 - forward |
| `/navigation/status` | Bài 5 - @ResponseBody |
| `/navigation/compare` | Bài 5 - bảng so sánh |
