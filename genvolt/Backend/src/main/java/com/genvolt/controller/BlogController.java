package com.genvolt.controller;

import com.genvolt.model.Blog;
import com.genvolt.model.Blog.BlogStatus;
import com.genvolt.service.BlogService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Blog Controller
 * REST API endpoints for Blog management
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@RestController
@RequestMapping("/blogs")
@CrossOrigin(origins = "*")
public class BlogController {

    @Autowired
    private BlogService blogService;

    /**
     * Get all blogs
     * GET /api/blogs
     */
    @GetMapping
    public ResponseEntity<List<Blog>> getAllBlogs() {
        List<Blog> blogs = blogService.getAllBlogs();
        return ResponseEntity.ok(blogs);
    }

    /**
     * Get blog by ID
     * GET /api/blogs/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Blog> getBlogById(@PathVariable Long id) {
        return blogService.getBlogById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Create new blog
     * POST /api/blogs
     */
    @PostMapping
    public ResponseEntity<Blog> createBlog(@Valid @RequestBody Blog blog) {
        Blog createdBlog = blogService.createBlog(blog);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBlog);
    }

    /**
     * Update blog
     * PUT /api/blogs/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Blog> updateBlog(
            @PathVariable Long id,
            @Valid @RequestBody Blog blog) {
        Blog updatedBlog = blogService.updateBlog(id, blog);
        if (updatedBlog != null) {
            return ResponseEntity.ok(updatedBlog);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Delete blog
     * DELETE /api/blogs/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBlog(@PathVariable Long id) {
        boolean deleted = blogService.deleteBlog(id);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Get blogs by status
     * GET /api/blogs/status/{status}
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Blog>> getBlogsByStatus(@PathVariable BlogStatus status) {
        List<Blog> blogs = blogService.getBlogsByStatus(status);
        return ResponseEntity.ok(blogs);
    }

    /**
     * Get published blogs
     * GET /api/blogs/published
     */
    @GetMapping("/published")
    public ResponseEntity<List<Blog>> getPublishedBlogs() {
        List<Blog> blogs = blogService.getPublishedBlogs();
        return ResponseEntity.ok(blogs);
    }

    /**
     * Get blogs by category
     * GET /api/blogs/category/{category}
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Blog>> getBlogsByCategory(@PathVariable String category) {
        List<Blog> blogs = blogService.getBlogsByCategory(category);
        return ResponseEntity.ok(blogs);
    }

    /**
     * Get blogs by category and status
     * GET /api/blogs/category/{category}/status/{status}
     */
    @GetMapping("/category/{category}/status/{status}")
    public ResponseEntity<List<Blog>> getBlogsByCategoryAndStatus(
            @PathVariable String category,
            @PathVariable BlogStatus status) {
        List<Blog> blogs = blogService.getBlogsByCategoryAndStatus(category, status);
        return ResponseEntity.ok(blogs);
    }

    /**
     * Get blogs by author
     * GET /api/blogs/author/{author}
     */
    @GetMapping("/author/{author}")
    public ResponseEntity<List<Blog>> getBlogsByAuthor(@PathVariable String author) {
        List<Blog> blogs = blogService.getBlogsByAuthor(author);
        return ResponseEntity.ok(blogs);
    }

    /**
     * Get blog by slug
     * GET /api/blogs/slug/{slug}
     */
    @GetMapping("/slug/{slug}")
    public ResponseEntity<Blog> getBlogBySlug(@PathVariable String slug) {
        return blogService.getBlogBySlug(slug)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Search blogs
     * GET /api/blogs/search?keyword={keyword}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Blog>> searchBlogs(@RequestParam String keyword) {
        List<Blog> blogs = blogService.searchBlogs(keyword);
        return ResponseEntity.ok(blogs);
    }

    /**
     * Get recent blogs
     * GET /api/blogs/recent
     */
    @GetMapping("/recent")
    public ResponseEntity<List<Blog>> getRecentBlogs() {
        List<Blog> blogs = blogService.getRecentBlogs();
        return ResponseEntity.ok(blogs);
    }

    /**
     * Update blog status
     * PATCH /api/blogs/{id}/status
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<Blog> updateBlogStatus(
            @PathVariable Long id,
            @RequestParam BlogStatus status) {
        Blog updatedBlog = blogService.updateBlogStatus(id, status);
        if (updatedBlog != null) {
            return ResponseEntity.ok(updatedBlog);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Increment blog views
     * PATCH /api/blogs/{id}/views
     */
    @PatchMapping("/{id}/views")
    public ResponseEntity<Blog> incrementViews(@PathVariable Long id) {
        Blog updatedBlog = blogService.incrementViews(id);
        if (updatedBlog != null) {
            return ResponseEntity.ok(updatedBlog);
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Get blog statistics
     * GET /api/blogs/statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<BlogStatistics> getStatistics() {
        BlogStatistics stats = new BlogStatistics(
                blogService.getTotalBlogs(),
                blogService.getPublishedBlogsCount(),
                blogService.getDraftBlogsCount()
        );
        return ResponseEntity.ok(stats);
    }

    /**
     * Statistics DTO
     */
    record BlogStatistics(
            long total,
            long published,
            long draft
    ) {}
}
