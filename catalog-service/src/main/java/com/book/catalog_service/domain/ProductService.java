package com.book.catalog_service.domain;

import com.book.catalog_service.ApplicationProperties;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProductService {

    private final ProductRepository productRepository;

    private final ApplicationProperties properties;

    ProductService(ProductRepository productRepository, ApplicationProperties properties) {
        this.productRepository = productRepository;
        this.properties = properties;
    }

    public PagedResult<Product> getProducts(int pageNo) {

        Sort sort = Sort.by("name").ascending();
        pageNo = pageNo <= 1 ? 0 : pageNo - 1;
        Pageable pageable = PageRequest.of(pageNo, properties.pageSize(), sort);
        Page<Product> productspage = productRepository.findAll(pageable).map(ProductMapper::toProduct);

        PagedResult<Product> pagedResult = new PagedResult<Product>(
                productspage.getContent(),
                productspage.getTotalElements(),
                productspage.getNumber() + 1,
                productspage.getTotalPages(),
                productspage.isFirst(),
                productspage.isLast(),
                productspage.hasNext(),
                productspage.hasPrevious());

        return pagedResult;
    }

    public Optional<Product> getProductByCode(String code) {

        return productRepository.findByCode(code).map(ProductMapper::toProduct);
    }
}
