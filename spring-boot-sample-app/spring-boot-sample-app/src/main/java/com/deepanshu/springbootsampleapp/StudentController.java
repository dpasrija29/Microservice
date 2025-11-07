package com.deepanshu.springbootsampleapp;

import org.springframework.web.bind.annotation.*;

@RequestMapping("/students")
@RestController
public class StudentController {
    /*@RequestMapping(value="/students",method = RequestMethod.GET)*/
    @GetMapping
    public String getStudents(){
        return "GetMethod";
    }
    @PostMapping
   /* @RequestMapping(value="/students",method = RequestMethod.POST)*/
    public String createStudent(){
        return "Post";
    }
    /*@RequestMapping(value="/students",method = RequestMethod.PUT)*/
    @PutMapping
    public String updateStudent(){
        return "UpdateMethod";
    }
   /* @RequestMapping(value="/students",method = RequestMethod.DELETE)*/
    @DeleteMapping
    public String deleteStudent(){
        return "DeleteMethod";
    }
}
