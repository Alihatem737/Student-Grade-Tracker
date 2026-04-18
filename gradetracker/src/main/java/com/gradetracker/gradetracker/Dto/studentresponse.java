package com.gradetracker.gradetracker.Dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;


@Data
@Builder
public class studentresponse {




    public Long id;
    public String name;
    public Double grade;
    public LocalDateTime createdAt;
}
