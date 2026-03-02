package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MainController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/calculator")
    public String calcPage() {
        return "calculator";
    }

    @PostMapping("/calculate")
    public String doCalc(@RequestParam double n1,
                         @RequestParam double n2,
                         @RequestParam String op, Model model) {
        double res = switch(op) {
            case "add" -> n1 + n2;
            case "sub" -> n1 - n2;
            case "mul" -> n1 * n2;
            case "div" -> n2 != 0 ? n1 / n2 : 0;
            default -> 0;
        };
        model.addAttribute("result", "Результат калькулятора: " + res);
        return "result";
    }

    @GetMapping("/converter")
    public String convPage() {
        return "converter";
    }

    @PostMapping("/convert")
    public String doConvert(@RequestParam double amount,
                            @RequestParam String from,
                            @RequestParam String to, Model model) {
        double inUsd = switch(from) {
            case "EUR" -> amount / 0.9;
            case "RUB" -> amount / 90;
            default -> amount;
        };
        double res = switch(to) {
            case "EUR" -> inUsd * 0.9;
            case "RUB" -> inUsd * 90;
            default -> inUsd;
        };
        model.addAttribute("result", "Итог конвертации: " + String.format("%.2f", res) + " " + to);
        return "result";
    }
}