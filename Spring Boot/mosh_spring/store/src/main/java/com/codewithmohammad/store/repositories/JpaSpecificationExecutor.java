package com.codewithmohammad.store.repositories;

import com.codewithmohammad.store.entities.Tag;

import io.micrometer.common.lang.Nullable;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface  JpaSpecificationExecutor<T> {
    Optional<T> findOne(Specification<T> spec);
    List<T> findAll(@Nullable Specification<T> spec);
}
