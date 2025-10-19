package com.clase2.clase2springboot.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("api/hello")
public class HelloController {

    @GetMapping
    public String hello() {
        return "Hello World from Spring Boot";
    }

    @GetMapping("/name")
    public String hello(
            @RequestParam("nombre") String name,
            @RequestParam(value = "apellido", required = false, defaultValue = "Smith") String lastName) {
        return String.format("Hello %s,", name, lastName);
    }

    @GetMapping("/name2/{name}")
    public Map<String, Object> hello(@PathVariable("name") String name) {
        var value = String.format("Hello %s", name);
        return Map.of("nombre", value, "edad", 1, "activo", true);
    }

    @PostMapping
    public String postMethodName(@RequestBody String entity) {
        return "creando la entidad: " + entity;
    }

    @PutMapping
    public String putMethodName(@RequestBody String entity) {
        return " actualizando la entidad: " + entity;
    }

    @DeleteMapping("/{id}")
    public String deleteMethodName(@PathVariable("id") String id) {
        return " eliminando la entidad con id: " + id;
    }

}
