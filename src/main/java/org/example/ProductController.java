package org.example;

import entities.Category;
import entities.Product;
import metier.CategoryDaoImpl;
import metier.ProductDaoImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductDaoImpl productDao;

    @Autowired
    private CategoryDaoImpl categoryDao;

    @GetMapping
    public ModelAndView listProducts() {
        List<Product> products = productDao.getAll();
        ModelAndView mv = new ModelAndView("products");
        mv.addObject("products", products);
        return mv;
    }

    @PostMapping("/add")
    public String addProduct(@RequestParam String name,
                             @RequestParam double price,
                             @RequestParam int categoryId) {
        Category cat = categoryDao.getAll().stream()
                .filter(c -> c.getId() == categoryId)
                .findFirst().orElse(null);
        Product p = new Product(name, price, cat);
        productDao.save(p);
        return "redirect:/products";
    }
}
