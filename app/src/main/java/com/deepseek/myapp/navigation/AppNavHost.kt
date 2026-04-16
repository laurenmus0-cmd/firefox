package com.deepseek.myapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.deepseek.myapp.screens.dashboard.DashboardScreen
import com.deepseek.myapp.screens.login.LoginScreen
import com.deepseek.myapp.screens.register.RegisterScreen
import com.deepseek.myapp.screens.splashscreen.SplashScreen
import com.deepseek.myapp.screens.demo.IntentScreen
import com.deepseek.myapp.screens.products.AddProductScreen
import com.deepseek.myapp.screens.products.ProductListScreen

@Composable
fun AppNavHost(
    modifier: Modifier= Modifier,
   navController: NavHostController= rememberNavController() ,
    startDestination: String=ROUTE_SPLASH
){
    NavHost(
        navController=navController,
        modifier=modifier,
        startDestination = startDestination
    ){
        composable (ROUTE_LOGIN){
        LoginScreen(navController)
        }
        composable(ROUTE_REGISTER) {
            RegisterScreen(navController)
        }
        composable (ROUTE_DASHBOARD){
            DashboardScreen(navController)
        }
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUTE_ADDPRODUCT) {
            AddProductScreen(navController)
        }
        composable(ROUTE_MYINTENTS) {
            IntentScreen(navController)
        }
        composable(ROUTE_PRODUCTSLIST) {
            ProductListScreen(navController)
        }

    }

}