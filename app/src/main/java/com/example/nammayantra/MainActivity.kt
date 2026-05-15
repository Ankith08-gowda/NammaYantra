package com.example.nammayantra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var isLoggedIn by remember { mutableStateOf(false) }
            var userName by remember { mutableStateOf("") }
            var userPhone by remember { mutableStateOf("") }
            var userRole by remember { mutableStateOf("") }

            var currentScreen by remember { mutableStateOf("home") }

            var selectedVehicle by remember { mutableStateOf("Tractor") }
            var selectedRate by remember { mutableStateOf(500) }
            var selectedOwner by remember { mutableStateOf("") }
            var selectedOwnerPhone by remember { mutableStateOf("") }
            var selectedOwnerLocation by remember { mutableStateOf("") }

            if (!isLoggedIn) {
                LoginScreen { name, phone, role ->
                    userName = name
                    userPhone = phone
                    userRole = role
                    isLoggedIn = true
                    currentScreen = "home"
                }
            } else {
                when (currentScreen) {
                    "home" -> {
                        HomeScreen(
                            userName = userName,
                            userRole = userRole,
                            onBookingClick = { vehicle ->
                                selectedVehicle = vehicle
                                selectedRate = when (vehicle) {
                                    "Tractor" -> 500
                                    "Harvester" -> 800
                                    "Rotavator" -> 600
                                    "Cultivator" -> 550
                                    "Seeder" -> 450
                                    "Sprayer" -> 300
                                    "Trailer" -> 400
                                    else -> 500
                                }
                                selectedOwner = ""
                                selectedOwnerPhone = ""
                                selectedOwnerLocation = ""
                                currentScreen = "booking"
                            },
                            onAvailableVehiclesClick = {
                                currentScreen = "available"
                            },
                            onViewBookingsClick = {
                                currentScreen = "view"
                            },
                            onOwnerRegisterClick = {
                                currentScreen = "owner"
                            },
                            onLogoutClick = {
                                isLoggedIn = false
                            }
                        )
                    }

                    "available" -> {
                        AvailableVehiclesScreen(
                            onBack = {
                                currentScreen = "home"
                            },
                            onBookVehicle = { vehicle, rate, owner, phone, location ->
                                selectedVehicle = vehicle
                                selectedRate = if (rate > 0) rate else 500
                                selectedOwner = owner
                                selectedOwnerPhone = phone
                                selectedOwnerLocation = location
                                currentScreen = "booking"
                            }
                        )
                    }

                    "booking" -> {
                        BookingScreen(
                            loggedInName = userName,
                            loggedInPhone = userPhone,
                            selectedVehicle = selectedVehicle,
                            selectedRate = selectedRate,
                            ownerName = selectedOwner,
                            ownerPhone = selectedOwnerPhone,
                            ownerLocation = selectedOwnerLocation,
                            onBack = {
                                currentScreen = "home"
                            }
                        )
                    }

                    "view" -> {
                        ViewBookingsScreen(
                            onBack = {
                                currentScreen = "home"
                            }
                        )
                    }

                    "owner" -> {
                        OwnerRegistrationScreen(
                            loggedInName = userName,
                            loggedInPhone = userPhone,
                            onBack = {
                                currentScreen = "home"
                            }
                        )
                    }
                }
            }
        }
    }
}