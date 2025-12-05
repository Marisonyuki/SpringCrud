package com.mpt.journal.controller;

import com.mpt.journal.model.ProductModel;
import com.mpt.journal.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/Product")
    public String getAllStudents(Model model) {
        model.addAttribute("products", productService.findAllproducts()); // просто выгрузка студентов на экран
        return "productList";
    }

    @PostMapping("/Product/add")
    public String addStudent(@RequestParam String Name,
                             @RequestParam String Description,
                             @RequestParam String Category,
                             @RequestParam double Price) {
        ProductModel newStudent = new ProductModel(0, Name, Description, Category, Price); // тут мы получаем данные с главных полей, id задается автоматически из нашего репозитория
        productService.addproduct(newStudent); // добавление студента в оперативную память(после перезапуска проекта, все данные стираются)
        return "redirect:/Product"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/Product/update")
    public String updateStudent(@RequestParam int id,
                                @RequestParam String Name,
                                @RequestParam String Description,
                                @RequestParam String Category,
                                @RequestParam double Price) {
        ProductModel updatedStudent = new ProductModel(id, Name, Description, Category, Price); // Получаем новые данные из полей для обновления
        productService.updateproduct(updatedStudent); // Ссылаемся на наш сервис для обновления по id
        return "redirect:/Product"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/Product/delete")
    public String deleteStudent(@RequestParam int id) {
        productService.deleteProduct(id); // Ссылаемся на наш сервис для удаления по id
        return "redirect:/Product"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }
}
