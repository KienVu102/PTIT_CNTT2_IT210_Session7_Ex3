package org.example.session7_ex3.controller;

import jakarta.validation.Valid;
import org.example.session7_ex3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File; import java.io.IOException; import java.util.*;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {
    private static List<Food> foodList = new ArrayList<>();
    @ModelAttribute("categories") public List<String> populateCategories() { return Arrays.asList("Khai vị", "Món chính"); }

    @GetMapping("/add") public String showAdd(Model model) { model.addAttribute("food", new Food()); return "food-add"; }

    @PostMapping("/add")
    public String addFood(@Valid @ModelAttribute("food") Food food, BindingResult result,
                          @RequestParam("image") MultipartFile file, Model model) {
        if (result.hasErrors()) return "food-add";
        if (file.isEmpty()) { model.addAttribute("error", "Thiếu ảnh!"); return "food-add"; }

        String fn = file.getOriginalFilename();
        if (fn == null || !fn.matches(".*\\.(jpg|png|jpeg)$")) { model.addAttribute("error", "Chỉ nhận file ảnh!"); return "food-add"; }

        try {
            File dir = new File("C:/RikkeiFood_Temp/"); if (!dir.exists()) dir.mkdirs();
            file.transferTo(new File(dir, fn));
            food.setImageName(fn); foodList.add(food);
            model.addAttribute("success", "Lưu thành công!");
        } catch (IOException e) { model.addAttribute("error", "Lỗi server!"); }
        return "food-add";
    }
}