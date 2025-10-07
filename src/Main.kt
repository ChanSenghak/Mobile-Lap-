package com.example.kotlinlab1sample

import java.util.Scanner

val students = mutableListOf<Student>()
val courses = mutableListOf<Course>()
val enrollments = mutableListOf<Enrollment>()
val scanner = Scanner(System.`in`)

fun main() {
    while (true) {
        showMenu()
        print("Enter choice (1-7): ")
        when (scanner.nextLine()) {
            "1" -> registerStudent()
            "2" -> createCourse()
            "3" -> enrollStudentInCourse()
            "4" -> viewCourseStudents()
            "5" -> viewAllStudents()
            "6" -> viewAllCourses()
            "7" -> {
                println("Goodbye!")
                return
            }
            else -> println("Invalid option. Try again.")
        }
    }
}

fun viewAllCourses() {
    println("---------- ALL COURSES ----------")
    if (courses.isEmpty()) {
        println("No courses available.")
    } else {
        courses.forEach { course ->
            println("Course ID: ${course.courseId}, Name: ${course.courseName}, Credits: ${course.credits}")
        }
    }
}

fun viewAllStudents() {
    println("---------- ALL STUDENTS ----------")
    if (students.isEmpty()) {
        println("No students registered.")
    } else {
        students.forEach { student ->
            println("ID: ${student.id}, Name: ${student.name}, Email: ${student.email ?: "N/A"}, Major: ${student.major}")
        }
    }
}

fun viewCourseStudents() {
    println("---------- VIEW COURSE STUDENTS ----------")
    print("Enter Course ID: ")
    val courseId = scanner.nextLine()
    val enrolledStudents = enrollments.filter { it.courseId == courseId }
    if (enrolledStudents.isEmpty()) {
        println("No students enrolled in this course.")
    } else {
        enrolledStudents.forEach { enrollment ->
            val student = students.find { it.id == enrollment.studentId }
            println("Student ID: ${student?.id}, Name: ${student?.name}")
        }
    }
}

fun enrollStudentInCourse() {
    println("---------- ENROLL STUDENT ----------")
    print("Enter Student ID: ")
    val studentId = scanner.nextLine()
    val student = students.find { it.id == studentId }
    if (student == null) {
        println("Student not found!")
        return
    }

    print("Enter Course ID: ")
    val courseId = scanner.nextLine()
    val course = courses.find { it.courseId == courseId }
    if (course == null) {
        println("Course not found!")
        return
    }

    enrollments.add(Enrollment(studentId, courseId))
    println("Student ${student.name} enrolled in ${course.courseName} successfully!")
}

fun createCourse() {
    println("---------- CREATE NEW COURSE ----------")
    print("Enter Course ID: ")
    val id = scanner.nextLine()
    print("Enter Course Name: ")
    val name = scanner.nextLine()
    print("Enter Credits: ")
    val credits = scanner.nextLine().toIntOrNull() ?: 0

    courses.add(Course(id, name, credits))
    println("Course $name created successfully!")
}

fun registerStudent() {
    println("---------- NEW STUDENT REGISTRATION ----------")
    print("Enter Student ID: ")
    val id = scanner.nextLine()
    print("Enter Student Name: ")
    val name = scanner.nextLine()
    print("Enter Email (optional): ")
    val emailInput = scanner.nextLine().ifBlank { null }
    print("Enter Major: ")
    val major = scanner.nextLine()

    students.add(Student(id, name, emailInput, major))
    println("Student $name registered successfully!")
}

fun showMenu() {
    println("\n=== Student Course Registration System ===")
    println("1. Register New Student")
    println("2. Create New Course")
    println("3. Enroll Student in Course")
    println("4. View Students in a Course")
    println("5. View All Students")
    println("6. View All Courses")
    println("7. Exit")
}
