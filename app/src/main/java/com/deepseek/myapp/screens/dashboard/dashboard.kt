package com.deepseek.myapp.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.deepseek.myapp.data.AuthViewModel
import com.deepseek.myapp.navigation.ROUTE_ADDPRODUCT
import com.deepseek.myapp.navigation.ROUTE_MYINTENTS
import com.deepseek.myapp.navigation.ROUTE_PRODUCTSLIST
import com.deepseek.myapp.screens.Homescreen.HomeCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavHostController){
    val context= LocalContext.current
    val myauth= AuthViewModel(navController,context)
    Scaffold(
        //topbar
        topBar = {
            TopAppBar(
                title={Text("welcome to my app")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFD0BCFF),
                    titleContentColor = Color.Blue
                ),
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Settings,
                            contentDescription = "icon")
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Person,
                            contentDescription = "icon")
                    }//logout
                    IconButton(onClick = { myauth.logout()}){
                        Icon(
                            Icons.Default.ExitToApp,
                            contentDescription = "close icon"

                        )
                    }
                }
            )
        },
        //bottom bar
        bottomBar = {
//            BottomAppBar(
//                containerColor = Color(0xFFD0BCFF),
//                contentColor = Color.Blue
//            ) {
//                Text("bottom bar")
//            }
            NavigationBar() {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(Icons.Default.Home, contentDescription = "home icon")
                    },
                    label = {Text("HOME")}
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = {
                        Icon(Icons.Default.Settings, contentDescription = "setting icon")
                    },
                    label = {Text("Settings")}
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = {
                        Icon(Icons.Default.Person, contentDescription = "home icon")
                    },
                    label = {Text("profile")}
                )

            }
        },
        //floating action button
        floatingActionButton = {
            FloatingActionButton(onClick = {navController.navigate(ROUTE_ADDPRODUCT)}) {
                Icon(Icons.Default.Add, contentDescription = "add icon")
            }
        }
    ) {innerpadding ->
        Column(
            modifier = Modifier
                .padding(innerpadding)
                .fillMaxSize(),
            verticalArrangement =Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Row {
                HomeCard(title = "ADD Product", background = Color.Blue, onClick = {navController.navigate(ROUTE_ADDPRODUCT)})

                HomeCard(title = "Update Product", background = Color.Magenta, onClick = {})
            }
            Row {
                HomeCard(title = "Product list", background = Color.Gray, onClick = {})
                HomeCard(title = "delete product", background = Color.Red, onClick = {})
            }
            Row {
                HomeCard(title = "Product list", background = Color.Gray, onClick = {navController.navigate(
                    ROUTE_PRODUCTSLIST)
                })
                HomeCard(title = "myintents", background = Color.Red, onClick = {navController.navigate(
                    ROUTE_MYINTENTS
                )})

            }

        }

    }

}


@Preview(showBackground = true)
@Composable
fun dashboardpreview(){
    DashboardScreen(rememberNavController())
}
