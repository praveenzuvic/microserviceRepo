package com.example.micro.activityService.Dto;

import com.example.micro.activityService.model.Activitytype;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.Map;

@Data

public class ActivityRequest {

    private String userId;
    private Activitytype  type;

    private Integer duration;
    private Integer calories;
    private LocalDateTime startTime;

    private Map<String,Object> additionalMetrics;
}
