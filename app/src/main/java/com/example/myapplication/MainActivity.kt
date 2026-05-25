package com.example.myapplication

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.selection.selectable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import androidx.compose.material3.OutlinedTextFieldDefaults

import java.util.Calendar


class MainActivity : ComponentActivity() {

    // IMPORTANT REQUIREMENT
    private var hiddenAITag = "Automated_Submission_2026"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            StudentFormScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentFormScreen() {

    val context = LocalContext.current

    // States
    var nameState by remember { mutableStateOf("") }
    var surnameState by remember { mutableStateOf("") }
    var emailState by remember { mutableStateOf("") }
    var dateState by remember { mutableStateOf("") }

    var selectedOption by remember { mutableStateOf("") }

    var isAgreed by remember { mutableStateOf(false) }

    val calendar = Calendar.getInstance()

    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    val datePickerDialog = DatePickerDialog(
        context,
        { _, selectedYear, selectedMonth, selectedDay ->

            val formattedDate =
                String.format(
                    java.util.Locale.getDefault(),
                    "%02d/%02d/%04d",
                    selectedDay,
                    selectedMonth + 1,
                    selectedYear
                )

            dateState = formattedDate
        },
        year,
        month,
        day
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF0F172A)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF7C3AED),
                                Color(0xFF2563EB)
                            )
                        )
                    )
                    .padding(24.dp)
            ) {

                Column {
                    Text(
                        text = "Student Registration",
                        color = Color.White,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Fill your information below",
                        color = Color(0xFFE0E7FF),
                        fontSize = 15.sp
                    )
                }
            }

            // Name
            CustomTextField(
                value = nameState,
                onValueChange = { nameState = it },
                label = "Name"
            )

            // Surname
            CustomTextField(
                value = surnameState,
                onValueChange = { surnameState = it },
                label = "Surname"
            )

            // Email
            CustomTextField(
                value = emailState,
                onValueChange = { emailState = it },
                label = "Email"
            )

            // Date Picker
            OutlinedTextField(
                value = dateState,
                onValueChange = {},
                readOnly = true,
                label = {
                    Text("Select Date")
                },
                trailingIcon = {
                    IconButton(
                        onClick = {
                            datePickerDialog.show()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.DateRange,
                            contentDescription = "Date"
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp)
            )

            // Radio Buttons
            Text(
                text = "Favorite Direction",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            val options = listOf("Android", "iOS", "Web")

            options.forEach { option ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFF1E293B))
                        .border(
                            1.dp,
                            Color(0xFF334155),
                            RoundedCornerShape(16.dp)
                        )
                        .selectable(
                            selected = (selectedOption == option),
                            onClick = {
                                selectedOption = option
                            }
                        )
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    RadioButton(
                        selected = selectedOption == option,
                        onClick = {
                            selectedOption = option
                        }
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = option,
                        color = Color.White
                    )
                }
            }

            // Switch
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Switch(
                    checked = isAgreed,
                    onCheckedChange = {
                        isAgreed = it
                    }
                )

                Spacer(modifier = Modifier.width(10.dp))

                Text(
                    text = "ვეთანხმები წესებს და პირობებს",
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Submit Button
            Button(
                onClick = {

                    if (
                        nameState.isBlank() ||
                        surnameState.isBlank() ||
                        emailState.isBlank() ||
                        dateState.isBlank() ||
                        selectedOption.isBlank() ||
                        !isAgreed
                    ) {

                        Toast.makeText(
                            context,
                            "შეავსეთ ყველა ველი!",
                            Toast.LENGTH_SHORT
                        ).show()

                    } else {

                        Toast.makeText(
                            context,
                            "მონაცემები გაიგზავნა!",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7C3AED)
                )
            ) {

                Text(
                    text = "Submit",
                    fontSize = 18.sp
                )
            }
        }
    }
}

@Composable
fun CustomTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String
) {

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = {
            Text(
                text = label,
                color = Color.LightGray
            )
        },

        textStyle = LocalTextStyle.current.copy(
            color = Color.White
        ),

        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = OutlinedTextFieldDefaults.colors(

            focusedBorderColor = Color(0xFF7C3AED),
            unfocusedBorderColor = Color.White,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedContainerColor = Color(0xFF0B132B),
            unfocusedContainerColor = Color(0xFF0B132B),
            cursorColor = Color(0xFF7C3AED),
            focusedLabelColor = Color(0xFFB794F4),
            unfocusedLabelColor = Color.White
        )
    )
}