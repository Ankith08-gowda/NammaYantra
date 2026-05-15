package com.example.nammayantra

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.firestore.FirebaseFirestore

data class Booking(
    val id: String = "",
    val customerName: String = "",
    val fieldLocation: String = "",
    val vehicleType: String = "",
    val ownerName: String = "",
    val ownerPhone: String = "",
    val ownerLocation: String = "",
    val rentalPurpose: String = "",
    val hours: Long = 0,
    val ratePerHour: Long = 0,
    val totalPrice: Long = 0,
    val status: String = ""
)

@Composable
fun ViewBookingsScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()

    var bookings by remember {
        mutableStateOf(listOf<Booking>())
    }

    LaunchedEffect(Unit) {
        db.collection("bookings")
            .get()
            .addOnSuccessListener { result ->

                val bookingList = mutableListOf<Booking>()

                for (document in result) {
                    val booking = Booking(
                        id = document.id,
                        customerName = document.getString("customerName") ?: "",
                        fieldLocation = document.getString("fieldLocation") ?: "",
                        vehicleType = document.getString("vehicleType") ?: "",
                        ownerName = document.getString("ownerName") ?: "",
                        ownerPhone = document.getString("ownerPhone") ?: "",
                        ownerLocation = document.getString("ownerLocation") ?: "",
                        rentalPurpose = document.getString("rentalPurpose") ?: "",
                        hours = document.getLong("hours") ?: 0,
                        ratePerHour = document.getLong("ratePerHour") ?: 0,
                        totalPrice = document.getLong("totalPrice") ?: 0,
                        status = document.getString("status") ?: "Pending"
                    )

                    bookingList.add(booking)
                }

                bookings = bookingList
            }
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Button(
            onClick = {
                onBack()
            },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Back")
        }

        Text(
            text = "My Bookings",
            fontSize = 24.sp,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.padding(horizontal = 16.dp)
        ) {
            items(bookings) { booking ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Farmer: ${booking.customerName}")
                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Field: ${booking.fieldLocation}")
                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                val fieldMapUri = Uri.parse(
                                    "geo:0,0?q=${booking.fieldLocation}"
                                )

                                val fieldMapIntent = Intent(
                                    Intent.ACTION_VIEW,
                                    fieldMapUri
                                )

                                context.startActivity(fieldMapIntent)
                            }
                        ) {
                            Text("Open Field Location")
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Vehicle: ${booking.vehicleType}")
                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Owner: ${booking.ownerName}")
                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Phone: ${booking.ownerPhone}")
                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_DIAL)
                                intent.data = Uri.parse("tel:${booking.ownerPhone}")
                                context.startActivity(intent)
                            }
                        ) {
                            Text("Call Owner")
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Owner Location: ${booking.ownerLocation}")
                        Spacer(modifier = Modifier.height(8.dp))

                        Button(
                            onClick = {
                                val ownerMapUri = Uri.parse(
                                    "geo:0,0?q=${booking.ownerLocation}"
                                )

                                val ownerMapIntent = Intent(
                                    Intent.ACTION_VIEW,
                                    ownerMapUri
                                )

                                context.startActivity(ownerMapIntent)
                            }
                        ) {
                            Text("Open Owner Location")
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Purpose: ${booking.rentalPurpose}")
                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Hours: ${booking.hours}")
                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Rate: ₹${booking.ratePerHour}/hour")
                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Total: ₹${booking.totalPrice}")
                        Spacer(modifier = Modifier.height(8.dp))

                        val statusColor = when (booking.status) {
                            "Pending" -> Color(0xFFFF9800)
                            "Accepted" -> Color.Blue
                            "On The Way" -> Color.Magenta
                            else -> Color(0xFF4CAF50)
                        }

                        Text(
                            text = "Status: ${booking.status}",
                            color = statusColor,
                            fontSize = 18.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Button(
                                onClick = {

                                    val newStatus = when (booking.status) {
                                        "Pending" -> "Accepted"
                                        "Accepted" -> "On The Way"
                                        "On The Way" -> "Completed"
                                        else -> "Completed"
                                    }

                                    db.collection("bookings")
                                        .document(booking.id)
                                        .update("status", newStatus)

                                    bookings = bookings.map {
                                        if (it.id == booking.id) {
                                            it.copy(status = newStatus)
                                        } else {
                                            it
                                        }
                                    }

                                    Toast.makeText(
                                        context,
                                        "Status updated",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            ) {
                                Text("Update Status")
                            }

                            Button(
                                onClick = {
                                    db.collection("bookings")
                                        .document(booking.id)
                                        .delete()

                                    bookings = bookings.filter {
                                        it.id != booking.id
                                    }

                                    Toast.makeText(
                                        context,
                                        "Booking deleted",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            ) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}