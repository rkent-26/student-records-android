package com.example.studentrecords.ui

import androidx.compose.runtime.Composable

@Composable
fun DeleteConfirmDialog(studentName: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    // TODO: Member 5 - AlertDialog

}

}
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun DeleteConfirmDialog(studentName: String, onConfirm: () -> Unit, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = { onDismiss() },
        title = { Text("Delete student?") },
        text = { Text("Delete $studentName? This cannot be undone.") },
        confirmButton = {
            Button(
                onClick = { onConfirm() },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red, contentColor = Color.White)
            ) {
                Text("Delete")
            }
        },
        dismissButton = {
            TextButton(onClick = { onDismiss() }) {
                Text("Cancel")
            }
        }
    )
}

