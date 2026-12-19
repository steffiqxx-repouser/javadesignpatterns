package com.example.pattern;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

class CompositePatternTest {

    private String captureOutput(Runnable action) {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(output));
            action.run();
        } finally {
            System.setOut(original);
        }

        return output.toString();
    }

    @Test
    void developerPrintsNameAndPosition() {
        Employee developer = new Developer("Rahul", "Java Developer");

        String output = captureOutput(developer::showDetails);

        assertTrue(output.contains("Employee: Rahul, Position: Java Developer"));
    }

    @Test
    void managerPrintsNameAndChildEmployees() {
        Manager manager = new Manager("John");
        manager.addEmployee(new Developer("Rahul", "Java Developer"));
        manager.addEmployee(new Developer("Amit", "Frontend Developer"));

        String output = captureOutput(manager::showDetails);

        assertTrue(output.contains("Manager: John"));
        assertTrue(output.contains("Employee: Rahul, Position: Java Developer"));
        assertTrue(output.contains("Employee: Amit, Position: Frontend Developer"));
    }

    @Test
    void managerCanRemoveEmployee() {
        Manager manager = new Manager("John");
        Employee removed = new Developer("Rahul", "Java Developer");
        manager.addEmployee(removed);
        manager.removeEmployee(removed);

        String output = captureOutput(manager::showDetails);

        assertTrue(output.contains("Manager: John"));
        assertTrue(!output.contains("Rahul"));
    }

    @Test
    void managerCanContainAnotherManager() {
        Manager projectManager = new Manager("David");
        Manager teamLead = new Manager("John");
        teamLead.addEmployee(new Developer("Rahul", "Java Developer"));
        projectManager.addEmployee(teamLead);

        String output = captureOutput(projectManager::showDetails);

        assertTrue(output.contains("Manager: David"));
        assertTrue(output.contains("Manager: John"));
        assertTrue(output.contains("Rahul"));
    }

    @Test
    void mainRunsCompositeDemo() {
        String output = captureOutput(() -> Main.main(new String[0]));

        assertTrue(output.contains("Manager: David"));
        assertTrue(output.contains("Manager: John"));
        assertTrue(output.contains("Rahul"));
        assertTrue(output.contains("Priya"));
    }
}
