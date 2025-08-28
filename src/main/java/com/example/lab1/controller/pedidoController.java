package com.example.lab1.controller;

import com.example.lab1.Beans.Pedido;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class pedidoController {
    @GetMapping(value="/pedido/registrar")
    public String registrar() {
        return "registro";
    }

    @PostMapping(value="/pedido/guardar")
    public String guardar(@ModelAttribute Pedido pedido,
                          @RequestParam List<String> producto,
                          @RequestParam List<String> opcionesAdicionales,
                          Model model) {

        pedido.setProductos(producto);
        pedido.setOpcionesAdicionales(opcionesAdicionales);
        double total = calcularTotal(pedido);

        // Pasamos el pedido y el total a la vista resumen
        model.addAttribute("pedido", pedido);
        model.addAttribute("total", total);

        return "resumen";
    }

    @PostMapping(value="/pedido/calificar")
    public String calificar(){
        return "calificacion";
    }

    @PostMapping(value="/pedido/enviar")
    public String enviar(){
        return "redirect:/pedido/registrar";
    }

    private double calcularTotal(Pedido pedido) {
        double total = 0.0;
        // Asignamos precios ficticios (puedes mejorar esto con un mapa o base de datos)
        double precioCafe = 3.0;
        double precioTe = 2.5;
        double precioPostre = 2.0;

        // Calcular el precio de cada producto
        for (String producto : pedido.getProductos()) {
            if ("cafe".equals(producto)) {
                total += precioCafe * pedido.getCantidad();
            } else if ("te".equals(producto)) {
                total += precioTe * pedido.getCantidad();
            } else if ("postre".equals(producto)) {
                total += precioPostre * pedido.getCantidad();
            }
        }

        // Puedes agregar cálculo para las opciones adicionales, por ejemplo:
        if (pedido.getOpcionesAdicionales().contains("leche_vegetal")) {
            total += 0.5; // Añadir un costo extra por leche vegetal
        }
        if (pedido.getOpcionesAdicionales().contains("sin_azucar")) {
            total += 0.3; // Añadir un costo extra por sin azúcar
        }

        return total;
    }
}
