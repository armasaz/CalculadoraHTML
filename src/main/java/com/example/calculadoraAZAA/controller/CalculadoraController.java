package com.example.calculadoraAZAA.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CalculadoraController {

    @GetMapping("/")
    public String mostrarCalculadora() {
        return "index"; // Carga index.html desde templates
    }

    @PostMapping("/calcular")
    public String procesarCalculo(
            @RequestParam String num1,
            @RequestParam String num2,
            @RequestParam String operacion,
            Model model) {

        String error = validarDatos(num1, num2, operacion);

        if (error != null) {
            model.addAttribute("error", error);
            return "index";
        }

        double n1 = Double.parseDouble(num1);
        double n2 = Double.parseDouble(num2);
        double resultado = 0;

        switch (operacion) {
            case "sumar":
                resultado = n1 + n2;
                break;
            case "restar":
                resultado = n1 - n2;
                break;
            case "multiplicar":
                resultado = n1 * n2;
                break;
            case "dividir":
                if (n2 == 0) {
                    model.addAttribute("error", "No se puede dividir entre 0.");
                    return "index";
                }
                resultado = n1 / n2;
                break;
        }

        model.addAttribute("num1", n1);
        model.addAttribute("num2", n2);
        model.addAttribute("operacion", operacion);
        model.addAttribute("resultado", resultado);
        model.addAttribute("operacionTexto", obtenerTextoOperacion(operacion));

        return "resultado";
    }

    private String validarDatos(String num1, String num2, String operacion) {
        if (num1 == null || num1.trim().isEmpty()) {
            return "El número 1 no puede estar vacío.";
        }
        if (num2 == null || num2.trim().isEmpty()) {
            return "El número 2 no puede estar vacío.";
        }

        String regex = "^-?\\d+(\\.\\d+)?$";
        if (!num1.matches(regex)) {
            return "Número 1 inválido. Solo se permiten números.";
        }
        if (!num2.matches(regex)) {
            return "Número 2 inválido. Solo se permiten números.";
        }

        return null;
    }

    private String obtenerTextoOperacion(String operacion) {
        switch (operacion) {
            case "sumar": return "Suma";
            case "restar": return "Resta";
            case "multiplicar": return "Multiplicación";
            case "dividir": return "División";
            default: return "Operación";
        }
    }
}