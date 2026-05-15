package com.nitin.travelagency.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.nitin.travelagency.components.BottomNavigationBar
import com.nitin.travelagency.navigation.Screen
import com.nitin.travelagency.ui.theme.AccentTeal
import com.nitin.travelagency.models.SampleDestinations

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            item { HeaderSection() }
            item { SearchBar() }
            item { CategorySection() }
            item {
                Text(
                    "Trending Now",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(16.dp),
                    fontWeight = FontWeight.Bold
                )
            }
            item {
                LazyRow(contentPadding = PaddingValues(horizontal = 16.dp)) {
                    items(SampleDestinations) { dest ->
                        DestinationCard(dest) {
                            navController.navigate(Screen.Details.createRoute(dest.id))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HeaderSection() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Good Morning, traveler!", style = MaterialTheme.typography.bodyLarge)
        Text(
            "Where to next?",
            style = MaterialTheme.typography.displaySmall,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

@Composable
fun SearchBar() {
    OutlinedTextField(
        value = "",
        onValueChange = {},
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        placeholder = { Text("Search destinations, hotels...") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(focusedContainerColor = MaterialTheme.colorScheme.surface)
    )
}

@Composable
fun DestinationCard(destination: com.nitin.travelagency.models.Destination, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(280.dp)
            .height(380.dp)
            .padding(end = 16.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp)
    ) {
        Box {
            AsyncImage(
                model = coil.request.ImageRequest.Builder(androidx.compose.ui.platform.LocalContext.current)
                    .data(destination.imageUrl)
                    .crossfade(true)
                    .allowHardware(true) // Required for some emulators
                    .listener(
                        onStart = { println("COIL_DEBUG: Starting load for ${destination.imageUrl}") },
                        onError = { _, result ->
                            println("COIL_DEBUG: Failed! Error: ${result.throwable.message}")
                            result.throwable.printStackTrace()
                        },
                        onSuccess = { _, _ -> println("COIL_DEBUG: Success!") }
                    )
                    .build(),
                contentDescription = destination.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(16.dp)
            ) {
                Text(destination.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                Text(destination.location, color = Color.White.copy(0.8f))
            }
        }
    }
}

@Composable
fun CategorySection() {
    val categories = listOf("All", "Beaches", "Mountains", "Cities", "Forests", "Desert")
    var selectedCategory by remember { mutableStateOf("All") }

    Column {
        Text(
            text = "Categories",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, bottom = 12.dp),
            fontWeight = FontWeight.Bold
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(categories) { category ->
                CategoryItem(
                    name = category,
                    isSelected = selectedCategory == category,
                    onClick = { selectedCategory = category }
                )
            }
        }
    }
}

@Composable
fun CategoryItem(name: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        color = if (isSelected) AccentTeal else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
        contentColor = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
    ) {
        Text(
            text = name,
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
        )
    }
}
