package pl.edu.vistula.first_project_java_spring.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class HelloController {

    // Basic endpoint returning a raw string
    @GetMapping(value = "/")
    @ResponseBody
    public String hello() {
        return "Hello Vistula, in my first Spring controller.";
    }

    // Endpoint returning the HTML view with dynamic data
    @GetMapping("/greeting")
    public String greeting(@RequestParam(name="name", required=false, defaultValue="World") String name, Model model) {
        // Add the 'name' parameter to the model so the HTML can use it
        model.addAttribute("name", name);
        // Returns the name of the HTML file (greeting.html) to render
        return "greeting";
    }
}
