package domain;

public class DiscountType {

    private int discountTypeId;
    private String discountTypeName;
    private int discountPercent;
    private String description;

    public DiscountType() {}

    public DiscountType(String name, int percent, String description) {
        this.discountTypeName = name;
        this.discountPercent = percent;
        this.description = description;
    }

    public int getDiscountTypeId() { return discountTypeId; }
    public void setDiscountTypeId(int id) { this.discountTypeId = id; }

    public String getDiscountTypeName() { return discountTypeName; }
    public void setDiscountTypeName(String name) { this.discountTypeName = name; }

    public int getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(int percent) { this.discountPercent = percent; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}