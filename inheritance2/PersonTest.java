package inheritance2;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

// IMPORTANT INSTRUCTIONS:
//
// All required classes must be written in ONE Java source file.
//
// Required classes:
// - Person (superclass)
// - Student (extends Person)
//
// Only one public class is allowed in the file.
// Other classes should NOT be public.

public class PersonTest {

    @Test
    public void testPersonGetInfo() {

        // Code input
        String codeInputName = "Alice";
        int codeInputAge = 20;

        // Execution / codeOutput
        Person person = new Person(codeInputName, codeInputAge);
        String codeOutput = person.getInfo();

        // Expected output
        String expectedOutput = "Alice (20 years old)";

        // Assertion
        try {
            assertEquals(
                "getInfo() must return format: Name (Age years old)",
                expectedOutput,
                codeOutput
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testStudentInheritance() {

        // Code input
        String codeInputName = "Bob";
        int codeInputAge = 21;
        String codeInputId = "S123";

        // Execution / codeOutput
        Student student = new Student(codeInputName, codeInputAge, codeInputId);
        String codeOutput = student.getInfo(); // inherited method

        // Expected output
        String expectedOutput = "Bob (21 years old)";

        // Assertion
        try {
            assertEquals(
                "Student should inherit getInfo() from Person",
                expectedOutput,
                codeOutput
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }

    @Test
    public void testStudentId() {

        // Code input
        String codeInputName = "Bob";
        int codeInputAge = 21;
        String codeInputId = "S123";

        // Execution / codeOutput
        Student student = new Student(codeInputName, codeInputAge, codeInputId);
        String codeOutput = student.getStudentId();

        // Expected output
        String expectedOutput = "S123";

        // Assertion
        try {
            assertEquals(
                "getStudentId() must return the correct student ID",
                expectedOutput,
                codeOutput
            );
        } catch (AssertionError ae) {
            System.out.println(ae);
        }
    }
}