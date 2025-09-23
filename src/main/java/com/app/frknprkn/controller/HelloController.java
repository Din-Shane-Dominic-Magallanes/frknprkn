package com.app.frknprkn.controller;

import com.app.frknprkn.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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
    public String secured(@AuthenticationPrincipal UserPrincipal principal) {
        return "If you see this then, you are logged in as user " + principal.getEmail()
                + " User ID: " + principal.getUserId();
    }

}
