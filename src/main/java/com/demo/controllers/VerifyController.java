package com.demo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.demo.utils.JwtUtil;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/auth")
public class VerifyController {

    @GetMapping("/verify")
    @ResponseBody
    public ResponseEntity<?> verify(@RequestHeader(name = "Authorization", required = false) String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String token = authHeader.substring("Bearer ".length());
        if (!JwtUtil.verifyToken(token)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String subject = JwtUtil.getSubject(token);
        Map<String, Object> resp = new HashMap<>();
        resp.put("valid", true);
        resp.put("sub", subject);
        return ResponseEntity.ok(resp);
    }
}





