package td.tdspring.Validator;

import org.springframework.stereotype.Component;
import td.tdspring.Entity.StudentEntity;

import java.util.List;

@Component
public class StudentValidator {
    public void validateStudent(List<StudentEntity> students) {
        for (StudentEntity s : students) {
            if (s.getReference() == null || s.getReference().isBlank()) {
                throw new IllegalArgumentException("Reference cannot be null or blank");
            }
            if (s.getFirstName() == null || s.getFirstName().isBlank()) {
                throw new IllegalArgumentException("FirstName cannot be null or blank");
            }
            if (s.getLastName() == null || s.getLastName().isBlank()) {
                throw new IllegalArgumentException("LastName cannot be null or blank");
            }
        }
    }
    public void validateAcceptHeader(String accept) {
        if (accept == null){
            throw new IllegalArgumentException("Header Accept requis");
        }
        if (!accept.equals("text/plain") && !accept.equals("application/json")){
            throw new UnsupportedOperationException("Format of accept header is not supported");
        }
    }
}

