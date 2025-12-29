package com.crudoperation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.crudoperation.entity.Post;

public interface PostRepo extends JpaRepository	<Post, Long> {
	
	public Post getById(Long id);
}
