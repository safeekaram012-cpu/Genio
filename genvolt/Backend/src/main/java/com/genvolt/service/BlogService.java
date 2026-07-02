package com.genvolt.service;

import com.genvolt.model.Blog;
import com.genvolt.model.Blog.BlogStatus;
import com.genvolt.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Blog Service
 * Business logic layer for Blog operations
 * 
 * @author GenVolt Team
 * @version 1.0.0
 */
@Service
public class BlogService {

    @Autowired
    private BlogRepository blogRepository;

    /**
     * Get all blogs
     */
    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    /**
     * Get blog by ID
     */
    public Optional<Blog> getBlogById(Long id) {
        return blogRepository.findById(id);
    }

    /**
     * Create new blog
     */
    public Blog createBlog(Blog blog) {
        blog.setCreatedAt(LocalDateTime.now());
        blog.setUpdatedAt(LocalDateTime.now());
        blog.setViews(0);
        return blogRepository.save(blog);
    }

    /**
     * Update blog
     */
    public Blog updateBlog(Long id, Blog blogDetails) {
        Optional<Blog> optionalBlog = blogRepository.findById(id);
        if (optionalBlog.isPresent()) {
            Blog blog = optionalBlog.get();
            blog.setTitle(blogDetails.getTitle());
            blog.setCategory(blogDetails.getCategory());
            blog.setContent(blogDetails.getContent());
            blog.setAuthor(blogDetails.getAuthor());
            blog.setImageUrl(blogDetails.getImageUrl());
            blog.setSlug(blogDetails.getSlug());
            blog.setReadTime(blogDetails.getReadTime());
            blog.setStatus(blogDetails.getStatus());
            blog.setUpdatedAt(LocalDateTime.now());
            return blogRepository.save(blog);
        }
        return null;
    }

    /**
     * Delete blog
     */
    public boolean deleteBlog(Long id) {
        if (blogRepository.existsById(id)) {
            blogRepository.deleteById(id);
            return true;
        }
        return false;
    }

    /**
     * Get blogs by status
     */
    public List<Blog> getBlogsByStatus(BlogStatus status) {
        return blogRepository.findByStatus(status);
    }

    /**
     * Get published blogs
     */
    public List<Blog> getPublishedBlogs() {
        return blogRepository.findPublishedBlogs();
    }

    /**
     * Get blogs by category
     */
    public List<Blog> getBlogsByCategory(String category) {
        return blogRepository.findByCategory(category);
    }

    /**
     * Get blogs by category and status
     */
    public List<Blog> getBlogsByCategoryAndStatus(String category, BlogStatus status) {
        return blogRepository.findByCategoryAndStatus(category, status);
    }

    /**
     * Get blogs by author
     */
    public List<Blog> getBlogsByAuthor(String author) {
        return blogRepository.findByAuthor(author);
    }

    /**
     * Get blog by slug
     */
    public Optional<Blog> getBlogBySlug(String slug) {
        return Optional.ofNullable(blogRepository.findBySlug(slug));
    }

    /**
     * Search blogs
     */
    public List<Blog> searchBlogs(String keyword) {
        return blogRepository.searchBlogs(keyword);
    }

    /**
     * Get recent blogs
     */
    public List<Blog> getRecentBlogs() {
        return blogRepository.findRecentBlogs();
    }

    /**
     * Update blog status
     */
    public Blog updateBlogStatus(Long id, BlogStatus status) {
        Optional<Blog> optionalBlog = blogRepository.findById(id);
        if (optionalBlog.isPresent()) {
            Blog blog = optionalBlog.get();
            blog.setStatus(status);
            blog.setUpdatedAt(LocalDateTime.now());
            return blogRepository.save(blog);
        }
        return null;
    }

    /**
     * Increment blog views
     */
    public Blog incrementViews(Long id) {
        Optional<Blog> optionalBlog = blogRepository.findById(id);
        if (optionalBlog.isPresent()) {
            Blog blog = optionalBlog.get();
            blog.setViews(blog.getViews() + 1);
            return blogRepository.save(blog);
        }
        return null;
    }

    /**
     * Get blog statistics
     */
    public long getTotalBlogs() {
        return blogRepository.count();
    }

    public long getPublishedBlogsCount() {
        return blogRepository.countByStatus(BlogStatus.PUBLISHED);
    }

    public long getDraftBlogsCount() {
        return blogRepository.countByStatus(BlogStatus.DRAFT);
    }
}
