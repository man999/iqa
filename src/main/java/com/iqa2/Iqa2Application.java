package com.iqa2;

import com.iqa2.cli.CommandLineInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class Iqa2Application implements CommandLineRunner {

    private final CommandLineInterface commandLineInterface;

//    public Iqa2Application(CommandLineInterface commandLineInterface) {
//        this.commandLineInterface = commandLineInterface;
//    }

    public static void main(String[] args) throws InterruptedException {
        SpringApplication.run(Iqa2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("entry point");
        commandLineInterface.run();
    }
}
