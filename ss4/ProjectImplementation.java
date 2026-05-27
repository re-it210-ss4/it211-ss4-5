import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.UUID;

// 1. MovieController (Sửa lỗi trả về String)
@RestController
@RequestMapping("/api/v1")
public class MovieController {

    static class Movie {
        private String movieId; private String title;
        private String genre; private double rating;
        public Movie(String movieId, String title, String genre, double rating) {
            this.movieId = movieId; this.title = title; this.genre = genre; this.rating = rating;
        }
        // Getters & Setters
    }

    @GetMapping("/movies")
    public List<Movie> getMovies() {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("M001", "Inception", "Sci-Fi", 8.8));
        return movies; // Tự động serialize sang JSON
    }

    // 3. Bài 3: Kết hợp PathVariable và RequestParam
    @GetMapping("/movies/{movieId}")
    public Movie getDetail(@PathVariable String movieId) { return null; }

    @GetMapping("/movies/search")
    public List<Movie> filterMovies(@RequestParam String genre) { return new ArrayList<>(); }
}

// 2. OrderController (POST cho tạo mới)
@RestController
@RequestMapping("/api/v1/orders")
class OrderController {
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        order.setOrderId(UUID.randomUUID().toString());
        return order;
    }
}

// 4. ProductController (PUT và DELETE chuẩn mực)
@RestController
@RequestMapping("/api/v1/products")
class ProductController {
    private List<Product> products = new ArrayList<>();

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable String id, @RequestBody Product p) {
        // Logic tìm và cập nhật...
        // Nếu không tồn tại:
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable String id) {
        // Logic xóa...
        return ResponseEntity.ok("Xóa thành công sản phẩm: " + id);
    }
}

// 5. TripController (Hệ thống đặt vé)
@RestController
@RequestMapping("/api/v1/trips")
class TripController {
    @GetMapping
    public List<String> getAllTrips() { return new ArrayList<>(); }

    @GetMapping("/{id}")
    public ResponseEntity<String> getTripDetail(@PathVariable String id) {
        return ResponseEntity.ok("Chi tiết chuyến " + id);
    }

    @GetMapping("/search")
    public List<String> searchTrips(@RequestParam String from, @RequestParam String to) {
        return new ArrayList<>();
    }
}

// DTO phụ trợ (Các class này có thể để chung hoặc tách file)
class Order {
    private String orderId;
    public void setOrderId(String id) { this.orderId = id; }
}
class Product { private String id; private String name; }