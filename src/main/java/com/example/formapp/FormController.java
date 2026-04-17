package com.example.formapp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
public class FormController {
    @GetMapping("/home")
    public ModelAndView home(){
        ModelAndView mv = new ModelAndView("index");

        String title1 = "To-do List";
        String pText1 = "example";
        String name1 = "Miguel";

        List<String> usersList = new ArrayList<String>();
        usersList.add("Jhon");
        usersList.add("Mary");
        usersList.add("Clark");
        usersList.add("Barry");
        usersList.add("Mark");
        usersList.add("James");

        mv.addObject("title",title1);
        mv.addObject("pText",pText1);
        mv.addObject("name",name1);
        mv.addObject("users",usersList);

        return mv;
    }

    @PostMapping("/form")
    public ModelAndView form(String email){
        ModelAndView mv = new ModelAndView("form");
        mv.addObject("email",email);
        System.out.println(email);
        return mv;
    }
}
