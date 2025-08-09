package miumg.edu.gt.clase20250809.controllers;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hola")
public class holaController {

    @GetMapping
    public String hola() {
        return "hola";
    }
}
