package com.jayant.spring_data_rest_demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jayant.spring_data_rest_demo.model.JobPosts;


@Repository
public interface JobRepo extends JpaRepository<JobPosts, Integer> {

    //List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);


}
