import com.example.lab_1.model.Product;
import com.example.lab_1.repository.CategoryRepository;
import com.example.lab_1.repository.ProductRepository;
import com.example.lab_1.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository repository;
    @Mock
    private CategoryRepository categoryRepository;
    @InjectMocks
    private ProductService productService;

    @Test
    void returnsProductsAboveMinimumPrice() {
        BigDecimal price = new BigDecimal("100");
        Product laptop = new Product();
        laptop.setName("Laptop");
        laptop.setPrice(new BigDecimal("799.99"));
        when(repository.findByMinimumPrice(price))
                .thenReturn(List.of(laptop));
        List<Product> result = productService.getByMinimumPrice(price);
        assertEquals(1, result.size());
        assertEquals("Laptop", result.get(0).getName());
        verify(repository).findByMinimumPrice(price);
    }
}