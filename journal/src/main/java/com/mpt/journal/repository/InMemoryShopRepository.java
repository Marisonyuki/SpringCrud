package com.mpt.journal.repository;

import com.mpt.journal.model.ShopModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class InMemoryShopRepository {

    private List<ShopModel> shops = new ArrayList<>();

    private AtomicInteger idCounter = new AtomicInteger(1);

    public ShopModel addShop(ShopModel shop) {
        shop.setId(idCounter.getAndIncrement()); // Установка уникального ID
        shops.add(shop);
        return shop;
    }

    public ShopModel updateShop(ShopModel shop) {
        for (int i = 0; i < shops.size(); i++) {
            if (shops.get(i).getId() == shop.getId()) {
                shops.set(i, shop);
                return shop;
            }
        }
        return null; // Студент не найден
    }

    public void deleteShop(int id) {
        shops.removeIf(shop -> shop.getId() == id);
    }

    public List<ShopModel> findAllShops() {
        return new ArrayList<>(shops);
    }

    public ShopModel findShopById(int id) {
        return shops.stream()
                .filter(shop -> shop.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
