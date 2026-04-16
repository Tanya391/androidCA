package com.example.tanya

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay


data class FoodItem(val name: String, val price: String, val rating: Int, val imageRes: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FoodOrderingApp() }
    }
}

@Composable
fun FoodOrderingApp() {
    var showMainScreen by remember { mutableStateOf(false) }
    if (!showMainScreen) {
        SplashScreen(onTimeout = { showMainScreen = true })
    } else {
        MenuScreen()
    }
}

@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(3000)
        onTimeout()
    }
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Foodie App", style = MaterialTheme.typography.headlineMedium)
    }
}

@Composable
fun MenuScreen() {
    var isLoading by remember { mutableStateOf(true) }
    val foodList = remember { mutableStateListOf<FoodItem>() }
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        delay(2000)

        foodList.addAll(listOf(
            FoodItem("Cheese Burger", "$8.99", 4, R.drawable.burger),
            FoodItem("Pizza", "$12.50", 5, R.drawable.pizza),
            FoodItem("White Sauce Pasta", "$10.00", 3, R.drawable.pasta)
        ))
        isLoading = false
    }

    if (isLoading) {
        LinearProgressIndicator(Modifier.fillMaxWidth())
    } else {
        LazyColumn {
            items(foodList) { item ->
                FoodCard(item) {
                    Toast.makeText(context, item.name, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

@Composable
fun FoodCard(item: FoodItem, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().padding(8.dp).clickable { onClick() }) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {

            Image(
                painter = painterResource(id = item.imageRes),
                contentDescription = null,
                modifier = Modifier.size(60.dp)
            )
            Column(Modifier.padding(start = 16.dp)) {
                Text(item.name, fontWeight = FontWeight.Bold)
                Text(item.price)
                CustomRatingBar(item.rating)
            }
        }
    }
}

@Composable
fun CustomRatingBar(initialRating: Int) {
    var rating by remember { mutableIntStateOf(initialRating) }
    Row {
        repeat(5) { index ->
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = if (index < rating) Color.Red else Color.LightGray,
                modifier = Modifier.clickable { rating = index + 1 }
            )
        }
    }
}