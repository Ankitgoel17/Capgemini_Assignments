package com.example.thymeleaf.Controller;

import com.example.thymeleaf.Model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {
    @GetMapping("/variable-expression")
    public String variableExpression(Model model){
         User user=new User("ankit@gmail.com","Ankit","Admin","Male");
         model.addAttribute("User",user);
         return "variable-expression";
    }
    //handler method to handle the selection expressions
    @GetMapping("/selection-expression")
    public String selectionExpression(Model model){
        User user=new User("ankush@gmail.com","ankush","Developer","Male");
        model.addAttribute("user",user);
        return "selection-expression";
    }
    //handler method to handle message expressions
    @GetMapping("/message-expressions")
    public String messageExpression(){
        return "message-expression";
    }
    //handler method to handle link expressions
    @GetMapping("/link-expression")
    public String linkExpression(Model model){
        model.addAttribute("id",1)   ;
        return "link-expression";
    }
    //handler method to handle the fragment expressions

    @GetMapping("/fragment-expression")
    public String fragmentExpression(){
        return "fragment-expression";
    }

}
