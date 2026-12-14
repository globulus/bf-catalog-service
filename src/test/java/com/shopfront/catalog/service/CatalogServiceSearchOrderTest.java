package com.shopfront.catalog.service;

import com.shopfront.catalog.model.Product;
import com.shopfront.catalog.repository.CategoryRepository;
import com.shopfront.catalog.repository.PriceRepository;
import com.shopfront.catalog.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** FR-0004.AC-5 (server part): pins the order search asks the repository for. */
class CatalogServiceSearchOrderTest {

    @Test
    void searchSortsByNameThenId() {
        ProductRepository products = mock(ProductRepository.class);
        Page<Product> empty = new PageImpl<>(List.of());
        when(products.search(isNull(), isNull(), anyBoolean(), any(Pageable.class))).thenReturn(empty);
        CatalogService service = new CatalogService(products, mock(CategoryRepository.class),
                mock(PriceRepository.class));

        service.search(null, null, true, 0, 20);

        ArgumentCaptor<Pageable> pageable = ArgumentCaptor.forClass(Pageable.class);
        verify(products).search(isNull(), isNull(), anyBoolean(), pageable.capture());
        assertThat(pageable.getValue().getSort()).isEqualTo(Sort.by("name").and(Sort.by("id")));
        assertThat(pageable.getValue().getPageNumber()).isZero();
        assertThat(pageable.getValue().getPageSize()).isEqualTo(20);
    }
}
