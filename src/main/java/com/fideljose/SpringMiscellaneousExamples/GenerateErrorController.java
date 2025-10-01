package com.fideljose.SpringMiscellaneousExamples;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/error")
public class GenerateErrorController {

    @GetMapping
    @RequestMapping("/{id}")
    public String doResponse(@PathVariable Integer id){
        if(id < 1){
            String ids = null;
            ids.toString();
        }

        return "All right";
    }
}
