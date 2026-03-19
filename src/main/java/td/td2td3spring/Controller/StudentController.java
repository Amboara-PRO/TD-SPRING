package td.td2td3spring.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import td.td2td3spring.Entity.StudentEntity;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private List<StudentEntity> students = new ArrayList<>();

    @GetMapping("/welcome")
    public String welcome(@RequestParam String name){
        return "Welcome " + name;
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody List<StudentEntity> newStudent){
        students.addAll(newStudent);
        String result = "";
        for (StudentEntity studentEntity : students) {
            result += studentEntity.getFirstName() + " " + studentEntity.getLastName() + "\n";
        }
        return result;
    }

    @GetMapping("/students")
    public String getStudents(@RequestHeader(value = "Accept", required = false) String accept){
        if (accept == null || accept.equals("text/plain")) {
            String result = "";
            for (StudentEntity studentEntity : students) {
                result += studentEntity.getFirstName() + " " + studentEntity.getLastName() + "\n";
            }
            return result;
        } else {
            return "Format non supporté";
        }
    }
}
