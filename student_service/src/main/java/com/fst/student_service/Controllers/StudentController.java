package com.fst.student_service.Controllers;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @GetMapping("/my-port")
    public int getPort(@Value("${server.port}") int port) {
        return port;
    }
}