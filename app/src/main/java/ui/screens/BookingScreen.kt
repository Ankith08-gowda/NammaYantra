package com.example.nammayantra

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    loggedInName: String,
    loggedInPhone: String,
    selectedVehicle: String,
    selectedRate: Int,
    ownerName: String,
    ownerPhone: String,
    ownerLocation: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()

    var farmerName by remember { mutableStateOf(loggedInName) }
    var farmerPhone by remember { mutableStateOf(loggedInPhone) }
    var fieldLocation by remember { mutableStateOf("") }
    var rentalPurpose by remember { mutableStateOf("") }
    var hours by remember { mutableStateOf(1) }

    val ratePerHour = if (selectedRate > 0) selectedRate else 500
    val totalPrice = hours * ratePerHour

    val purposeOptions = listOf(
        "Ploughing",
        "Harvesting",
        "Seeding",
        "Spraying",
        "Transporting Crops",
        "Soil Preparation"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Button(onClick = { onBack() }) {
            Text("Back")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Confirm Booking",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Vehicle: $selectedVehicle")
                Text("Owner: ${if (ownerName.isBlank()) "Direct Booking" else ownerName}")
                Text("Owner Phone: $ownerPhone")
                Text("Owner Location: $ownerLocation")
                Text("Rate: ₹$ratePerHour/hour")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = farmerName,
            onValueChange = { farmerName = it },
            label = { Text("Farmer Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = farmerPhone,
            onValueChange = { farmerPhone = it },
            label = { Text("Farmer Phone") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = fieldLocation,
            onValueChange = { fieldLocation = it },
            label = { Text("Field Location / Village") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        var expandedPurpose by remember { mutableStateOf(false) }

        ExposedDropdownMenuBox(
            expanded = expandedPurpose,
            onExpandedChange = { expandedPurpose = !expandedPurpose }
        ) {
            OutlinedTextField(
                value = rentalPurpose,
                onValueChange = {},
                readOnly = true,
                label = { Text("Select Work Purpose") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expandedPurpose)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expandedPurpose,
                onDismissRequest = { expandedPurpose = false }
            ) {
                purposeOptions.forEach { purpose ->
                    DropdownMenuItem(
                        text = { Text(purpose) },
                        onClick = {
                            rentalPurpose = purpose
                            expandedPurpose = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Rental Hours: $hours",
                    fontSize = 18.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row {
                    Button(
                        onClick = {
                            if (hours > 1) hours--
                        }
                    ) {
                        Text("-")
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Button(
                        onClick = {
                            hours++
                        }
                    ) {
                        Text("+")
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Estimated Fare",
                    fontSize = 18.sp
                )

                Text(
                    text = "₹$totalPrice",
                    fontSize = 26.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (farmerName.isBlank() || farmerPhone.isBlank() || fieldLocation.isBlank() || rentalPurpose.isBlank()) {
                    Toast.makeText(context, "Enter all booking details", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                val booking = hashMapOf(
                    "customerName" to farmerName,
                    "farmerPhone" to farmerPhone,
                    "fieldLocation" to fieldLocation,
                    "vehicleType" to selectedVehicle,
                    "ownerName" to ownerName,
                    "ownerPhone" to ownerPhone,
                    "ownerLocation" to ownerLocation,
                    "rentalPurpose" to rentalPurpose,
                    "hours" to hours,
                    "ratePerHour" to ratePerHour,
                    "totalPrice" to totalPrice,
                    "status" to "Pending"
                )

                db.collection("bookings")
                    .add(booking)
                    .addOnSuccessListener {
                        Toast.makeText(
                            context,
                            "Booking Confirmed",
                            Toast.LENGTH_SHORT
                        ).show()

                        fieldLocation = ""
                        rentalPurpose = ""
                        hours = 1
                    }
                    .addOnFailureListener {
                        Toast.makeText(
                            context,
                            "Booking Failed",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Confirm Booking")
        }
    }
}