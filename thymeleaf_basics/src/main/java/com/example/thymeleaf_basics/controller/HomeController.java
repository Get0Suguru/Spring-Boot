package com.example.thymeleaf_basics.controller;

import com.example.thymeleaf_basics.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {


    Employee employee1 = new Employee("mukesh", 989713455, 2000);
    Employee employee2 = new Employee("Modi", 90908908, 2000);

//  Home page
    @GetMapping({"/","/home"})
    public String thymeleaf(Model model){
        model.addAttribute("name", "sex");
        return "sax";
    }

//  Selection page
    @GetMapping("/sel_var")
    public String shot_thymeleaf(Model model){
        model.addAttribute("employeeObj", employee2);
        return "selectionVariable";
    }

//   Link url page
    @GetMapping("/th_links")
    public String use_vari_links(Model model){
        model.addAttribute("id", 105);
        return "linkurl";
    }

// Link url but getting info from url
    @GetMapping("/emp/{eid}")
    @ResponseBody
    public String resp_basedon_id(@PathVariable("eid") String id){
        return "the employe id is: "+ id;
    }



}
