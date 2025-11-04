package ua.edu.nuos.lecture10.contoller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ua.edu.nuos.lecture10.dto.CalculatorForm;
import ua.edu.nuos.lecture10.service.CalculatorService;

@Controller
@AllArgsConstructor
public class CalculatorController {

    private final CalculatorService calculatorService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("form", new CalculatorForm());
        return "index";
    }

    @PostMapping("/calculate")
    public String calculate(@Valid @ModelAttribute("form") CalculatorForm form,
                            BindingResult bindingResult,
                            Model model,
                            @RequestParam(required = false) String operation) {
        if (operation != null) {
            form.setOperation(operation);
        }

        if (bindingResult.hasErrors()) {
            form.setResult("Error: Invalid input");
            model.addAttribute("form", form);
            return "index";
        }

        String result = calculatorService.calculate(form.getOperation(), form.getLeft(), form.getRight());
        form.setResult(result);
        model.addAttribute("form", form);
        if ("clear".equals(operation)) {
            form.setLeft("");
            form.setRight("");
        }
        return "index";
    }
}
