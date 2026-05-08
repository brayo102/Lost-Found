package com.brayo.lostfound.ui.screens.onboarding3
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.brayo.lostfound.navigation.ROUTE_Home
import com.brayo.lostfound.navigation.ROUTE_Register

@Composable
fun OnBoardingScreen3(
    navController: NavController
){
    Column(
        modifier = Modifier.fillMaxSize()

    ) {

    }



}


@Preview(showBackground = true)
@Composable
fun OnBoardingScreen3Preview(){
    OnBoardingScreen3(rememberNavController())

}

