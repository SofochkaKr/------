package discounts.entity;

import java.util.Objects;

/**
 * Сущность статус скидки (таблица discount_status).
 *
 * @author Кричфалуши С.В.
 */
public class DiscountStatus {

    private Long id;
    private String discountStatusName;

    public DiscountStatus() { }

    public DiscountStatus(Long id, String discountStatusName) {
        this.id = id;
        this.discountStatusName = discountStatusName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDiscountStatusName() {
        return discountStatusName;
    }

    public void setDiscountStatusName(String discountStatusName) {
        this.discountStatusName = discountStatusName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DiscountStatus)) return false;
        return Objects.equals(id, ((DiscountStatus) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "DiscountStatus[id=" + id + "]";
    }
}
