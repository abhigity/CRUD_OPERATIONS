package com.crudoperation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.crudoperation.entity.Comment;

public interface CommentRepo extends JpaRepository<Comment	, Long> {

}