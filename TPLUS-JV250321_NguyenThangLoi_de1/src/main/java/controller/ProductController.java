//package controller;
//
//import entity.Category;
//import jakarta.validation.Valid;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.*;
//import service.CategoryService;
//import service.ProductService;
//import service.impl.CategoryServiceImpl;
//import service.impl.ProductServiceImpl;
//
//@Controller
//@RequestMapping("/categorys")
//public class ProductController {
//
//    private final ProductService productService = new ProductServiceImpl();
//
//
//
//    @GetMapping
//    public String listcategorys(Model model,
//                                @RequestParam(value = "field", required = false) String field) {
//        if (field != null && !field.isBlank()) {
//            model.addAttribute("categorys", categoryService.search(field));
//        } else {
//            model.addAttribute("categorys", categoryService.getAll());
//        }
//        model.addAttribute("field", field); //
//        return "category/categoryList";
//    }
//
//
//    @GetMapping("/create")
//    public String showCreateForm(Model model) {
//        model.addAttribute("category", new Category());
//        return "category/categoryForm";
//    }
//
//
//    @GetMapping("/edit/{id}")
//    public String showEditForm(@PathVariable("id") Integer id, Model model) {
//        Category author = categoryService.getById(id);
//        if (author == null) {
//            return "redirect:/categorys";
//        }
//        model.addAttribute("category", author);
//        return "category/categoryForm";
//    }
//
//
//    @PostMapping("/save")
//    public String saveAuthor(@ModelAttribute("category") @Valid Category category,
//                             BindingResult result, Model model) {
//        if (result.hasErrors()) {
//            return "category/categoryForm";
//        }
//
//        boolean saved = categoryService.add(category);
//        if (!saved) {
//            model.addAttribute("errorMessage", "Tên tác giả đã tồn tại!");
//            return "author/authorForm";
//        }
//        return "redirect:/authors";
//    }
//
//
//    @GetMapping("/delete/{id}")
//    public String deleteAuthor(@PathVariable("id") Integer id) {
//        categoryService.delete(id);
//        return "redirect:/authors";
//    }
//}
