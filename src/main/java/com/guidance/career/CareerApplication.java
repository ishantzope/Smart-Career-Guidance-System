package com.guidance.career;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class CareerApplication {

    public static void main(String[] args) {
        SpringApplication.run(CareerApplication.class, args);
    }

    @EventListener({ApplicationReadyEvent.class})
    public void openBrowserOnReady() {
        String url = "http://localhost:8085/login.html";
        System.out.println("\n\n=======================================================");
        System.out.println("  APPLICATION READY!");
        System.out.println("  Click here to open: " + url + "  ");
        System.out.println("=======================================================\n\n");
        try {
            Runtime.getRuntime().exec("cmd /c start " + url);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
