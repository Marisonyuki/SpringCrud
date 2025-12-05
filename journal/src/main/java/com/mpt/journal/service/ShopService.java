package com.mpt.journal.service;
import com.mpt.journal.model.ShopModel;

import java.util.List;

public interface ShopService {
public List<ShopModel> findAllShops();
public ShopModel findShopById(int id);
public ShopModel addShop(ShopModel shop);
public ShopModel updateShop(ShopModel shop);
public void deleteShop(int id);

}
