package com.deepseek.myapp.screens.products

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.deepseek.myapp.data.ProductViewModel
import com.deepseek.myapp.models.Product

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(navController: NavHostController){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Product List")},
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Cyan,
                )
            )
        }
    ){ innerPadding ->
        var context= LocalContext.current
        var myproductviewmodel= ProductViewModel(navController, context)
        val product= remember { mutableStateOf(Product("","","","","")) }
        val products=remember { mutableStateListOf<Product>()}

        //fetch products
        LaunchedEffect(Unit) {
            myproductviewmodel.allProducts(product,products)
        }
        LazyColumn(modifier = Modifier.padding(innerPadding)){
            items(products){
                item ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                ){
                    Column(modifier = Modifier.padding(10.dp)) {
                        //image preview
                        AsyncImage(
                            model = item.imageUrl,
                            contentDescription = "product",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(200.dp)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(text = "Name: ${item.name}")
                        Text(text = "Price: ${item.price}")
                        Text(text = "Description: ${item.description}")
                    }
                }
            }
        }
    }
}

@Composable
fun Products(x0: String, x1: String) {
    TODO("Not yet implemented")
}

@Preview(showBackground = true)
@Composable
fun ProductListPreview(){
    ProductListScreen(rememberNavController())
}
