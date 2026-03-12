package com.project26

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.selectable
import androidx.compose.foundation.layout.selectableGroup
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.project26.ui.theme.Project26Theme
import java.util.Calendar

@Composable
fun Tela1Screen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    var title by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Not Done") }
    var priority by remember { mutableStateOf("Medium") }

    var selectedDate by remember {
        mutableStateOf(
            "${calendar.get(Calendar.YEAR)}-" +
                    String.format("%02d", calendar.get(Calendar.MONTH) + 1) + "-" +
                    String.format("%02d", calendar.get(Calendar.DAY_OF_MONTH))
        )
    }

    var selectedTime by remember {
        mutableStateOf(
            String.format(
                "%02d:%02d:%02d",
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                0
            )
        )
    }

    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            selectedDate = "$year-${String.format("%02d", month + 1)}-${String.format("%02d", dayOfMonth)}"
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    val timePickerDialog = TimePickerDialog(
        context,
        { _, hourOfDay, minute ->
            selectedTime = String.format("%02d:%02d:%02d", hourOfDay, minute, 0)
        },
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        true
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp)
    ) {
        Text(
            text = "UILabs",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0xFF00BCD4))
                .padding(12.dp)
        )

        Spacer(modifier = Modifier.height(18.dp))

        Text(
            text = "Title",
            color = Color.White,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            placeholder = { Text("Enter Title") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Status",
            color = Color.White,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Tela1RadioGroup(
            options = listOf("Done", "Not Done"),
            selectedOption = status,
            onOptionSelected = { status = it }
        )

        Spacer(modifier = Modifier.height(22.dp))

        Text(
            text = "Priority:",
            color = Color.White,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Tela1RadioGroup(
            options = listOf("Low", "Medium", "High"),
            selectedOption = priority,
            onOptionSelected = { priority = it }
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Time and Date",
            color = Color.White,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(text = selectedDate, color = Color.LightGray)
        Text(text = selectedTime, color = Color.LightGray)

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = { datePickerDialog.show() }) {
                Text("Choose Date")
            }

            Button(onClick = { timePickerDialog.show() }) {
                Text("Choose Time")
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(onClick = { }) {
                Text("Cancel")
            }

            Button(onClick = {
                title = ""
                status = "Not Done"
                priority = "Medium"
            }) {
                Text("Reset")
            }

            Button(onClick = { }) {
                Text("Submit")
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
fun Tela1RadioGroup(
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    Row(
        modifier = Modifier.selectableGroup(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        options.forEach { option ->
            Row(
                modifier = Modifier
                    .padding(end = 12.dp)
                    .selectable(
                        selected = option == selectedOption,
                        onClick = { onOptionSelected(option) },
                        role = Role.RadioButton
                    ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = option == selectedOption,
                    onClick = null
                )
                Text(text = option, color = Color.White)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Tela1Preview() {
    Project26Theme {
        Tela1Screen()
    }
}