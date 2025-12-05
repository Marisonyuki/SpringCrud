package com.mpt.journal.controller;


import com.mpt.journal.model.ShopModel;
import com.mpt.journal.service.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ShopController {
    @Autowired
    private ShopService ShopService;

    @GetMapping("/Shops")
    public String getAllShops(Model model) {
        model.addAttribute("shops", ShopService.findAllShops()); // просто выгрузка студентов на экран
        return "ShopList";
    }

    @PostMapping("/Shops/add")
    public String addStudent(@RequestParam String name,
                             @RequestParam String address,
                             @RequestParam String shopType
                             ) {
        ShopModel newShop = new ShopModel(0, name, address, shopType); // тут мы получаем данные с главных полей, id задается автоматически из нашего репозитория
        ShopService.addShop(newShop); // добавление студента в оперативную память(после перезапуска проекта, все данные стираются)
        return "redirect:/Shops"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/Shops/update")
    public String updateStudent(@RequestParam int id,
                                @RequestParam String name,
                                @RequestParam String address,
                                @RequestParam String shopType

                                ) {
        ShopModel updatedStudent = new ShopModel(id, name, address, shopType); // Получаем новые данные из полей для обновления
        ShopService.updateShop(updatedStudent); // Ссылаемся на наш сервис для обновления по id
        return "redirect:/Shops"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }

    @PostMapping("/Shops/delete")
    public String deleteStudent(@RequestParam int id) {
        ShopService.deleteShop(id); // Ссылаемся на наш сервис для удаления по id
        return "redirect:/Shops"; // Здесь мы с вами используем redirect на наш GetMapping, чтобы не создавать много однотипных страниц, считай просто презагружаем страницу с новыми данными
    }
}
