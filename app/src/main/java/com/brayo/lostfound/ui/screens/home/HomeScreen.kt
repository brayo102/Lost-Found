package com.brayo.lostfound.ui.screens.home

import android.graphics.Color
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.brayo.lostfound.R
import com.brayo.lostfound.navigation.ROUTE_FOUNDERHOME
import com.brayo.lostfound.navigation.ROUTE_REPORTERHOME
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

data class LostFoundItem(
    val id: String? = "",
    val title: String? = "",
    val location: String? = "",
    val phone: String? = "",
    val type: String? = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    val itemsList = remember { mutableStateListOf<LostFoundItem>() }
    val auth = FirebaseAuth.getInstance()
    val database = FirebaseDatabase.getInstance().reference

    // 🔥 FETCH DATA FROM FIREBASE
    LaunchedEffect(Unit) {
        val ref = FirebaseDatabase.getInstance().getReference("Items")

        ref.get().addOnSuccessListener { snapshot ->
            itemsList.clear()

            for (child in snapshot.children) {
                val item = child.getValue(LostFoundItem::class.java)
                item?.let { itemsList.add(it) }
            }
        }
    }

    Scaffold(

        // 🔥 TOP BAR WITH BUTTON ADDED
        topBar = {
            TopAppBar(
                title = { Text("Lost & Found") }
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("upload") }
            ) {
                Text("+")
            }
        }

    ) { padding ->

        Column(modifier = Modifier.fillMaxSize()) {

            // ⭐ NEW BUTTON (ROLE NAVIGATION)
            Button(
                onClick = {

                    val uid = auth.currentUser?.uid

                    if (uid == null) {
                        Toast.makeText(
                            navController.context,
                            "Please login first",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@Button
                    }

                    database.child("Users").child(uid)
                        .get()
                        .addOnSuccessListener { snapshot ->

                            val role = snapshot.child("role")
                                .value
                                .toString()

                            when (role) {

                                "reporter" -> {
                                    navController.navigate(ROUTE_REPORTERHOME)
                                }

                                "finder" -> {
                                    navController.navigate(ROUTE_FOUNDERHOME)
                                }

                                else -> {
                                    Toast.makeText(
                                        navController.context,
                                        "Role not found",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                        }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                Text("Go to My Dashboard")
            }

            // 🔥 EXISTING CONTENT (UNCHANGED)
            if (itemsList.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .paint(
                            painter = painterResource(R.drawable.img),
                            contentScale = ContentScale.FillBounds
                        )
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No items posted yet")
                }

            } else {

                LazyColumn(
                    modifier = Modifier
                        .padding(padding)
                        .fillMaxSize()
                ) {

                    items(itemsList) { item ->

                        Card(
                            modifier = Modifier
                                .padding(8.dp)
                                .fillMaxWidth()
                                .clickable {
                                    navController.navigate("contact/${item.phone}")
                                }
                        ) {

                            Column(modifier = Modifier.padding(16.dp)) {

                                Text(
                                    text = "${item.type}: ${item.title}",
                                    fontWeight = FontWeight.Bold
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(text = "Location: ${item.location}")
                                Text(text = "Contact: ${item.phone}")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(rememberNavController())
}