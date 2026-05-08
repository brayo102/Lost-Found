package com.brayo.lostfound.ui.screens.founder

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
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
import com.brayo.lostfound.navigation.ROUTE_CONTACT
import com.brayo.lostfound.navigation.ROUTE_UPLOAD
import com.brayo.lostfound.ui.theme.Mygreen

// -------------------------
// Dummy data (replace with Firebase later)
// -------------------------
data class LostItem(
    val title: String,
    val description: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FounderHomeScreen(
    navController: NavController
) {

    val lostItems = listOf(
        LostItem(
            "Lost Phone",
            "Samsung Galaxy lost near Nairobi CBD"
        ),
        LostItem(
            "Lost Bag",
            "Black backpack lost at bus station"
        ),
        LostItem(
            "Lost Wallet",
            "Brown wallet containing ID and ATM cards"
        )
    )

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Founder Dashboard",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(ROUTE_UPLOAD)
                },
                containerColor = Mygreen
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Upload Lost Item"
                )
            }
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

            // Upload Button
            Button(
                onClick = {
                    navController.navigate(ROUTE_UPLOAD)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(Mygreen)
            ) {

                Icon(
                    Icons.Default.Add,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Upload Lost Item")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Recently Reported Lost Items",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Lost Items List
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(lostItems) { item ->

                    LostItemCard(
                        item = item,
                        navController = navController
                    )

                }
            }
        }
    }
}

// -------------------------
// Lost Item Card
// -------------------------
@Composable
fun LostItemCard(
    item: LostItem,
    navController: NavController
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
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Contact Button
            Button(
                onClick = {
                    navController.navigate(ROUTE_CONTACT)
                },
                colors = ButtonDefaults.buttonColors(Mygreen),
                modifier = Modifier.fillMaxWidth()
            ) {

                Icon(
                    Icons.Default.Phone,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Contact Owner")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FounderHomeScreenPreview() {
    FounderHomeScreen(rememberNavController())
}