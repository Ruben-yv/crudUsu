package com.example.crud_mvc.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.crud_mvc.model.Post;

@Repository
public interface PostRepository extends CrudRepository<Post, Long>{

}
