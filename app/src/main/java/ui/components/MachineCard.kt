package com.example.nammayantra.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nammayantra.data.model.Machine

@Composable
fun MachineCard(machine: Machine, onClick: () -> Unit) {

    // Check availability
    val statusText = if (machine.isAvailable) "Available" else "Not Available"
    val statusColor = if (machine.isAvailable) Color(0xFF4CAF50) else Color.Red

    Card(
        onClick = { onClick() },
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(text = machine.name, fontSize = 20.sp)

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "₹${machine.pricePerHour}/hour")

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = statusText, color = statusColor)
        }
    }
}