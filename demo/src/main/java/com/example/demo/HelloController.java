package com.example.demo;

import org.apache.logging.log4j.util.PerformanceSensitive;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String hello(){
        return "Hello World";
    }

    @GetMapping("/greet/{name}")
    public String greet(@PathVariable String name){
        return "Hello "+name+"!";
    }

    @GetMapping("/add")
    public String add(@RequestParam int a, @RequestParam int b) {
        return String.valueOf(a + b);
    }

    @GetMapping("/product")
    public Product getProduct() {
        return new Product(1, "Laptop", 999.99);
    }

    @PostMapping("/product")
    public String createProduct(@RequestBody Product product) {
        return "Created: " + product.getName() + " at $" + product.getPrice();
    }

    @GetMapping("/student")
    public Student getStudent() {
        Student s = new Student();
        s.setId(1);
        s.setName("Subodh");
        s.setScore(95);
        s.setEmail("s@gmail.com");
        return s;
    }

    @PostMapping("/student")
    public String createStudent(@RequestBody Student student){
        return "Enrolled: " + student.getName() + " with score" + student.getScore();
    }

    @GetMapping("/student/score")
    public String getStudentScore(@RequestParam int score) {
        if(score > 80){
            return "Eligible";
        }
        else return "Uneligible";
    }

    @GetMapping("/student/grade")
    public String getStudentGrade(@RequestParam int grade) {
        if(grade > 90){
            return "A";
        }
        else if (grade > 80){
            return "B";
        }
        else if (grade > 70){
            return "C";
        }
        else if (grade > 60){
            return "D";
        }
        return "Unknown";
    }

    @PostMapping("/grade")
    public String getGrade(@RequestBody Student student) {
        int score = student.getScore();
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "F";
    }
}
