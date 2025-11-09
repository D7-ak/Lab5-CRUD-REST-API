package com.example.projectslab5.ProjectsModel;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Projects {
    private String id;
    private String title;
    private String description;
    private boolean status;
    private String companyName;
}
