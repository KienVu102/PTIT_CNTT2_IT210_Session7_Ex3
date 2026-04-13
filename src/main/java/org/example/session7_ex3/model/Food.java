package org.example.session7_ex3.model;
import jakarta.validation.constraints.*;

public class Food {
    @NotBlank(message = "Không để trống tên!") private String name;
    @NotBlank(message = "Chọn danh mục!") private String category;
    @NotNull(message = "Nhập giá!") @Min(value=0, message="Giá >= 0") private Double price;
    private String imageName;

    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getCategory() { return category; } public void setCategory(String category) { this.category = category; }
    public Double getPrice() { return price; } public void setPrice(Double price) { this.price = price; }
    public String getImageName() { return imageName; } public void setImageName(String imageName) { this.imageName = imageName; }
}