package discounts.entity;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Сущность товар (таблица product).
 *
 * @author Кричфалуши С.В.
 */
public class Product {

    private Long id;
    private String nameProduct;
    private String trademark;
    private Integer count;
    private BigDecimal cost;

    public Product() { }

    public Product(Long id, String nameProduct, String trademark, Integer count, BigDecimal cost) {
        this.id = id;
        this.nameProduct = nameProduct;
        this.trademark = trademark;
        this.count = count;
        this.cost = cost;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNameProduct() {
        return nameProduct;
    }

    public void setNameProduct(String nameProduct) {
        this.nameProduct = nameProduct;
    }

    public String getTrademark() {
        return trademark;
    }

    public void setTrademark(String trademark) {
        this.trademark = trademark;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        return Objects.equals(id, ((Product) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Product[id=" + id + "]";
    }
}
