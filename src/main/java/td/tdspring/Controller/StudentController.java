package td.tdspring.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import td.tdspring.Entity.StudentEntity;
import td.tdspring.Service.StudentService;
import td.tdspring.Validator.StudentValidator;

import java.util.List;

@RestController
public class StudentController {

    private StudentService studentService;
    private StudentValidator studentValidator;


    public StudentController(StudentService studentService, StudentValidator studentValidator) {
        this.studentService = studentService;
        this.studentValidator = studentValidator;
    }

    @PostMapping("/students")
    public ResponseEntity<?> createStudent(@RequestBody List<StudentEntity> newStudents) {
        try {
            studentValidator.validateStudent(newStudents);
            List<StudentEntity> result = studentService.addStudents(newStudents);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur serveur");
        }
    }

    @GetMapping("/students")
    public ResponseEntity<?> getStudents(
            @RequestHeader(value = "Accept", required = false) String accept) {

        try {
            studentValidator.validateAcceptHeader(accept);
            List<StudentEntity> students = studentService.getStudents();
            if (accept.equals("application/json")) {
                return ResponseEntity
                        .status(HttpStatus.OK)
                        .body(students);
            }
            String result = "";
            for (StudentEntity s : students) {
                result += s.getFirstName() + " " + s.getLastName() + "\n";
            }
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .header("Content-Type", "text/plain")
                    .body(result);
        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        } catch (UnsupportedOperationException e){
            return ResponseEntity
                    .status(HttpStatus.NOT_IMPLEMENTED)
                    .body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur serveur");
        }
    }
}
