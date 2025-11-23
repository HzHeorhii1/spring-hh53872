package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonController {
    private final PersonService personService;

    @Autowired
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/people";
    }

    @GetMapping("/people")
    public String getPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people-list";
    }

    @GetMapping("/people/{index}")
    public String getPerson(@PathVariable int index, Model model) {
        var person = personService.getPerson(index);
        if (person.isPresent()) {
            model.addAttribute("person", person.get());
            model.addAttribute("index", index);
            return "person-details";
        }
        return "redirect:/people";
    }

    @GetMapping("/people/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    @PostMapping("/people/add")
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}

