package students.StudentsController;

import org.springframework.web.bind.annotation.*;
import students.ApiResponse.ApiResponse;
import students.StudentsClass.Students;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/students")
public class StudentsController {
    ArrayList<Students> students = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse createStudent(@RequestBody Students student){
        students.add(student);
        return new ApiResponse("student added successfully");
    }

    @GetMapping("/get")
    public ArrayList<Students> getStudents(){
        return students;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateStudent(@PathVariable int index, @RequestBody Students student){
        students.set(index,student);
        return new ApiResponse("updated successfully");
    }

    @DeleteMapping("delete/{index}")
    public ApiResponse deleteStudent(@PathVariable int index){
        students.remove(index);
        return new ApiResponse("deleted successfully");
    }

    @GetMapping("/get-category/{index}")
    public ApiResponse getCategory(@PathVariable int index){
        if(this.students.get(index).getGpa()>3.5){
            return new ApiResponse("First class");
        }
        else if(this.students.get(index).getGpa()>3){
            return new ApiResponse("Seconde class");
        }
        else return new ApiResponse("third class");
    }

    @GetMapping("get-abv-avg")
    public ArrayList<Students> getAboveAverage(){
        ArrayList<Students> abvAvg = new ArrayList<>();
        double avg =0;
        for(Students s : this.students){
            avg+=s.getGpa();
        }
        avg /= this.students.size();
        for(Students s:this.students){
            if(s.getGpa()>avg){
                abvAvg.add(s);
            }
        }
        return abvAvg;
    }

}
