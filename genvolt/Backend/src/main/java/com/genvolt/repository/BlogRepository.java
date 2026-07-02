package com.genvolt.repository;

import com.genvolt.model.Blog;
import com.genvolt.model.Blog.BlogStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Blog Repository
 * Data access layer for Blog entity
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@Repository
public interface BlogRepository extends JpaRepository<Blog, Long> {

    /**
     * Find blogs by status
     */
    List<Blog> findByStatus(BlogStatus status);

    /**
     * Find blogs by category
     */
    List<Blog> findByCategory(String category);

    /**
     * Find blogs by category and status
     */
    List<Blog> findByCategoryAndStatus(String category, BlogStatus status);

    /**
     * Find blogs by author
     */
    List<Blog> findByAuthor(String author);

    /**
     * Find published blogs ordered by creation date
     */
    @Query("SELECT b FROM Blog b WHERE b.status = 'PUBLISHED' ORDER BY b.createdAt DESC")
    List<Blog> findPublishedBlogs();

    /**
     * Find blog by slug
     */
    Blog findBySlug(String slug);

    /**
     * Search blogs by title or content
     */
    @Query("SELECT b FROM Blog b WHERE b.title LIKE %:keyword% OR b.content LIKE %:keyword%")
    List<Blog> searchBlogs(@Param("keyword") String keyword);

    /**
     * Find recent published blogs
     */
    @Query(value = "SELECT * FROM blogs WHERE status = 'PUBLISHED' ORDER BY created_at DESC LIMIT 10", nativeQuery = true)
    List<Blog> findRecentBlogs();

    /**
     * Count blogs by status
     */
    long countByStatus(BlogStatus status);
}
