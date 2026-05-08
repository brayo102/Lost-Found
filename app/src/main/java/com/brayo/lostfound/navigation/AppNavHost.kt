package com.brayo.lostfound.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.brayo.cartnova.ui.screens.auth.LoGinScreen
import com.brayo.cartnova.ui.screens.auth.RegisterScreen
import com.brayo.cartnova.ui.screens.scaffold.ScaffoldScreen
import com.brayo.lostfound.navigation.ROUTE_ONBOARDING3
import com.brayo.lostfound.ui.screens.admin.AdminDashboardScreen
import com.brayo.lostfound.ui.screens.almost.AlmostScreen
import com.brayo.lostfound.ui.screens.contact.ContactScreen
import com.brayo.lostfound.ui.screens.finish.FinishScreen
import com.brayo.lostfound.ui.screens.founder.FounderHomeScreen
import com.brayo.lostfound.ui.screens.founder.ReporterHomeScreen
import com.brayo.lostfound.ui.screens.home.HomeScreen
import com.brayo.lostfound.ui.screens.items.UploadItemsScreen
import com.brayo.lostfound.ui.screens.onboarding1.OnBoardingScreen1
import com.brayo.lostfound.ui.screens.onboarding2.OnBoardingScreen2
import com.brayo.lostfound.ui.screens.onboarding3.OnBoardingScreen3
import com.brayo.lostfound.ui.screens.splash.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUTE_ONBOARDIND1) {
            OnBoardingScreen1(navController)
        }
        composable(ROUTE_ONBOARDING2) {
            OnBoardingScreen2(navController)
        }


        composable(ROUTE_SCAFFOLD) {
            ScaffoldScreen(navController)
        }
        composable(ROUTE_LOGIN) {
            LoGinScreen( navController)
        }
        composable(ROUTE_Register) {
            RegisterScreen(navController)
        }
        composable(ROUTE_Home) {
            HomeScreen(navController)
        }

        composable(ROUTE_ALMOST) {
            AlmostScreen(navController)
        }
        composable(ROUTE_FINISH) {
            FinishScreen(navController)
        }

        composable(ROUTE_UPLOAD) {
            UploadItemsScreen(navController)
                    }
        composable(ROUTE_CONTACT) {
            ContactScreen(navController)
        }



        composable(ROUTE_REPORTERHOME) {
            ReporterHomeScreen(navController)
        }

        composable(ROUTE_FOUNDERHOME) {
            FounderHomeScreen(navController)
        }
        composable(ROUTE_ADMIN) {
            AdminDashboardScreen(navController)
        }

















    }
}


