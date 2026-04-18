package com.gradetracker.gradetracker.service;

import com.gradetracker.gradetracker.Dto.studentrequest;
import com.gradetracker.gradetracker.Dto.studentresponse;
import com.gradetracker.gradetracker.entity.studententity;

import java.util.List;

public interface studentservice  {



    List<studentresponse> getallstudents();

    studentresponse addstudent(studentrequest student );


    void deletestudent(Long id);
}
