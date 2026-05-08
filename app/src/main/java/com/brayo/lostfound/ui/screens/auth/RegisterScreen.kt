package com.brayo.cartnova.ui.screens.auth

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.brayo.lostfound.R
import com.brayo.lostfound.navigation.ROUTE_LOGIN
import com.brayo.lostfound.ui.theme.Mygreen
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController


import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun RegisterScreen(navController: NavController) {

    val context = LocalContext.current
    val auth = FirebaseAuth.getInstance()
    val database = FirebaseDatabase.getInstance().reference

    // UI state
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmpassword by remember { mutableStateOf("") }

    // 🔥 INTERNAL ROLE (no UI change)
    var selectedRole by remember { mutableStateOf("reporter") } // or "finder"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .paint(
                painter = painterResource(R.drawable.img),
                contentScale = ContentScale.FillBounds
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {

        Text(
            text = "Fill in the form below",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Username
        TextField(
            value = username,
            onValueChange = { username = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            label = { Text("username") },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Mygreen,
                focusedBorderColor = Mygreen
            ),
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = null)
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Email
        TextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            label = { Text("email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Mygreen,
                focusedBorderColor = Mygreen
            ),
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = null)
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Password
        TextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            label = { Text("password") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Mygreen,
                focusedBorderColor = Mygreen
            ),
            leadingIcon = {
                Icon(Icons.Default.Build, contentDescription = null)
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Confirm Password
        TextField(
            value = confirmpassword,
            onValueChange = { confirmpassword = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            label = { Text("Confirm password") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Mygreen,
                focusedBorderColor = Mygreen
            ),
            leadingIcon = {
                Icon(Icons.Default.Build, contentDescription = null)
            }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedRole == "reporter",
                    onClick = { selectedRole = "reporter" }
                )
                Text("Reporter")
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = selectedRole == "finder",
                    onClick = { selectedRole = "finder" }
                )
                Text("Finder")
            }
        }

        // REGISTER BUTTON
        Button(
            onClick = {

                if (username.isBlank() || email.isBlank() || password.isBlank()) {
                    Toast.makeText(context, "Fill all fields", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                if (password != confirmpassword) {
                    Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener { task ->

                        if (task.isSuccessful) {

                            val uid = auth.currentUser?.uid

                            val userMap = mapOf(
                                "username" to username,
                                "email" to email,
                                "role" to selectedRole
                            )

                            if (uid != null) {
                                database.child("Users").child(uid)
                                    .setValue(userMap)
                                    .addOnSuccessListener {
                                        Toast.makeText(
                                            context,
                                            "Registered successfully as $selectedRole",
                                            Toast.LENGTH_SHORT
                                        ).show()

                                        navController.navigate(ROUTE_LOGIN)
                                    }
                                    .addOnFailureListener {
                                        Toast.makeText(
                                            context,
                                            it.message,
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                            }

                        } else {
                            Toast.makeText(
                                context,
                                task.exception?.message,
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
            },
            colors = ButtonDefaults.buttonColors(Mygreen),
            shape = RoundedCornerShape(10.dp)
        ) {
            Icon(Icons.Default.Person, contentDescription = null)
            Text(text = "Register Now")
        }

        Spacer(modifier = Modifier.height(20.dp))

        TextButton(onClick = { navController.navigate(ROUTE_LOGIN) }) {
            Text(text = "Already have an account, Log in")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    RegisterScreen(navController = rememberNavController())
}