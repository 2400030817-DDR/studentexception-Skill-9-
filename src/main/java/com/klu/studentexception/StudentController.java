package com.klu.studentexception;

import java.util.*;

import org.springframework.web.bind.annotation.*;

import com.klu.studentexception.exception.*;
import com.klu.studentexception.model.Student;

@RestController
@RequestMapping("/student")
public class StudentController {

    List<Student> list = Arrays.asList(
            new Student(1,"Dharanidar"),
            new Student(2,"Kiran"),
            new Student(3,"Sita")
    );

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id){

        int sid;

        try{
            sid = Integer.parseInt(id);
        }catch(Exception e){
            throw new InvalidInputException("Student ID must be number");
        }

        return list.stream()
                .filter(x -> x.getId()==sid)
                .findFirst()
                .orElseThrow(() ->
                        new StudentNotFoundException("Student ID "+sid+" Not Found"));
    }
}