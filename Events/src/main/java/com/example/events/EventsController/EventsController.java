package com.example.events.EventsController;

import com.example.events.ApiController.ApiResponse;
import com.example.events.EventsModel.Events;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/events")
public class EventsController {
    ArrayList<Events> events = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Events event){
        event.setStartDate(LocalDateTime.now());
        this.events.add(event);
        return new ApiResponse("event added successfully");
    }
    @GetMapping("/get")
    public ArrayList<Events> getEvents(){
        return this.events;
    }

    @PutMapping("update/{index}")
    public ApiResponse updateEvent(@PathVariable int index,@RequestBody Events event){
        event.setStartDate(LocalDateTime.now());
        this.events.set(index,event);
        return new ApiResponse("updated successfully");
    }

    @DeleteMapping("delete/{index}")
    public ApiResponse deleteEvent(@PathVariable int index){
        this.events.remove(index);
        return new ApiResponse("event deleted successfully");
    }

    @PutMapping("/change-capacity/{index}/{newcap}")
    public ApiResponse updateCap(@PathVariable int index, @PathVariable int newcap){
        this.events.get(index).setCapacity(newcap);
        return new ApiResponse("capacity updated successfully");
    }

    @GetMapping("/get-by-id/{id}")
    public Events getById(@PathVariable String id){
        for (Events e :this.events){
            if(e.getId().equalsIgnoreCase(id)){
                return e;
            }
        }
        return null;
    }
}
