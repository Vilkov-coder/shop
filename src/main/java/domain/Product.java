package domain;

public class Product {

    private int productId;
    private String nameProduct;
    private String trademark;
    private int count;
    private double cost;

    public Product() {}

    public Product(String nameProduct, String trademark, int count, double cost) {
        this.nameProduct = nameProduct;
        this.trademark = trademark;
        this.count = count;
        this.cost = cost;
    }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }

    public String getNameProduct() { return nameProduct; }
    public void setNameProduct(String nameProduct) { this.nameProduct = nameProduct; }

    public String getTrademark() { return trademark; }
    public void setTrademark(String trademark) { this.trademark = trademark; }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }
}