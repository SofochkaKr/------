package discounts.entity;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Сущность тип скидки (таблица discount_type).
 *
 * @author Кричфалуши С.В.
 */
public class DiscountType {

    private Long id;
    private String discountTypeName;
    private BigDecimal discountPercent;
    private String description;

    public DiscountType() { }

    public DiscountType(Long id, String discountTypeName, BigDecimal discountPercent, String description) {
        this.id = id;
        this.discountTypeName = discountTypeName;
        this.discountPercent = discountPercent;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDiscountTypeName() {
        return discountTypeName;
    }

    public void setDiscountTypeName(String discountTypeName) {
        this.discountTypeName = discountTypeName;
    }

    public BigDecimal getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(BigDecimal discountPercent) {
        this.discountPercent = discountPercent;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DiscountType)) return false;
        return Objects.equals(id, ((DiscountType) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "DiscountType[id=" + id + "]";
    }
}
