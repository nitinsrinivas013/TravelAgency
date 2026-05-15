package com.nitin.travelagency.models

data class Destination(
    val id: String,
    val name: String,
    val location: String,
    val description: String,
    val imageUrl: String,
    val rating: Double,
    val price: String,
)
val SampleDestinations = listOf(
    Destination(
        id = "1",
        name = "Santorini",
        location = "Greece",
        description = "Experience the breathtaking sunsets and iconic blue-domed churches of Oia. This volcanic island offers stunning caldera views and crystal-clear Aegean waters.",
        imageUrl = "https://images.unsplash.com/photo-1570077188670-e3a8d69ac5ff?q=80&w=1000&auto=format&fit=crop",
        rating = 4.9,
        price = "$1,200"
    ),
    Destination(
        id = "2",
        name = "Kyoto",
        location = "Japan",
        description = "Step back in time in the city of ten thousand shrines. Explore the Arashiyama Bamboo Grove, the golden Kinkaku-ji temple, and traditional tea houses in Gion.",
        imageUrl = "https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e?q=80&w=1000&auto=format&fit=crop",
        rating = 4.8,
        price = "$950"
    ),
    Destination(
        id = "3",
        name = "Bali",
        location = "Indonesia",
        description = "A tropical paradise known for its forested volcanic mountains, iconic rice paddies, beaches, and coral reefs. Perfect for spiritual growth and surfing.",
        imageUrl = "https://images.unsplash.com/photo-1537996194471-e657df975ab4?q=80&w=1000&auto=format&fit=crop",
        rating = 4.7,
        price = "$800"
    ),
    Destination(
        id = "4",
        name = "Amalfi Coast",
        location = "Italy",
        description = "A 50-kilometer stretch of coastline along the southern edge of Italy’s Sorrentine Peninsula. It is a popular holiday destination with sheer cliffs and a rugged shoreline.",
        imageUrl = "https://images.unsplash.com/photo-1533105079780-92b9be482077?q=80&w=1000&auto=format&fit=crop",
        rating = 4.9,
        price = "$1,500"
    ),
    Destination(
        id = "5",
        name = "Swiss Alps",
        location = "Switzerland",
        description = "The Alps are the highest and most extensive mountain range system that lies entirely in Europe. Famous for skiing, mountaineering, and scenic train rides.",
        imageUrl = "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?q=80&w=1000&auto=format&fit=crop",
        rating = 4.9,
        price = "$2,100"
    ),
    Destination(
        id = "6",
        name = "Machu Picchu",
        location = "Peru",
        description = "An Incan citadel set high in the Andes Mountains. Built in the 15th century and later abandoned, it’s renowned for its sophisticated dry-stone walls.",
        imageUrl = "https://images.unsplash.com/photo-1587590227264-0ac64ce63ce8?q=80&w=1000&auto=format&fit=crop",
        rating = 4.8,
        price = "$1,100"
    )
)