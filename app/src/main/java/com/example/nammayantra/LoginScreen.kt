package com.example.nammayantra

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.firestore.FirebaseFirestore

@Composable
fun LoginScreen(
    onLoginSuccess: (String, String, String) -> Unit
) {
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()

    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("Farmer") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        Text("Namma Yantra", fontSize = 34.sp)
        Text("Farm vehicle rental platform")

        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Login As")

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            Button(
                onClick = { role = "Farmer" },
                modifier = Modifier.weight(1f)
            ) {
                Text("Farmer")
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button(
                onClick = { role = "Owner" },
                modifier = Modifier.weight(1f)
            ) {
                Text("Owner")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (name.isBlank() || phone.isBlank()) {
                    Toast.makeText(context, "Enter all details", Toast.LENGTH_SHORT).show()
                } else {
                    val user = hashMapOf(
                        "name" to name,
                        "phone" to phone,
                        "role" to role
                    )

                    db.collection("users")
                        .add(user)
                        .addOnSuccessListener {
                            Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                            onLoginSuccess(name, phone, role)
                        }
                        .addOnFailureListener {
                            Toast.makeText(context, "Login Failed", Toast.LENGTH_SHORT).show()
                        }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Continue")
        }
    }
}