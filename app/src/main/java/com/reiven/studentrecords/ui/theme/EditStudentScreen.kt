package com.reiven.studentrecords.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.reiven.studentrecords.StudentViewModel
import com.reiven.studentrecords.data.Student
import com.reiven.studentrecords.util.validateStudent

// Commit 2: feat: validate and save edited student through ViewModel
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditStudentScreen(
    viewModel: StudentViewModel,
    studentId: Int,
    onDone: () -> Unit
) {
    // The record loaded from the database (null until loaded)
    var student by remember { mutableStateOf<Student?>(null) }

    // Form fields
    var name by remember { mutableStateOf("") }
    var course by remember { mutableStateOf("") }
    var yearText by remember { mutableStateOf("") }

    var error by remember { mutableStateOf<String?>(null) }

    // Load the record once and prefill the fields
    LaunchedEffect(studentId) {
        val loaded = viewModel.getStudent(studentId)
        if (loaded != null) {
            student = loaded
            name = loaded.name
            course = loaded.course
            yearText = loaded.yearLevel.toString()
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Edit Student") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = course,
                onValueChange = { course = it },
                label = { Text("Course") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = yearText,
                onValueChange = { yearText = it },
                label = { Text("Year level (1-5)") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            // Validation error in red
            error?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        val message = validateStudent(name, course, yearText)
                        if (message != null) {
                            error = message
                        } else {
                            student?.let {
                                viewModel.updateStudent(
                                    it.copy(
                                        name = name.trim(),
                                        course = course.trim(),
                                        yearLevel = yearText.trim().toInt()
                                    )
                                )
                            }
                            onDone()
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Save")
                }

                OutlinedButton(
                    onClick = { onDone() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Cancel")
                }
            }
        }
    }
}