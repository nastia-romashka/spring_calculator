package ru.neoflex.practice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.neoflex.practice.service.CalcService;


@RestController
@RequiredArgsConstructor
public class CalcController {
    private final CalcService calcService;


    @GetMapping("/plus/{a}/{b}")
    public Integer plus(@PathVariable("a") Integer a, @PathVariable("b") Integer b) {
        return calcService.plus(a, b);
    }

    @GetMapping("/minus/{a}/{b}")
    public Integer minus(@PathVariable("a") Integer a, @PathVariable("b") Integer b) {
        return calcService.minus(a, b);
    }
}