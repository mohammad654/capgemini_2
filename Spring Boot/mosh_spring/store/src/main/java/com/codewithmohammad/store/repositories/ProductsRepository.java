package com.codewithmohammad.store.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import com.codewithmohammad.store.entities.Product;



public interface  ProductsRepository extends CrudRepository<Product, Long>, QueryByExampleExecutor<Product>{

@Procedure(procedureName = "FindProductsByPrice")
List<Product> findProductsByPriceUsingProcedure(Double minPrice, Double maxPrice);

}
