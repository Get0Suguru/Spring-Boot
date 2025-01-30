package com.example.thymeleaf_basics.controller;


import com.example.thymeleaf_basics.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Arrays;
import java.util.List;

@Controller                     // controller do a lot bts
public class Controller2 {

    @GetMapping("/property_var")
    public String propertyVar(){
        return "propertyVariable";
    }

    Employee emp3 = new Employee("sweety", 828323, 2000);

    @GetMapping("/conditional")
    public String learnConditional(Model model){
        model.addAttribute("empObj", emp3);
        return "conditional";
    }

    @GetMapping("/switch")
    public String learnSwitch(Model model){
        model.addAttribute("empObj", emp3);
        return "switch";

//        or pass the name u like
    }

    @GetMapping("/looping")
    public String loopBaby(Model model){
        List<Employee> employees = Arrays.asList(
                new Employee("ritu", 902904, 6969),
                new Employee("palak", 385334, 34343),
                new Employee("ritik", 2343532, 3423424),
                new Employee("kartik", 343535, 53535),
                new Employee("naresh", 34353, 342342)
        );
        model.addAttribute("empList", employees);
        return "looping";
    }



}
