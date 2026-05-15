package com.nitin.travelagency.screens

import androidx.compose.foundation.shape.CircleShape

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.nitin.travelagency.ui.theme.AccentTeal
import com.nitin.travelagency.models.SampleDestinations
@Composable
fun TripDetailsScreen(navController: NavController, destinationId: String?) {
    val destination = SampleDestinations.find { it.id == destinationId } ?: SampleDestinations[0]
    val scrollState = rememberScrollState()

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // Hero Image Header
            Box(modifier = Modifier.fillMaxWidth().height(400.dp)) {
                AsyncImage(
                    model = destination.imageUrl,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                // Back Button Overlay
                IconButton(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.padding(16.dp).background(Color.White.copy(0.3f), RoundedCornerShape(12.dp))
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White)
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(listOf(Color.Transparent, MaterialTheme.colorScheme.background))
                        )
                )
            }

            // Content Section
            Column(modifier = Modifier.padding(horizontal = 24.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text(destination.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Text(destination.location, color = Color.Gray)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = null, tint = Color(0xFFFFD700))
                        Text(destination.rating.toString(), fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text("Description", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Text(
                    destination.description + " This destination offers a unique blend of heritage, adventure, and luxury. Ideal for travelers seeking both relaxation and cultural immersion.",
                    color = Color.Gray,
                    lineHeight = 24.sp,
                    modifier = Modifier.padding(vertical = 12.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Itinerary Section
                Text("Itinerary", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                TimelineItem("Day 1", "Arrival and Welcome Dinner")
                TimelineItem("Day 2", "Guided City Tour and Photography")
                TimelineItem("Day 3", "Beach relaxation and Sunsets")

                Spacer(modifier = Modifier.height(32.dp))

                // Bottom Action Bar
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 32.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Total Price", color = Color.Gray)
                        Text(destination.price, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = AccentTeal)
                    }
                    Button(
                        onClick = { /* Booking Logic */ },
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.height(56.dp).width(180.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentTeal)
                    ) {
                        Text("Book Now", fontSize = 18.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun TimelineItem(day: String, activity: String) {
    Row(modifier = Modifier.padding(vertical = 8.dp), verticalAlignment = Alignment.Top) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(AccentTeal))
            Box(modifier = Modifier.width(2.dp).height(40.dp).background(Color.LightGray))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(day, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = AccentTeal)
            Text(activity, fontSize = 16.sp)
        }
    }
}