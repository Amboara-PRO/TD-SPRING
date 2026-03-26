package td.tdspring.Service;

import org.springframework.stereotype.Service;
import td.tdspring.Entity.StudentEntity;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private List<StudentEntity> students = new ArrayList<>();

    public List<StudentEntity> getStudents() {
        return students;
    }

    public void setStudents(List<StudentEntity> students) {
        this.students = students;
    }

    public List<StudentEntity> addStudents(List<StudentEntity> newStudents) {
        students.addAll(newStudents);
        return students;
    }
}
