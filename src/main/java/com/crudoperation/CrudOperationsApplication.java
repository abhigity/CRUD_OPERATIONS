package com.crudoperation;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.crudoperation.entity.Comment;
import com.crudoperation.entity.Post;
import com.crudoperation.repository.PostRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

@SpringBootApplication
public class CrudOperationsApplication {

	public static void main(String[] args) {
//		SpringApplication.run(CrudOperationsApplication.class, args);
		
		/*
		Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
		SessionFactory sessionFactory = cfg.buildSessionFactory();
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		session.save(post);
		transaction.commit();
		*/
		Post post = new Post();
		post.setPostName("Python Automation Course");
		post.setViews("10k");
		
		Comment comment1 = new Comment();
		comment1.setComment("Easy course");
		comment1.setPost(post);
		
		Comment comment2 = new Comment();
		comment2.setComment("Ml course");
		comment2.setPost(post);
		
		Comment comment3 = new Comment();
		comment3.setComment("just wow course");
		comment3.setPost(post);
		
		List<Comment> comments = new ArrayList<>();
		comments.add(comment1);
		comments.add(comment2);
		comments.add(comment3);
		
		post.setComments(comments);
		
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("jpa");
		EntityManager manager = factory.createEntityManager();
		manager.persist(post);
		EntityTransaction transaction = manager.getTransaction();
		transaction.begin();
		transaction.commit();
		System.out.println("Records Saved with ID : "+post.getId());

		
		
	}
}
