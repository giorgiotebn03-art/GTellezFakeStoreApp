package com.pjsoft.fakestoreapp.sceens

import android.R
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.pjsoft.fakestoreapp.Services.ProductService
import com.pjsoft.fakestoreapp.components.ProductCard
import com.pjsoft.fakestoreapp.models.Product
import com.pjsoft.fakestoreapp.ui.theme.FakeStoreAppTheme
import com.pjsoft.fakestoreapp.ui.theme.Indigo
import com.pjsoft.fakestoreapp.ui.theme.ProductDetailScreenRoute
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext
import okhttp3.internal.notifyAll
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import androidx.navigation.compose.rememberNavController
import com.pjsoft.fakestoreapp.HomeScreen
import com.pjsoft.fakestoreapp.ui.theme.HomeScreenRoute
import com.pjsoft.fakestoreapp.ui.theme.Orange

@Composable
fun ProductDetailScreen(
    id : Int,
    navController: NavController
) {
    var product by remember {
        mutableStateOf<Product?>(null)
    }

    LaunchedEffect(true) {
        try {
            val retrofit = Retrofit
                .Builder()
                .baseUrl("https://fakestoreapi.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
            val service = retrofit.create(ProductService::class.java)
            val result = withContext(Dispatchers.IO) {
                service.getProductById(id)
            }
            product = result
            Log.i("ProductDetailScreen", product.toString())
        } catch (e: Exception) {
            Log.e("ProductDetailScreen", e.toString())
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Indigo)
            .padding(top = 14.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(top = 25.dp, bottom = 15.dp, end = 5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
            ) {
                Button(
                    onClick = {
                        navController.navigate(HomeScreenRoute)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent
                    )
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Atrás",
                        tint = Color.White,
                        modifier = Modifier.size(35.dp),
                        )
                }
            }
            Box(
                modifier = Modifier
                    .padding(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.ShoppingCart,
                    contentDescription = "Carrito de compras",
                    tint = Color.White,
                    modifier = Modifier.size(35.dp)
                )
            }
        }

        if (product == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column (
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                product?.let {
                    Column (
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .padding(20.dp)
                    ){
                        Text(text = it.title,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 25.sp,
                            modifier = Modifier
                                .padding(5.dp))
                        Text(text = "${it.rating.rate} || ${it.rating.count} reseñas",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp)
                        AsyncImage(
                            model = it.image,
                            contentDescription = it.title,
                            modifier = Modifier
                                .size(250.dp)
                                .padding(20.dp),
                            contentScale = ContentScale.Inside
                        )
                    }
                    Column (
                        modifier = Modifier
                            .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                            .fillMaxSize()
                            .background(Color.White)

                    ) {
                        Column(
                            modifier = Modifier
                                .weight(5f)
                                .padding(start = 10.dp, top = 10.dp)
                                .verticalScroll(rememberScrollState())
                        ) {
                            Text(text = it.title,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                modifier = Modifier
                                    .padding(12.dp)
                            )
                            Text(text = it.category,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                modifier = Modifier
                                    .padding(12.dp))

                            Text(text = it.description,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                modifier = Modifier
                                    .padding(12.dp))

                            Text(text = "${it.rating.rate} || ${it.rating.count} reseñas",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                modifier = Modifier
                                    .padding(top = 5.dp, bottom = 5.dp, start = 10.dp)
                            )
                        }
                            Row (
                                modifier = Modifier
                                    .weight(1f)
                            ){
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(10.dp)
                                ){
                                    Text(text = "$ ${it.price}",
                                        color = Orange,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 35.sp,
                                        modifier = Modifier
                                            .padding(start = 10.dp)
                                        )
                                }
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(topStart = 18.dp))
                                        .background(Orange)
                                        .weight(1f)
                                        .padding(10.dp)
                                ){
                                    Text(text = "+ Add",
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 25.sp
                                        )
                                }
                            }
                    }
                }

            }
        }
    }
}


@Preview
@Composable
fun ProductDetailPreview(){
    FakeStoreAppTheme {
        ProductDetailScreen(
            2,
            rememberNavController())
    }
}
