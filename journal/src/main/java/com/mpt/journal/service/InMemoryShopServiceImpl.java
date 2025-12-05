package com.mpt.journal.service;


import com.mpt.journal.model.ShopModel;
import com.mpt.journal.repository.InMemoryShopRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class InMemoryShopServiceImpl implements ShopService{

    private final InMemoryShopRepository ShopRepository;

    public InMemoryShopServiceImpl(InMemoryShopRepository ShopRepos) {
        this.ShopRepository = ShopRepos;
    }

    @Override
    public List<ShopModel> findAllShops() {
        return ShopRepository.findAllShops();
    }

    @Override
    public ShopModel findShopById(int id) {
        return ShopRepository.findShopById(id);
    }

    @Override
    public ShopModel addShop(ShopModel shop) {
        return ShopRepository.addShop(shop);
    }

    @Override
    public ShopModel updateShop(ShopModel shop) {
        return ShopRepository.updateShop(shop);
    }

    @Override
    public void deleteShop(int id) {
        ShopRepository.deleteShop(id);
    }

}
