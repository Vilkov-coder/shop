package domain;

import java.sql.Date;

public class DiscountProduct {

    private int discountProductId;
    private int productId;
    private int discountTypeId;
    private int discountStatusId;
    private Date startDate;
    private Date finishDate;

    public DiscountProduct() {}

    public DiscountProduct(int productId, int discountTypeId, int discountStatusId,
                           Date startDate, Date finishDate) {
        this.productId = productId;
        this.discountTypeId = discountTypeId;
        this.discountStatusId = discountStatusId;
        this.startDate = startDate;
        this.finishDate = finishDate;
    }

    public int getDiscountProductId() { return discountProductId; }
    public void setDiscountProductId(int id) { this.discountProductId = id; }

    public int getProductId() { return productId; }
    public void setProductId(int id) { this.productId = id; }

    public int getDiscountTypeId() { return discountTypeId; }
    public void setDiscountTypeId(int id) { this.discountTypeId = id; }

    public int getDiscountStatusId() { return discountStatusId; }
    public void setDiscountStatusId(int id) { this.discountStatusId = id; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date date) { this.startDate = date; }

    public Date getFinishDate() { return finishDate; }
    public void setFinishDate(Date date) { this.finishDate = date; }
    
    private String productName;
    private String discountTypeName;
    private String discountStatusName;

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getDiscountTypeName() { return discountTypeName; }
    public void setDiscountTypeName(String discountTypeName) { this.discountTypeName = discountTypeName; }

    public String getDiscountStatusName() { return discountStatusName; }
    public void setDiscountStatusName(String discountStatusName) { this.discountStatusName = discountStatusName; }
}