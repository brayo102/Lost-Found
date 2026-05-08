package com.brayo.lostfound.ui.screens.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.brayo.lostfound.R
import com.google.firebase.database.*

data class AdminLostItem(
    val itemId: String = "",
    val title: String = "",
    val description: String = "",
    val location: String = "",
    val status: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    navController: NavController
) {

    val database = FirebaseDatabase.getInstance()
        .getReference("LostItems")

    var lostItems by remember { mutableStateOf(listOf<AdminLostItem>()) }

    // Fetch data from Firebase
    LaunchedEffect(Unit) {

        database.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                val itemsList = mutableListOf<AdminLostItem>()

                for (itemSnapshot in snapshot.children) {

                    val item = itemSnapshot.getValue(AdminLostItem::class.java)

                    if (item != null) {
                        itemsList.add(item.copy(itemId = itemSnapshot.key ?: ""))
                    }
                }

                lostItems = itemsList
            }

            override fun onCancelled(error: DatabaseError) {

            }
        })
    }

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Lost & Found Admin Dashboard",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .paint(
                    painter = painterResource(R.drawable.img),
                    contentScale = ContentScale.FillBounds
                )
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            // -------------------------
            // DASHBOARD STATS
            // -------------------------

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                DashboardCard(
                    title = "Lost Items",
                    count = lostItems.size.toString(),
                    icon = Icons.Default.Check
                )

                DashboardCard(
                    title = "Users",
                    count = "Realtime",
                    icon = Icons.Default.Person
                )

                DashboardCard(
                    title = "Reports",
                    count = lostItems.size.toString(),
                    icon = Icons.Default.AccountBox
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "All Uploaded Lost Items",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            // -------------------------
            // LOST ITEMS LIST
            // -------------------------

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(lostItems) { item ->

                    AdminItemCard(
                        item = item,
                        onDelete = {

                            database.child(item.itemId)
                                .removeValue()
                        }
                    )
                }
            }
        }
    }
}

// -------------------------
// DASHBOARD CARD
// -------------------------

@Composable
fun DashboardCard(
    title: String,
    count: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector
) {

    Card(
        modifier = Modifier
            .width(110.dp)
            .height(120.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.size(30.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = count,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

// -------------------------
// ADMIN ITEM CARD
// -------------------------

@Composable
fun AdminItemCard(
    item: AdminLostItem,
    onDelete: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(5.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Location: ${item.location}",
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Status: ${item.status}",
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            // DELETE BUTTON
            Button(
                onClick = {
                    onDelete()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                ),
                modifier = Modifier.fillMaxWidth()
            ) {

                Icon(
                    Icons.Default.Delete,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Delete Report")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AdminDashboardScreenPreview() {

    AdminDashboardScreen(
        navController = rememberNavController()
    )
}