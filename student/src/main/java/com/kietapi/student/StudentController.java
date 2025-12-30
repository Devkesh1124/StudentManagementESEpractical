package com.kietapi.student;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    private List<Student> std=new ArrayList<>();
    @GetMapping
    public List<Student> getAll(){
        return std;
    }
    @PostMapping
    public String addStudent(@RequestBody Student st){
        std.add(st);
        return "Added student ";
    }
    @PutMapping( "/{roll}")
    public String updateIte(@PathVariable int roll,@RequestBody Student updatestudent){
        for(Student stds:std){
            if(stds.getRoll()==roll){
                stds.setName(updatestudent.getName());
                stds.setBranch(updatestudent.getBranch());
                return "Student updated";
            }
        }
        return "Student Data Not Updated";
    }
    @DeleteMapping("/{roll}")
    public String deletestudent(@PathVariable int roll){
        boolean removed=std.removeIf( st-> st.getRoll()==roll);
        if(removed){
            return"Student deleted successfully";
        } else{
            return "student not deleted successfully";
        }
    }

}
