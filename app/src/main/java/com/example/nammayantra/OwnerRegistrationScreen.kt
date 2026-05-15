package com.example.nammayantra

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OwnerRegistrationScreen(
    loggedInName: String,
    loggedInPhone: String,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()

    var ownerName by remember { mutableStateOf(loggedInName) }
    var phoneNumber by remember { mutableStateOf(loggedInPhone) }
    var vehicleType by remember { mutableStateOf("") }
    var vehicleNumber by remember { mutableStateOf("") }
    var pricePerHour by remember { mutableStateOf("") }
    var ownerLocation by remember { mutableStateOf("") }

    val vehicleOptions = listOf(
        "Tractor",
        "Harvester",
        "Rotavator",
        "Cultivator",
        "Seeder",
        "Sprayer",
        "Trailer"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Button(onClick = { onBack() }) {
            Text("Back")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Owner Vehicle Registration")

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = ownerName,
            onValueChange = { ownerName = it },
            label = { Text("Owner Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        var expandedVehicle by remember { mutableStateOf(false) }

        ExposedDropdownMenuBox(
            expanded = expandedVehicle,
            onExpandedChange = { expandedVehicle = !expandedVehicle }
        ) {
            OutlinedTextField(
                value = vehicleType,
                onValueChange = {},
                readOnly = true,
                label = { Text("Select Vehicle Type") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expandedVehicle)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expandedVehicle,
                onDismissRequest = { expandedVehicle = false }
            ) {
                vehicleOptions.forEach { vehicle ->
                    DropdownMenuItem(
                        text = { Text(vehicle) },
                        onClick = {
                            vehicleType = vehicle
                            expandedVehicle = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = vehicleNumber,
            onValueChange = { vehicleNumber = it },
            label = { Text("Vehicle Number") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = pricePerHour,
            onValueChange = { pricePerHour = it },
            label = { Text("Price Per Hour, example: 500") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = ownerLocation,
            onValueChange = { ownerLocation = it },
            label = { Text("Owner Location / Village") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                val price = pricePerHour.toIntOrNull() ?: 0

                if (ownerName.isBlank() || phoneNumber.isBlank() || vehicleType.isBlank() || price <= 0) {
                    Toast.makeText(context, "Enter valid details", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                val vehicle = hashMapOf(
                    "ownerName" to ownerName,
                    "phoneNumber" to phoneNumber,
                    "vehicleType" to vehicleType,
                    "vehicleNumber" to vehicleNumber,
                    "pricePerHour" to price,
                    "ownerLocation" to ownerLocation,
                    "availability" to "Available"
                )

                db.collection("vehicles")
                    .add(vehicle)
                    .addOnSuccessListener {
                        Toast.makeText(
                            context,
                            "Owner vehicle registered",
                            Toast.LENGTH_SHORT
                        ).show()

                        vehicleType = ""
                        vehicleNumber = ""
                        pricePerHour = ""
                        ownerLocation = ""
                    }
                    .addOnFailureListener {
                        Toast.makeText(
                            context,
                            "Registration failed",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Register Vehicle")
        }
    }
}