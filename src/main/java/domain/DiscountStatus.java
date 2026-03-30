package domain;

public class DiscountStatus {

    private int discountStatusId;
    private String discountStatusName;

    public DiscountStatus() {}

    public DiscountStatus(String name) {
        this.discountStatusName = name;
    }

    public int getDiscountStatusId() { return discountStatusId; }
    public void setDiscountStatusId(int id) { this.discountStatusId = id; }

    public String getDiscountStatusName() { return discountStatusName; }
    public void setDiscountStatusName(String name) { this.discountStatusName = name; }
}