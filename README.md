# elasticsearch-product-search
Spring Boot + Elasticsearch search engine project

# Elasticsearch Product Search Engine #

# Overview
This project is a full-text search application built using Spring Boot and Elasticsearch. It allows fast and efficient searching of product data with advanced filtering, pagination, and sorting.

# Tech Stack
- Java 21
- Spring Boot
- Elasticsearch
- Docker
- Maven

# Features
- Full-text search
- Multi-field search (name, description)
- Filters (category, price range)
- Pagination
- Sorting (price, rating)
- REST APIs

# API Endpoints #

# Add Product
POST /products

# Search
GET /products/search?keyword=iphone

# Advanced Search
GET /products/advanced-search?keyword=iphone&category=electronics&minPrice=50000&page=0&size=5&sortBy=rating

# Setup Instructions #

# 1. Run Elasticsearch
```bash
docker run -d -p 9200:9200 -e "discovery.type=single-node" elasticsearch:7.17.15
