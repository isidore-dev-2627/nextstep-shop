package nextstep.order.domain;

import nextstep.common.domain.Money;
import nextstep.product.domain.Product;
import org.junit.jupiter.api.Test;

import java.util.List;

import static nextstep.fixture.ProductBuilder.aProduct;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderLinesTest {

    @Test
    void 상품_금액_합계는_상품_가격과_수량을_곱해_모두_더한_값이다() {
        OrderLines lines = new OrderLines(List.of(
                new OrderLine(aProduct().price(20_000).build(), 2),
                new OrderLine(aProduct().price(10_000).build(), 1)));

        assertThat(lines.productTotal()).isEqualTo(new Money(50_000));
    }

    @Test
    void 모든_항목의_재고가_충분하면_통과한다() {
        OrderLines lines = new OrderLines(List.of(
                new OrderLine(aProduct().stock(2).build(), 2),
                new OrderLine(aProduct().stock(5).build(), 1)));

        assertThatCode(lines::checkStock).doesNotThrowAnyException();
    }

    @Test
    void 재고가_모자란_항목이_하나라도_있으면_거절한다() {
        OrderLines lines = new OrderLines(List.of(
                new OrderLine(aProduct().stock(5).build(), 1),
                new OrderLine(aProduct().stock(1).build(), 2)));

        assertThatThrownBy(lines::checkStock)
                .isInstanceOf(RuntimeException.class)
                .hasMessage("재고 부족");
    }

    @Test
    void 모든_항목의_재고를_수량만큼_줄인다() {
        Product shirt = aProduct().stock(10).build();
        Product socks = aProduct().stock(10).build();
        OrderLines lines = new OrderLines(List.of(new OrderLine(shirt, 3), new OrderLine(socks, 1)));

        lines.decreaseStock();

        assertThat(shirt.getStock()).isEqualTo(7);
        assertThat(socks.getStock()).isEqualTo(9);
    }
}
