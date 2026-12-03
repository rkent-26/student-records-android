
package com.example.studentrecords.ui

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.studentrecords.StudentViewModel
import com.example.studentrecords.data.Student

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentListScreen(viewModel: StudentViewModel, onAddClick: () -> Unit, onStudentClick: (Int) -> Unit) {
    val students by viewModel.students.collectAsState()
    val search by viewModel.searchText.collectAsState()
    var studentToDelete by remember { mutableStateOf<Student?>(null) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Student Records") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = { onAddClick() }) {
                Text("+", style = MaterialTheme.typography.headlineMedium)
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = search,
                onValueChange = { viewModel.searchText.value = it },
                label = { Text("Search name or course") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            if (students.isEmpty()) {
                Text("No records yet")
            } else {
                LazyColumn {
                    items(students) { student ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { onStudentClick(student.id) }
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(student.name, style = MaterialTheme.typography.titleMedium)
                                    Text("Course: " + student.course)
                                    Text("Year: " + student.yearLevel)
                                }
                                IconButton(onClick = { studentToDelete = student }) {
                                    Text("🗑")
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    val selected = studentToDelete
    if (selected != null) {
        DeleteConfirmDialog(
            studentName = selected.name,
            onConfirm = {
                viewModel.deleteStudent(selected)
                studentToDelete = null
            },
            onDismiss = { studentToDelete = null }
        )
    }

    package com.example.studentrecords.ui

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.studentrecords.StudentViewModel

@Composable
fun StudentListScreen(viewModel: StudentViewModel, onAddClick: () -> Unit, onStudentClick: (Int) -> Unit) {
    Text("TODO: Member 3 - student list")
}