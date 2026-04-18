package com.gradetracker.gradetracker.service;

import com.gradetracker.gradetracker.Dto.studentrequest;
import com.gradetracker.gradetracker.Dto.studentresponse;
import com.gradetracker.gradetracker.entity.studententity;
import com.gradetracker.gradetracker.repositry.graderepositry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;



@Service
public class studentserviceimpl implements studentservice{

    @Autowired
    private graderepositry graderepositry;


    @Override
    public studentresponse addstudent(studentrequest student){

        studententity newstudent = studententity.builder()
                .name(student.getName())
                .grade(student.getGrade())
                .build();


        studententity savedstudent = graderepositry.save(newstudent);


        return studentresponse.builder()
                .id(savedstudent.getId())
                .name(savedstudent.getName())
                .grade(savedstudent.getGrade())
                .createdAt(savedstudent.getCreatedAt())
                .build();
    }




    @Override
    public List<studentresponse>getallstudents(){

        List<studententity> students = graderepositry.findAll();
        List<studentresponse> studentlist = new ArrayList<>();


        for (studententity s : students) {
            studentlist.add(
                    studentresponse.builder()
                            .id(s.getId())
                            .name(s.getName())
                            .grade(s.getGrade())
                            .createdAt(s.getCreatedAt())
                            .build()
            );



        }
        return studentlist;

    }




    @Override
    public void deletestudent(Long id) {



        graderepositry.deleteById(id);

    }


}

