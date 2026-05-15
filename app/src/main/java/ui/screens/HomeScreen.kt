package com.example.nammayantra.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.nammayantra.data.model.Machine
import com.example.nammayantra.ui.components.MachineCard

@Composable
fun HomeScreen(
    onBookingClick: (String) -> Unit,
    onViewBookingsClick: () -> Unit
) {

    val machines = listOf(
        Machine("1", "Tractor", 500, true),
        Machine("2", "Harvester", 800, false)
    )

    LazyColumn {
        items(machines) { machine ->
            MachineCard(machine) {
                onBookingClick(machine.name)
            }
        }
    }    }



