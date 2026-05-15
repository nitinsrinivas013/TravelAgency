package com.nitin.travelagency.screens

import com.nitin.travelagency.models.Destination
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.nitin.travelagency.components.BottomNavigationBar
import com.nitin.travelagency.navigation.Screen
import com.nitin.travelagency.models.SampleDestinations
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreScreen(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Explore Worlds", fontWeight = FontWeight.Bold) }
            )
        },
        bottomBar = { BottomNavigationBar(navController) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            // Category Quick Filters
            CategorySection()

            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalItemSpacing = 16.dp
            ) {
                items(SampleDestinations) { destination ->
                    ExploreItem(destination) {
                        navController.navigate(Screen.Details.createRoute(destination.id))
                    }
                }
            }
        }
    }
}

@Composable
fun ExploreItem(destination: com.nitin.travelagency.models.Destination, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(20.dp)
    ) {
        Box {
            AsyncImage(
                model = destination.imageUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth()
            )
            Surface(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth(),
                color = androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.4f)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    Text(destination.name, color = androidx.compose.ui.graphics.Color.White, fontWeight = FontWeight.Bold)
                    Text(destination.location, color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                }
            }
        }
    }
}

// Add this import at the top of ExploreScreen.kt if you put the model in a different file


val SampleDestinations = listOf(
    Destination(
        id = "1",
        name = "Santorini",
        location = "Greece",
        description = "Stunning sunsets and white-washed buildings.",
        imageUrl = "https://images.unsplash.com/photo-1570077188670-e3a8d69ac5ff",
        rating = 4.9,
        price = "$1200"
    ),
    Destination(
        id = "2",
        name = "Bali",
        location = "Indonesia",
        description = "Tropical paradise with lush jungles and beaches.",
        imageUrl = "https://images.unsplash.com/photo-1537996194471-e657df975ab4",
        rating = 4.8,
        price = "$800"
    ),
    Destination(
        id = "3",
        name = "Paris",
        location = "France",
        description = "The city of lights and romance.",
        imageUrl = "https://images.unsplash.com/photo-1502602898657-3e91760cbb34",
        rating = 4.7,
        price = "$1500"
    ),
    Destination(
        id = "4",
        name = "Kyoto",
        location = "Japan",
        description = "Historical temples and beautiful gardens.",
        imageUrl = "https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e",
        rating = 4.9,
        price = "$1100"
    )
)