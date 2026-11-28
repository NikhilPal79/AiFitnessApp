package com.fitness.ActivityService.repo;

import com.fitness.ActivityService.dto.ActivityResponse;
import com.fitness.ActivityService.entity.Activity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepo extends MongoRepository<Activity,String> {

    List<Activity> findByUserId(String userId);
}
