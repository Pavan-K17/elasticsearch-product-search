package com.dse.service;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.springframework.data.elasticsearch.core.query.NativeSearchQuery;
import org.springframework.data.elasticsearch.core.query.NativeSearchQueryBuilder;
import com.dse.model.Product;
import com.dse.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    @Autowired
    private ElasticsearchOperations elasticsearchOperations;

    // Save
    public Product save(Product product) {
        return repository.save(product);
    }

    // Basic search
    public List<Product> search(String keyword) {
        return repository.findByNameContaining(keyword);
    }

    // Advanced search

    public List<Product> advancedSearch(String keyword, String category,
                                    Double minPrice, int page, int size, String sortBy) {

    BoolQueryBuilder query = QueryBuilders.boolQuery();

    if (keyword != null && !keyword.isEmpty()) {
        query.must(QueryBuilders.multiMatchQuery(keyword, "name", "description"));
    }

    if (category != null && !category.isEmpty()) {
        query.filter(QueryBuilders.termQuery("category", category));
    }

    if (minPrice != null) {
        query.filter(QueryBuilders.rangeQuery("price").gte(minPrice));
    }

    NativeSearchQuery searchQuery = new NativeSearchQueryBuilder()
            .withQuery(query)
            .withPageable(PageRequest.of(page, size))
            .withSort(Sort.by(sortBy).ascending())
            .build();

    return elasticsearchOperations.search(searchQuery, Product.class)
            .stream()
            .map(SearchHit::getContent)
            .toList();
    }
}