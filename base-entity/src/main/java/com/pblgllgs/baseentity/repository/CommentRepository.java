package com.pblgllgs.baseentity.repository;

import com.pblgllgs.baseentity.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommentRepository extends JpaRepository<Comment,Long> {
}
