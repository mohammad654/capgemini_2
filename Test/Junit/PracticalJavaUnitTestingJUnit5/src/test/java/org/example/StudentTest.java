package org.example;

import org.example.student_junit.Student;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class StudentTest {
    private String environment = "Dev";

    @Test
    @DisplayName("<<Simple name>>")
//    @Disabled //skipped ignore
    void simple_test() {
        // Set up | Given | Arrange
        Student student = new Student();
        // Execute | When | Act
        student.setId(1);
        // Then | Assert
        assertEquals(student.getId(), 1);
    }

    @BeforeAll
    static void setBeforeAll() {
        System.out.println("A unit test was finished. BeforeAll");
    }

    @BeforeEach
    void setBeforeEach() {
        System.out.println("A unit test was finished. BeforeEach");
    }

    @AfterEach
    void setAfter() {
        System.out.println("A unit test was finished. AfterEach");
    }

    @AfterAll
    static void setAfterAll() {
        System.out.println("A unit test was finished. AfterAll");
    }

    @Test
    void shouldReturnListOfStudents() {
        // Set up | Given | Arrange
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Sam", "sam@cap.com", 11));
        students.add(new Student(2, "Milan", "milan@cap.com", 1));
        students.add(new Student(3, "Mo", "mohammad@cap.com", 1));
        // Execute | When | Act
        Student student1 = students.get(0);
        // Then | Assert
        assertEquals(3, students.size());
        assertEquals(1, student1.getId());
        assertEquals("Sam", student1.getFullName());
        assertEquals("sam@cap.com", student1.getEmail());
        assertAll(
                () -> assertEquals("Milan", students.get(1).getFullName()),
                () -> assertEquals("Mo", students.get(2).getFullName())
        );

    }

    @Test
    void shouldBeEmptyList() {
        List<Student> students = new ArrayList<>();
        assertTrue(students.isEmpty(), "The list of students should be empty");
    }

    @Test
    void shouldReturnSpecificStudent() {
        // Given
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Mohammad", "mo@cap.com", 1));
        // When
        String nameToFind = "Mohammad";
        List<Student> foundUsers = students.stream().filter(student -> student.getFullName().equals(nameToFind)).collect(Collectors.toList());
        // Then
        assertEquals(1, foundUsers.size());
        assertEquals("Mohammad", foundUsers.get(0).getFullName());
    }

    @Test
    void shouldReturnListOfStudentsWhenNotEmpty() {
        //Given
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "t1", "t1@cap.com", 11));
        students.add(new Student(2, "t2", "t2@cap.com", 22));
        students.add(new Student(3, "t3", "t3@cap.com", 33));
        int[] expectedIDs = {1, 3, 4, 5, 6, 2};
        // When
        List<Student> expectedStudent = students.stream().filter(student -> Student.containsID(expectedIDs, student.getId())).toList();
        // Then
        assertEquals(3, expectedStudent.size());
    }

    //   Parameterized Tests – ValueSource
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 4, 3})
    void parameterizedTestUsingValueSource(int initialize) {
        //Given or  Arrange
        int expectedResult = initialize * 2;
        //When  or  Act
        int actualResult = Student.check_Parameterized_test(initialize);
        //Then  or  Assert
        assertEquals(expectedResult, actualResult, "Unexpected result for argument: " + initialize);
    }

    @ParameterizedTest(name = "a = {0} , b = {1} ")
    @CsvSource(value = {"1,2", "3,2", "1,6"})
    void parameterizedTestUsingCsvSource(int initializeA, int initializeB) {
        //Given or  Arrange
        //When  or  Act
        //Then  or  Assert
//        System.out.println("a = " + initializeA + ", b = " + initializeB);
        assertTrue(initializeB == 2 || initializeB == 6, "b should be 2 or 6");
    }
}
