package com.example.micro.activityService.Service;

import com.example.micro.activityService.Dto.ActivityRequest;
import com.example.micro.activityService.Dto.ActivityResponse;
import com.example.micro.activityService.Repository.ActivityRepository;
import com.example.micro.activityService.model.Activity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActivityService {


    private final ActivityRepository repository;

    public ActivityResponse trackActivity(ActivityRequest request) {
        Activity  activity = Activity.builder()
                .userId(request.getUserId())
                .type(request.getType())
                .duration(request.getDuration())
                .startTime(request.getStartTime())
                .additionalMetrics(request.getAdditionalMetrics())
                .build();
        Activity saved = repository.save(activity);
        return  mapToResponse(saved);

    }

    private  ActivityResponse mapToResponse(Activity  activity){
        ActivityResponse response = new ActivityResponse();
        response.setId(activity.getId());
        response.setType(activity.getType());
        response.setDuration(activity.getDuration());
        response.setCreateAt(activity.getCreateAt());
        response.setCalories(activity.getCalories());
        response.setAdditionalMetrics(activity.getAdditionalMetrics());
        response.setStartTime(response.getStartTime());
        response.setUpdateAt(activity.getUpdateAt());
        return  response;

    }
}
