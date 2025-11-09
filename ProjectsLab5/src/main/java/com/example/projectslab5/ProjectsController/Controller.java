package com.example.projectslab5.ProjectsController;

import com.example.projectslab5.ApiResponse.ApiResponse;
import com.example.projectslab5.ProjectsModel.Projects;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/projects")
public class Controller {
    ArrayList<Projects> projects = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse createProject(@RequestBody Projects project){
        this.projects.add(project);
        return new ApiResponse("project added successfully");
    }

    @GetMapping("/get")
    public ArrayList<Projects> getProjects(){
        return this.projects;
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateProject(@PathVariable int index,@RequestBody Projects project){
        this.projects.set(index,project);
        return new ApiResponse("updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteProject(@PathVariable int index){
        this.projects.remove(index);
        return new ApiResponse("deleted successfully");
    }

    @PutMapping("/update-status/{index}")
    public ApiResponse updateStatus(@PathVariable int index){
        this.projects.get(index).setStatus(!this.projects.get(index).isStatus());
        return new ApiResponse("status updated successfully");
    }

    @GetMapping("/get-by-title/{title}")
    public Projects getByTitle(@PathVariable String title){
        for(Projects p:this.projects){
            if(p.getTitle().equalsIgnoreCase(title)){
                return p;
            }
        }
        return null;
    }

    @GetMapping("/get-by-company-name/{compname}")
    public ArrayList<Projects> getByCompanyName(@PathVariable String compname){
        ArrayList<Projects> companyProjects = new ArrayList<>();
        for(Projects p:this.projects){
            if(p.getCompanyName().equalsIgnoreCase(compname)){
                companyProjects.add(p);
            }
        }
        return companyProjects;
    }
}
