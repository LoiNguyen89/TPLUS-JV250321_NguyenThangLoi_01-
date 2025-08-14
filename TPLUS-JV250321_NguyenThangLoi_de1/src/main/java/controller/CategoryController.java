package controller;

import entity.Category;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import repo.impl.CategoryRepoImpl;
import service.CategoryService;
import service.impl.CategoryServiceImpl;

@Controller
@RequestMapping("/categorys")
public class CategoryController {

    private final CategoryService categoryService = new CategoryServiceImpl(new CategoryRepoImpl());

    @GetMapping
    public String listCategories(Model model,
                                 @RequestParam(value = "field", required = false) String field) {
        if (field != null && !field.isBlank()) {
            model.addAttribute("categorys", categoryService.search(field));
        } else {
            model.addAttribute("categorys", categoryService.getAll());
        }
        model.addAttribute("field", field);
        return "category/categoryList";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("category", new Category());
        return "category/categoryForm";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Category category = categoryService.getById(id);
        if (category == null) {
            return "redirect:/categorys";
        }
        model.addAttribute("category", category);
        return "category/categoryForm";
    }

    @PostMapping("/save")
    public String saveCategory(@ModelAttribute("category") @Valid Category category,
                               BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "category/categoryForm";
        }

        if (null == category.getCategoryId()) {
            boolean saved = categoryService.add(category);
            if (!saved) {
                model.addAttribute("errorMessage", "Tên category đã tồn tại!");
                return "category/categoryForm";
            }
        } else {
            categoryService.update(category);
        }

        return "redirect:/categorys";
    }

    @GetMapping("/delete/{id}")
    public String deleteCategory(@PathVariable("id") Integer id) {
        categoryService.delete(id);
        return "redirect:/categorys";
    }
}
