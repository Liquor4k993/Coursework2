package com.example.exam;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Главный класс приложения
 * Запускает Spring Boot приложение
 */
@SpringBootApplication  // Включает автоконфигурацию, сканирование компонентов и конфигурацию
public class ExamApplication {

    public static void main(String[] args) {
        // Запускаем Spring приложение
        SpringApplication.run(ExamApplication.class, args);

        System.out.println("==================================");
        System.out.println("Exam Application started!");
        System.out.println("Java questions: http://localhost:8080/exam/java");
        System.out.println("Math questions: http://localhost:8080/exam/math");
        System.out.println("Get exam: http://localhost:8080/exam/get/{amount}");
        System.out.println("==================================");
    }
}