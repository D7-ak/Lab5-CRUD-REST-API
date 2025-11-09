package students.StudentsClass;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Students {
    private String id;
    private String name;
    private int age;
    private String degree;
    private double gpa;
}