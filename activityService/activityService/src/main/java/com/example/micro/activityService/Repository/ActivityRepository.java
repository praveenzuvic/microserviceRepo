package com.example.micro.activityService.Repository;

import com.example.micro.activityService.model.Activity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ActivityRepository  extends MongoRepository<Activity,String> {
}
