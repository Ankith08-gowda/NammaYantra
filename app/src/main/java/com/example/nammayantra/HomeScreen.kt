package com.example.nammayantra

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    userName: String,
    userRole: String,
    onBookingClick: (String) -> Unit,
    onAvailableVehiclesClick: () -> Unit,
    onViewBookingsClick: () -> Unit,
    onOwnerRegisterClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    var fieldLocation by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text("Hi, $userName", fontSize = 24.sp)
        Text("Role: $userRole")

        Spacer(modifier = Modifier.height(16.dp))

        Text("Namma Yantra", fontSize = 32.sp)
        Text("Book farm vehicles near your field")

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = fieldLocation,
            onValueChange = { fieldLocation = it },
            label = { Text("Enter field location / village") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Popular Vehicles", fontSize = 20.sp)

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { onBookingClick("Tractor") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("🚜 Tractor - ₹500/hr")
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { onBookingClick("Harvester") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("🌾 Harvester - ₹800/hr")
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { onBookingClick("Trailer") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("🚛 Trailer - ₹400/hr")
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { onAvailableVehiclesClick() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Find Available Owner Vehicles")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { onViewBookingsClick() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("My Bookings")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { onOwnerRegisterClick() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Register as Vehicle Owner")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = { onLogoutClick() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Logout")
        }
    }
}