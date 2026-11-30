package pl.edu.zut.kj46554;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonController {
    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/")
    public String getPeople(Model model) {
        model.addAttribute("peopleData", personService.getPeople());
        return "people";
    }

    @GetMapping("/person/{id}")
    public String getPerson(@PathVariable int id, Model model) {
        model.addAttribute("id", id);
        model.addAttribute("person", personService.getPerson(id));
        return "person";
    }
    @GetMapping("/add")
    public String addPersonForm(Model model) {
        model.addAttribute("person", new Person());
        return "add";
    }

    @PostMapping("/add")
    public String addPerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/";
    }

}