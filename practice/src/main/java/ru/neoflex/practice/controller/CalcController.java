package ru.neoflex.practice.controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class CalcController {

    @GetMapping("/plus/{a}/{b}")
    public Integer plus(@PathVariable("a") Integer a, @PathVariable("b") Integer b) {
        return a + b;
    }

    @GetMapping("/minus/{a}/{b}")
    public Integer minus(@PathVariable("a") Integer a, @PathVariable("b") Integer b) {
        return a - b;
    }
}