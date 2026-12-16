package nextstep.product.domain;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import nextstep.common.domain.Money;
import nextstep.order.domain.Quantity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int price;

    private int stock;

    public Product(String name, int price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public boolean hasStock(Quantity quantity) {
        return stock >= quantity.value();
    }

    public void decreaseStock(Quantity quantity) {
        this.stock -= quantity.value();
    }

    public Money priceOf(Quantity quantity) {
        return Money.of(price).times(quantity.value());
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}
