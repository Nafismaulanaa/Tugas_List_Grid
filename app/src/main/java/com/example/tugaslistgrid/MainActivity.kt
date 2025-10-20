package com.example.tugaslistgrid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tugaslistgrid.ui.theme.TugasListGridTheme

data class Food(val name: String, val desc: String, val price: String, val imageRes: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TugasListGridTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FoodApp()
                }
            }
        }
    }
}

@Composable
fun FoodApp() {
    var isGrid by remember { mutableStateOf(false) }

    val foodList = listOf(
        Food("Nasi Goreng", "Nasi goreng dengan telur dan ayam suwir", "Rp 13.000", R.drawable.nasigoreng),
        Food("Sate Ayam", "Sate ayam bumbu kacang gurih manis", "Rp 15.000", R.drawable.sateayam),
        Food("Bakso", "Bakso sapi dengan kuah kaldu hangat", "Rp 13.000", R.drawable.bakso),
        Food("Mie Goreng", "Mie goreng pedas manis khas Jawa", "Rp 13.000", R.drawable.miegoreng),
        Food("Soto Ayam", "Soto ayam kuah bening dengan nasi", "Rp 12.000", R.drawable.sotoayam),
        Food("Opor Ayam", "Ayam empuk dengan kuah santan gurih", "Rp 15.000", R.drawable.oporayam)
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFFFFDE7), Color(0xFFE0C8AB))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 24.dp)
                .padding(top = 30.dp, bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Menu Warung Sederhana",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 25.sp
                ),
                textAlign = TextAlign.Center,
                color = Color(0xFF4E342E)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { isGrid = !isGrid },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4E342E)),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    if (isGrid) "Tampilkan Sebagai List" else "Tampilkan Sebagai Grid",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            if (isGrid) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(foodList.size) { index ->
                        FoodCard(foodList[index], isGrid = true)
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(foodList) { food ->
                        FoodCard(food, isGrid = false)
                    }
                }
            }
        }
    }
}

@Composable
fun FoodCard(food: Food, isGrid: Boolean) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(if (isGrid) 1f else 3f / 1f),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.95f)),
        shape = MaterialTheme.shapes.medium
    ) {
        if (isGrid) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(id = food.imageRes),
                    contentDescription = food.name,
                    modifier = Modifier
                        .size(90.dp)
                        .padding(top = 8.dp)
                )
                Text(
                    text = food.name,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF3E2723)
                    ),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = food.price,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD84315)
                    )
                )
            }
        } else {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
            ) {
                Image(
                    painter = painterResource(id = food.imageRes),
                    contentDescription = food.name,
                    modifier = Modifier
                        .size(80.dp)
                        .padding(4.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = food.name,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = Color(0xFF3E2723)
                        )
                    )
                    Text(
                        text = food.desc,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = Color.Gray
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = food.price,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color(0xFFD84315),
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFoodApp() {
    TugasListGridTheme {
        FoodApp()
    }
}