package com.example.studentrecords.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.studentrecords.StudentViewModel

@Composable
fun AddStudentScreen(viewModel: StudentViewModel, onDone: () -> Unit) {
    Text("TODO: Member 2 - add student")

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student
import com.example.studentrecords.util.validateStudent

@Composable
fun AddStudentScreen(viewModel: StudentViewModel, onDone: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.safeDrawingPadding().padding(16.dp)) {
            Text("Add Student", style = MaterialTheme.typography.headlineMedium)

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = course,
                onValueChange = { course = it },
                label = { Text("Course") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = year,
                onValueChange = { year = it },
                label = { Text("Year Level (1-5)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Text(error, color = MaterialTheme.colorScheme.error)

            Row {
                Button(onClick = {
                    val message = validateStudent(name, course, year)
                    if (message != null) {
                        error = message
                    } else {
                        viewModel.addStudent(
                            Student(
                                name = name.trim(),
                                course = course.trim(),
                                yearLevel = year.trim().toInt()
                            )
                        )
                        onDone()
                    }
                }) {
                    Text("Save")
                }
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedButton(onClick = { onDone() }) {
                    Text("Cancel")
                }
            }
        }
    }
}