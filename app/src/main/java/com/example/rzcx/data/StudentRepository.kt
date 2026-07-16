package com.example.rzcx.data

import com.example.rzcx.model.Student

object StudentRepository {

    private val students = mutableListOf(

        Student(
            id = 1,
            name = "Rahul Sharma",
            course = "B.Tech CSE",
            phone = "9876543210",
            email = "rahul@gmail.com"
        ),

        Student(
            id = 2,
            name = "Priya Singh",
            course = "BCA",
            phone = "9876543211",
            email = "priya@gmail.com"
        ),

        Student(
            id = 3,
            name = "Amit Verma",
            course = "MCA",
            phone = "9876543212",
            email = "amit@gmail.com"
        )

    )

    fun getAllStudents(): List<Student> {
        return students
    }

    fun getStudentById(id: Int): Student? {
        return students.find { it.id == id }
    }

    fun addStudent(student: Student) {
        students.add(student)
    }

    fun updateStudent(updatedStudent: Student) {

        val index = students.indexOfFirst {
            it.id == updatedStudent.id
        }

        if (index != -1) {
            students[index] = updatedStudent
        }
    }

    fun deleteStudent(id: Int) {
        students.removeIf {
            it.id == id
        }
    }

    fun searchStudents(query: String): List<Student> {

        if (query.isBlank()) return students

        return students.filter {

            it.name.contains(query, ignoreCase = true) ||
                    it.course.contains(query, ignoreCase = true) ||
                    it.phone.contains(query, ignoreCase = true)

        }

    }

    fun sortAZ(): List<Student> {
        return students.sortedBy { it.name }
    }

    fun sortZA(): List<Student> {
        return students.sortedByDescending { it.name }
    }

}