package com.brayo.lostfound.ui.screens.founder

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.brayo.lostfound.R
import com.brayo.lostfound.navigation.ROUTE_UPLOAD
import com.brayo.lostfound.navigation.ROUTE_CONTACT
import com.brayo.lostfound.ui.theme.Mygreen

// -------------------------
// Dummy data (replace with Firebase later)
// -------------------------
data class FoundItem(
    val title: String,
    val description: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReporterHomeScreen(
    navController: NavController
) {

    val items = listOf(
        FoundItem("Found Phone", "iPhone found near university gate"),
        FoundItem("Found Bag", "Blue backpack left in matatu"),
        FoundItem("Found ID", "National ID found in town area")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Finder Dashboard") }
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(ROUTE_UPLOAD)
                },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Search, contentDescription = "Report Found Item")
            }
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .paint(
                    painter = painterResource(R.drawable.img),
                    contentScale = ContentScale.FillBounds
                )
                .padding(padding)
                .padding(16.dp)
        ) {

            // Upload shortcut button
            Button(
                onClick = {
                    navController.navigate(ROUTE_UPLOAD)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Search, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Report Found Item")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Found Items",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items) { item ->
                    FoundCard(item = item, navController = navController)
                }
            }
        }
    }
}

// -------------------------
// Card UI for each found item
// -------------------------
@Composable
fun FoundCard(
    item: FoundItem,
    navController: NavController
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = item.title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = item.description,
                style = MaterialTheme.typography.bodyMedium,
                color = Mygreen
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 🔥 Navigate to Contact Screen
            TextButton(
                onClick = {
                    navController.navigate(ROUTE_CONTACT)
                }
            ) {
                Text("Contact Owner")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ReporterHomeScreenPreview() {
    ReporterHomeScreen(rememberNavController())
}