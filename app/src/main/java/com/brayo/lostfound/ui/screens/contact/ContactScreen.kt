package com.brayo.lostfound.ui.screens.contact

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.navigation.NavController
import com.brayo.lostfound.navigation.ROUTE_Home
import com.brayo.lostfound.navigation.ROUTE_LOGIN
import com.brayo.lostfound.ui.theme.Mygreen
import com.brayo.lostfound.ui.theme.Myyellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactScreen(navController: NavController) {

    var selectedIndex by remember { mutableStateOf(1) }
    val mContext = LocalContext.current

    Scaffold(

        // 🔝 TOP BAR
        topBar = {
            TopAppBar(
                title = { Text("Connect with one another") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Myyellow,
                    titleContentColor = Mygreen
                )
            )
        },

        // 🔻 BOTTOM BAR (cleaned duplicates but same behavior)
        bottomBar = {
            NavigationBar(containerColor = Myyellow) {

                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Login") },
                    label = { Text("Login") },
                    selected = selectedIndex == 1,
                    onClick = {
                        selectedIndex = 1
                        navController.navigate(ROUTE_LOGIN)
                    }
                )

                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = selectedIndex == 0,
                    onClick = {
                        selectedIndex = 0
                        navController.navigate(ROUTE_Home)
                    }
                )
            }
        },

        // ➕ FAB
        floatingActionButton = {
            FloatingActionButton(
                onClick = { },
                containerColor = Myyellow
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // 📩 SMS
            Button(
                onClick = {
                    val smsIntent = Intent(Intent.ACTION_SENDTO).apply {
                        data = "smsto:0742903669".toUri()
                        putExtra("sms_body", "Hello, how are you?")
                    }
                    mContext.startActivity(smsIntent)
                },
                colors = ButtonDefaults.buttonColors(Mygreen),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Person, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Send Message")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 📞 CALL
            Button(
                onClick = {
                    val callIntent = Intent(Intent.ACTION_DIAL).apply {
                        data = "tel:0720245837".toUri()
                    }
                    mContext.startActivity(callIntent)
                },
                colors = ButtonDefaults.buttonColors(Mygreen),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Call, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Call")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 📧 EMAIL (NEW)
            Button(
                onClick = {
                    val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                        data = "mailto:example@email.com".toUri()
                        putExtra(Intent.EXTRA_SUBJECT, "Lost & Found Inquiry")
                        putExtra(Intent.EXTRA_TEXT, "Hello, I'm contacting you about an item.")
                    }
                    mContext.startActivity(emailIntent)
                },
                colors = ButtonDefaults.buttonColors(Mygreen),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.Email, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Send Email")
            }

            // 🔙 GO BACK BUTTON
            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    navController.popBackStack()
                },
                colors = ButtonDefaults.buttonColors(Myyellow),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.Default.ArrowBack, contentDescription = null)

                Spacer(modifier = Modifier.width(8.dp))

                Text("Go Back")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ContactScreenPreview() {
    ContactScreen(navController = androidx.navigation.compose.rememberNavController())
}