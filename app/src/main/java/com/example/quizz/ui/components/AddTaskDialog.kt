package com.example.quizz.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.quizz.data.Task
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun AddTaskDialog(
    onDismiss: () -> Unit,
    onAddTask: (String, Date) -> Unit,
    onUpdateTask: (Task, String, Date) -> Unit, // Tambahkan parameter untuk update
    taskToEdit: Task? = null, // Task yang akan di-edit
    modifier: Modifier = Modifier
) {
    val isEditMode = taskToEdit != null

    var taskName by remember { mutableStateOf(taskToEdit?.name ?: "") }
    var dateInput by remember {
        mutableStateOf(
            if (taskToEdit != null) {
                val dateFormat = SimpleDateFormat("dd:MM:yyyy", Locale.getDefault())
                dateFormat.format(taskToEdit.date)
            } else ""
        )
    }
    var timeInput by remember {
        mutableStateOf(
            if (taskToEdit != null) {
                val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
                timeFormat.format(taskToEdit.date)
            } else ""
        )
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true
        )
    ) {
        Card(
            modifier = modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isEditMode) "Edit Kegiatan" else "Tambah Kegiatan",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )

                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close dialog"
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Task name input
                OutlinedTextField(
                    value = taskName,
                    onValueChange = { taskName = it },
                    label = { Text("Nama Kegiatan") },
                    placeholder = { Text("Masukkan nama kegiatan...") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Date input
                OutlinedTextField(
                    value = dateInput,
                    onValueChange = { dateInput = it },
                    label = { Text("Tanggal (dd:mm:yyyy)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Time input
                OutlinedTextField(
                    value = timeInput,
                    onValueChange = { timeInput = it },
                    label = { Text("Waktu (HH:mm)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Action buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Batal")
                    }

                    Button(
                        onClick = {
                            if (taskName.isNotBlank() && dateInput.isNotBlank() && timeInput.isNotBlank()) {
                                try {
                                    val date = parseDateTime(dateInput, timeInput)
                                    if (isEditMode && taskToEdit != null) {
                                        onUpdateTask(taskToEdit, taskName, date)
                                    } else {
                                        onAddTask(taskName, date)
                                    }
                                    onDismiss()
                                } catch (e: Exception) {
                                    // Handle error - bisa tambahkan snackbar atau toast
                                }
                            }
                        },
                        enabled = taskName.isNotBlank() && dateInput.isNotBlank() && timeInput.isNotBlank(),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (isEditMode) "Update" else "Tambah")
                    }
                }
            }
        }
    }
}

private fun parseDateTime(dateStr: String, timeStr: String): Date {
    // Parse format dd:mm:yyyy - HH:mm
    val dateParts = dateStr.split(":")
    val timeParts = timeStr.split(":")

    if (dateParts.size != 3 || timeParts.size != 2) {
        throw IllegalArgumentException("Invalid date or time format")
    }

    val day = dateParts[0].toInt()
    val month = dateParts[1].toInt() - 1 // Calendar months are 0-based
    val year = dateParts[2].toInt()
    val hour = timeParts[0].toInt()
    val minute = timeParts[1].toInt()

    val calendar = Calendar.getInstance()
    calendar.set(year, month, day, hour, minute, 0)
    calendar.set(Calendar.MILLISECOND, 0)

    return calendar.time
}