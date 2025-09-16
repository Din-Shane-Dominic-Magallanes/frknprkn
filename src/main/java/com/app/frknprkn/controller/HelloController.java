package com.app.frknprkn.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

 /*
 * THIS IS A TEST CONTROLLER
 * */

@RestController
@RequiredArgsConstructor
public class HelloController {

    @GetMapping("/")
    public String greeting() {
        return "Hello World!";
    }

    @GetMapping("/v1/secured")
    public String secured() {
        return "If you see this then, you are logged in";
    }

}
