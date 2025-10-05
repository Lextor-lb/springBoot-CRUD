package com.codewithmosh.store.mappers;

import com.codewithmosh.store.dtos.CategoryDto;
import com.codewithmosh.store.dtos.ProductDto;
import com.codewithmosh.store.entities.Category;
import com.codewithmosh.store.entities.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    //    @Mapping(target = "categoryId", source = "category.id")
    //    ProductDto toDto(Product product);
    ProductDto toDto(Product product);

    CategoryDto toDto(Category category);

    Product toEntity(ProductDto productDto);
}
