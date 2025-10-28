package com.example.springmvc.sprngWeb.controllers;


import com.example.springmvc.sprngWeb.dao.PersonDAO;
import com.example.springmvc.sprngWeb.models.Person;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/people")
public class PeopleController {

    private final PersonDAO personDAO;

    @Autowired
    public PeopleController(PersonDAO personDAO) {
        this.personDAO = personDAO;
    }

    @GetMapping()        //получим всех людей из DAO и передадим на отображение в представление
    public String index(Model model) {
        model.addAttribute("people", personDAO.index());
        return "people/index";
    }

    @GetMapping("/{id}")    //получим одного человека из DAO и передадим на отображение в представление
    public String show(@PathVariable("id") int id, Model model) {
        model.addAttribute("person", personDAO.show(id));
        return "people/show";
    }

    @GetMapping("/new")
    public String newPeople(Model model) {
        model.addAttribute("person", new Person());
        return "people/new";
    }

    @PostMapping()
    public String create(@ModelAttribute("person") @Valid Person person,  // @Valid аннотация указывает что обьект должен проходить валидацию указанную в классе этого обьекта
                         BindingResult bindingResult) {  // собирает все ошибки при вводе с формы в bindingResult (спец класс для этого)
        if (bindingResult.hasErrors()){  // есди есть ошибки возвращ форму для создания нового person
            return "people/new";
        }

        personDAO.save(person);
        return "redirect:/people";     // redirect - перейдет на страницу /people
    }

    @GetMapping("/{id}/edit")
    public String edit(Model model, @PathVariable("id") int id) {
        model.addAttribute("person", personDAO.show(id));
        return "people/edit";

    }
    @PatchMapping("/{id}")
    public String update(@ModelAttribute("person") @Valid Person person,
                         BindingResult bindingResult,@PathVariable("id") int id){
        if(bindingResult.hasErrors()){
            return "people/edit";
        }

        personDAO.update(id, person);
        return "redirect:/people";
    }
    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") int id){
        personDAO.delete(id);
        return "redirect:/people";

    }

}
