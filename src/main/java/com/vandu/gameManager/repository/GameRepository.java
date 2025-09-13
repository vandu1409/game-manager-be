package com.vandu.gameManager.repository;

import com.vandu.gameManager.enums.Category;
import com.vandu.gameManager.model.Game;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface GameRepository extends JpaRepository<Game, String> {
    @Query("SELECT g FROM Game g JOIN g.name n " +
            "WHERE LOWER(n.value) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    Page<Game> searchByKeyword(@Param("keyword") String keyword, Pageable pageable);
    Page<Game> findByCategory(Category category, Pageable pageable);
    Page<Game> findByNameValueContainingIgnoreCase(String keyword, Pageable pageable);
    @Query("SELECT g FROM Game g JOIN g.name n " +
            "WHERE g.category = :category " +
            "AND (LOWER(n.value) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    Page<Game> searchByCategoryAndKeyword(@Param("category") Category category,
                                          @Param("keyword") String keyword,
                                          Pageable pageable);

}

