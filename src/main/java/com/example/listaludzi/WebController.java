package com.example.listaludzi;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController{
    private final PersonService ps;

    public WebController(PersonService ps){
        this.ps=ps;
    }

    @GetMapping("/")
    public String listPeople(Model model){
        model.addAttribute("people", ps.getPeople());
        return "list";
    }

    @GetMapping("/add")
    public String addPersonForm(Model model){
        model.addAttribute("person", new Person());
        return "add";
    }

    @PostMapping("/add")
    public String addPersonSubmit(@ModelAttribute Person person){
        ps.addPerson(person);
        return "redirect:/";
    }
    
    @GetMapping("/person/{index}")
    public String showPerson(@PathVariable int index, Model model){
        model.addAttribute("person", ps.getPerson(index));
        model.addAttribute("index", index);
        return "person";
    }
}