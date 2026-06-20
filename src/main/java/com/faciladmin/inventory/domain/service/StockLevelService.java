package com.faciladmin.inventory.domain.service;

import com.faciladmin.inventory.domain.model.Product;

public interface StockLevelService {

    boolean isBelowThreshold(Product product);
}
