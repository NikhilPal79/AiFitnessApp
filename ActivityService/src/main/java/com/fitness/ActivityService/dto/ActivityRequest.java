package com.fitness.ActivityService.dto;

import com.fitness.ActivityService.entity.ActivityType;
import lombok.Data;

import java.util.Map;

@Data
public class ActivityRequest {

    private String userId;
    private ActivityType type;
    private Integer duration;
    private Integer caloriesBurned;
    private String startTime;
    private Map<String, Object> additionalMetrics;


}
