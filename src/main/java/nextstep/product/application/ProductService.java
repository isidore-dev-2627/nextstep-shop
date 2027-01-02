package nextstep.product.application;

import lombok.RequiredArgsConstructor;
import nextstep.common.domain.Money;
import nextstep.product.domain.Product;
import nextstep.product.infra.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public Long register(String name, int price, int stock) {
        return productRepository.save(new Product(name, price, stock)).getId();
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    /** 상품 가격. 없는 상품이면 NullPointerException이 난다(레거시 동작). */
    public Money priceOf(Long productId) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    /** 재고가 모자란 상품이 하나라도 있으면 주문을 거절한다. */
    public void checkStock(List<ProductQuantity> items) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }

    /** 상품마다 재고를 수량만큼 줄인다. */
    @Transactional
    public void decreaseStock(List<ProductQuantity> items) {
        throw new UnsupportedOperationException("아직 구현하지 않았다");
    }
}
