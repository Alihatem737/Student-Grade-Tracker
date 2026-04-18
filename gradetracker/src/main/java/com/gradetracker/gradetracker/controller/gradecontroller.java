package com.gradetracker.gradetracker.controller;


import com.gradetracker.gradetracker.Dto.studentrequest;
import com.gradetracker.gradetracker.Dto.studentresponse;
import com.gradetracker.gradetracker.service.studentservice;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class gradecontroller {


    @Autowired
    private studentservice service;


    @PostMapping(path = "/add-student")
    public studentresponse addstudent (@RequestBody studentrequest request){
        return this.service.addstudent(request);
    }



    @GetMapping(path = "/getallstudent")
    public List<studentresponse> getallstudents(){
        return this.service.getallstudents();
    }


    @DeleteMapping (path = "/delete/{id}")
    public void deletestudent(@PathVariable Long id){
        this.service.deletestudent(id);
    }



}
