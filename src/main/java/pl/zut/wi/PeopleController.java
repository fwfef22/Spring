package pl.zut.wi;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PeopleController {

    private final PeopleService peopleService;

    public PeopleController(PeopleService peopleService) {
        this.peopleService = peopleService;
    }

    @GetMapping("/people")
    public String getPeople(Model model) {
        model.addAttribute("people", peopleService.getPeople());
        return "people";
    }

    @GetMapping("/people/{index}")
    public String getPerson(@PathVariable int index, Model model) {
        model.addAttribute("person", peopleService.getPerson(index));
        model.addAttribute("index", index);
        return "person";
    }

    @GetMapping("/people/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "add-person";
    }

    @PostMapping("/people/add")
    public String addPerson(@ModelAttribute Person person) {
        peopleService.addPerson(person);
        return "redirect:/people";
    }
}