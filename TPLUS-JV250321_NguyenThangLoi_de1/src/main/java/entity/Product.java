package entity;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;

public class Product {


    private int productId;
    @NotBlank(message = "is empty")
    private String productName;
    private String Description;
    @NotBlank(message = "is empty")
    private double price;
    private String imageUrl;
    private boolean status;
    private LocalDateTime createAt;
    private int categoryId;

    public Product() {
    }

    public Product(int productId, String productName, String description, double price, String imageUrl, boolean status, LocalDateTime createAt, int categoryId) {
        this.productId = productId;
        this.productName = productName;
        Description = description;
        this.price = price;
        this.imageUrl = imageUrl;
        this.status = status;
        this.createAt = createAt;
        this.categoryId = categoryId;
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
}
