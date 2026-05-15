package com.example.nammayantra

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

data class OwnerVehicle(
    val ownerName: String = "",
    val phoneNumber: String = "",
    val vehicleType: String = "",
    val vehicleNumber: String = "",
    val pricePerHour: Int = 0,
    val ownerLocation: String = "",
    val availability: String = ""
)

@Composable
fun AvailableVehiclesScreen(
    onBack: () -> Unit,
    onBookVehicle: (String, Int, String, String, String) -> Unit
) {
    val db = FirebaseFirestore.getInstance()

    var vehicles by remember {
        mutableStateOf(listOf<OwnerVehicle>())
    }

    LaunchedEffect(Unit) {
        db.collection("vehicles")
            .get()
            .addOnSuccessListener { result ->

                val vehicleList = mutableListOf<OwnerVehicle>()

                for (document in result) {
                    val price = when (val value = document.get("pricePerHour")) {
                        is Long -> value.toInt()
                        is Int -> value
                        is String -> value.toIntOrNull() ?: 0
                        else -> 0
                    }

                    val vehicle = OwnerVehicle(
                        ownerName = document.getString("ownerName") ?: "",
                        phoneNumber = document.getString("phoneNumber") ?: "",
                        vehicleType = document.getString("vehicleType") ?: "",
                        vehicleNumber = document.getString("vehicleNumber") ?: "",
                        pricePerHour = price,
                        ownerLocation = document.getString("ownerLocation") ?: "",
                        availability = document.getString("availability") ?: ""
                    )

                    vehicleList.add(vehicle)
                }

                vehicles = vehicleList
            }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Button(
            onClick = { onBack() },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Back")
        }

        Text(
            text = "Available Vehicles",
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            items(vehicles) { vehicle ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Vehicle: ${vehicle.vehicleType}")
                        Text("Owner: ${vehicle.ownerName}")
                        Text("Phone: ${vehicle.phoneNumber}")
                        Text("Vehicle No: ${vehicle.vehicleNumber}")
                        Text("Rate: ₹${vehicle.pricePerHour}/hour")
                        Text("Location: ${vehicle.ownerLocation}")
                        Text("Availability: ${vehicle.availability}")

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                onBookVehicle(
                                    vehicle.vehicleType,
                                    vehicle.pricePerHour,
                                    vehicle.ownerName,
                                    vehicle.phoneNumber,
                                    vehicle.ownerLocation
                                )
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Book This Vehicle")
                        }
                    }
                }
            }
        }
    }
}