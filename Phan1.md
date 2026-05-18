Lỗi trong khai báo của Junior dev:

@PostMapping("/products/{productId}")
public Product updateProduct(@PathVariable String productId, @RequestBody Product p) { ... } 

Lỗi 1: Sai annotation HTTP method
- Sử dụng @PostMapping thay vì @PutMapping
- POST dùng để tạo resource mới, PUT dùng để cập nhật resource đã tồn tại
- Endpoint này là cập nhật sản phẩm nên phải dùng @PutMapping

Lỗi 2: Không xử lý trường hợp ID không tồn tại
- Method trả về Product trực tiếp mà không kiểm tra productId có tồn tại hay không
- Khi productId không tồn tại, cần trả về HTTP 404 với thông báo lỗi phù hợp
- Nên sử dụng ResponseEntity để handle các status code khác nhau

Lỗi bổ sung:
- Type của productId là String thay vì Long hoặc Integer (thường dùng cho ID numeric)