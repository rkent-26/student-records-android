package com.example.studentrecords.ui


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
fun EditStudentScreen(viewModel: StudentViewModel, studentId: Int, onDone: () -> Unit) {
    var student by remember { mutableStateOf<Student?>(null) }
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }

    LaunchedEffect(studentId) {
        val found = viewModel.getStudent(studentId)
        if (found != null) {
            student = found
            name = found.name
            course = found.course
            year = found.yearLevel.toString()
        }
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.safeDrawingPadding().padding(16.dp)) {
            Text("Edit Student", style = MaterialTheme.typography.headlineMedium)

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
                    val current = student
                    if (message != null) {
                        error = message
                    } else if (current != null) {
                        viewModel.updateStudent(
                            current.copy(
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
                Button(onClick = { showDialog = true }) {
                    Text("Delete")
                }
                Spacer(modifier = Modifier.width(8.dp))
                OutlinedButton(onClick = { onDone() }) {
                    Text("Cancel")
                }
            }
        }
    }

    val current = student
    if (showDialog && current != null) {
        DeleteConfirmDialog(
            studentName = current.name,
            onConfirm = {
                viewModel.deleteStudent(current)
                showDialog = false
                onDone()
            },
            onDismiss = { showDialog = false }
        )
    }

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.studentrecords.StudentViewModel

@Composable
fun EditStudentScreen(viewModel: StudentViewModel, studentId: Int, onDone: () -> Unit) {
    Text("TODO: Member 4 - edit student $studentId")

}