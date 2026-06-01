package discounts.entity;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Сущность скидочная акция (таблица discount_product).
 *
 * @author Кричфалуши С.В.
 */
public class DiscountProduct {

    private Long id;
    private Long productId;
    private Long discountTypeId;
    private Long discountStatusId;
    private LocalDate startDate;
    private LocalDate finishDate;
    private Product product; // навигация
    private DiscountType discountType; // навигация
    private DiscountStatus discountStatus; // навигация

    public DiscountProduct() { }

    public DiscountProduct(Long id, Long productId, Long discountTypeId, Long discountStatusId, LocalDate startDate, LocalDate finishDate) {
        this.id = id;
        this.productId = productId;
        this.discountTypeId = discountTypeId;
        this.discountStatusId = discountStatusId;
        this.startDate = startDate;
        this.finishDate = finishDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Long getDiscountTypeId() {
        return discountTypeId;
    }

    public void setDiscountTypeId(Long discountTypeId) {
        this.discountTypeId = discountTypeId;
    }

    public Long getDiscountStatusId() {
        return discountStatusId;
    }

    public void setDiscountStatusId(Long discountStatusId) {
        this.discountStatusId = discountStatusId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getFinishDate() {
        return finishDate;
    }

    public void setFinishDate(LocalDate finishDate) {
        this.finishDate = finishDate;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
        if (product != null) this.productId = product.getId();
    }

    public String getProductLabel() {
        return product != null ? product.getNameProduct() : "—";
    }

    public DiscountType getDiscountType() {
        return discountType;
    }

    public void setDiscountType(DiscountType discountType) {
        this.discountType = discountType;
        if (discountType != null) this.discountTypeId = discountType.getId();
    }

    public String getDiscountTypeLabel() {
        return discountType != null ? discountType.getDiscountTypeName() : "—";
    }

    public DiscountStatus getDiscountStatus() {
        return discountStatus;
    }

    public void setDiscountStatus(DiscountStatus discountStatus) {
        this.discountStatus = discountStatus;
        if (discountStatus != null) this.discountStatusId = discountStatus.getId();
    }

    public String getDiscountStatusLabel() {
        return discountStatus != null ? discountStatus.getDiscountStatusName() : "—";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DiscountProduct)) return false;
        return Objects.equals(id, ((DiscountProduct) o).id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "DiscountProduct[id=" + id + "]";
    }
}
