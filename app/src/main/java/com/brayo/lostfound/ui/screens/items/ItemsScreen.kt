package com.brayo.lostfound.ui.screens.items

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.brayo.lostfound.R
import com.brayo.lostfound.navigation.ROUTE_Home
import com.brayo.lostfound.ui.theme.Mygreen
import com.google.firebase.database.FirebaseDatabase

@Composable
fun UploadItemsScreen(navController: NavController) {

    val context = LocalContext.current

    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var type by remember { mutableStateOf("Lost") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .paint(
                painter = painterResource(R.drawable.img),
                contentScale = ContentScale.FillBounds
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Upload Item", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Item Title") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = location,
            onValueChange = { location = it },
            label = { Text("Location") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {

            Button(onClick = { type = "Lost" }) {

                Text("Lost")
            }
            Button(onClick = { type = "Found" }) {
                Text("Found")
            }
        }

        Button(
            onClick = {

                // ✅ validation
                if (title.isBlank() ||
                    description.isBlank() ||
                    location.isBlank() ||
                    phone.isBlank()
                ) {
                    Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                // ✅ Firebase reference
                val ref = FirebaseDatabase.getInstance()
                    .getReference("Items")
                    .push()

                val itemData = hashMapOf(
                    "id" to ref.key,
                    "title" to title,
                    "description" to description,
                    "location" to location,
                    "phone" to phone,
                    "type" to type
                )

                // ✅ Save to Firebase
                ref.setValue(itemData)
                    .addOnSuccessListener {
                        Toast.makeText(context, "Item submitted successfully", Toast.LENGTH_LONG).show()

                        // clear fields (better UX, same functionality)
                        title = ""
                        description = ""
                        location = ""
                        phone = ""

                        navController.navigate(ROUTE_Home)
                    }
                    .addOnFailureListener {
                        Toast.makeText(context, "Failed to submit item", Toast.LENGTH_LONG).show()
                    }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(Mygreen),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Submit")
        }
    }
}
@Preview(showBackground = true)
@Composable
fun UploadItemsPreview() {
    UploadItemsScreen(rememberNavController())

}
