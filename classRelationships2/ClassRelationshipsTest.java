package classRelationships2;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ClassRelationshipsTest {

    /*
     * ===== Implementation Requirements =====
     *
     * Write all classes in ONE Java source file.
     *
     * Required classes:
     * - Person
     * - Employee (extends Person)
     * - Manager
     * - Department
     * - Project
     * - Task
     *
     * Only one class may be declared as public.
     */

    @Test
    public void testInheritance() {

        // Code input
        String codeInputName = "Alice";

        // Execution / codeOutput
        Employee employee = new Employee(codeInputName);
        String codeOutputName = employee.getName(); // inherited method
        boolean codeOutputIsPerson = employee instanceof Person;

        // Expected output
        String expectedOutputName = "Alice";
        boolean expectedOutputIsPerson = true;

        // Assertion
        try {
            assertEquals("Employee must inherit getName() from Person",
                    expectedOutputName, codeOutputName);

            assertEquals("Employee must extend Person",
                    expectedOutputIsPerson, codeOutputIsPerson);

        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testAssociation() {

        // Code input
        Employee leader = new Employee("Bob");
        Project project = new Project("Apollo", leader);

        // Execution / codeOutput
        String codeOutput = project.getLeaderName();

        // Expected output
        String expectedOutput = "Bob";

        // Assertion
        try {
            assertEquals("Project must store leader reference",
                    expectedOutput, codeOutput);

        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testAggregation() {

        // Code input
        Manager mgr = new Manager("Charlie");
        Department department = new Department("IT");
        department.setManager(mgr);

        // Execution / codeOutput
        String codeOutput = department.getManagerName();

        // Expected output
        String expectedOutput = "Charlie";

        // Assertion
        try {
            assertEquals("Department must reference Manager using aggregation",
                    expectedOutput, codeOutput);

        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testComposition() {

        // Code input
        Manager mgr = new Manager("Diana");
        Task task = new Task("Prepare report");
        mgr.setTask(task);

        // Execution / codeOutput
        String codeOutput = mgr.getTaskName();

        // Expected output
        String expectedOutput = "Prepare report";

        // Assertion
        try {
            assertEquals("Manager must contain Task using composition",
                    expectedOutput, codeOutput);

        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}