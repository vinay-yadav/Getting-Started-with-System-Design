package com.vinay.splitwise;

import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import com.vinay.splitwise.command.CommandExecutor;

@SpringBootApplication
@EnableJpaAuditing 
public class SplitwiseApplication implements CommandLineRunner {
    private CommandExecutor commandExecutor;
    private Scanner sc = new Scanner(System.in);

    public SplitwiseApplication() {
        commandExecutor = new CommandExecutor();
    }

    @Override
    public void run(String... args) throws Exception {
        while (true) {
            String input = sc.nextLine();
            commandExecutor.execute(input);
        }
        
    }

	public static void main(String[] args) {
		SpringApplication.run(SplitwiseApplication.class, args);
	}

}
