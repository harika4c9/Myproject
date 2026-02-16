package com.example.RevHireproject;

import java.util.Scanner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main{
	
	private static final Logger logger = LogManager.getLogger(Main.class);

    private view userConsole = new view();
    private Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        logger.info("RevHire application started");
        new Main().start();
    }


    public void start() {
        while (true) {
            System.out.println("\n--- REVHIRE MAIN MENU ---");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Forgot Password");
            System.out.println("4. Exit System");
            System.out.println("Please choose enter for the action required: ");

            int choice = scanner.nextInt();
            logger.debug("User selected menu option: {}", choice);
            switch (choice) {
                case 1: 
               logger.info("Navigating to Login Menu");
                userConsole.displayLoginMenu();
                break;
                case 2:
               logger.info("Navigating to Register Menu");
                userConsole.displayRegisterMenu();
                break;
                case 3:
                logger.info("Navigating to Forgot Password Menu");
                userConsole.displayForgotPasswordMenu();
                break;
                case 4: 
                	logger.info("Application shutdown initiated");
                    System.out.println("Shutting down...");
                    return; // Returns to App.java which then finishes
                default: 
                	logger.warn("Invalid menu choice entered: {}", choice);
                    System.out.println("Invalid choice.");
            }
        }
    }
}