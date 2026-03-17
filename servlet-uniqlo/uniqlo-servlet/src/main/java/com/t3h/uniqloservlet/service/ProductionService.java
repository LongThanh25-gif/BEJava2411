package com.t3h.uniqloservlet.service;


import com.t3h.uniqloservlet.dao.ProductionsDao;
import com.t3h.uniqloservlet.model.ProductionDTO;

import java.util.List;

public class ProductionService {

    public List<ProductionDTO> findByCondition(){
        ProductionsDao productionsDao = new ProductionsDao();
        return productionsDao.findByCondition();
    }
}