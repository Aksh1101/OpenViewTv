package com.aksh.openviewtv.core.data

import com.aksh.openviewtv.core.model.Video
import com.aksh.openviewtv.core.model.VideoCategory

object FakeVideoRepository {

    private const val SAMPLE_VIDEO =
        "https://storage.googleapis.com/exoplayer-test-media-0/BigBuckBunny_320x180.mp4"

    private val categories = listOf(

        VideoCategory(
            title = "🌿 Nature",
            videos = listOf(
                Video(
                    id = "1",
                    title = "Forest Walk",
                    description = "Take a relaxing walk through peaceful forests surrounded by beautiful trees, birds, and natural sounds.",
                    source = "Nature Relax",
                    thumbnailUrl = null,
                    videoUrl = SAMPLE_VIDEO
                ),
                Video(
                    id = "2",
                    title = "Amazon Rainforest",
                    description = "Explore the world's largest rainforest and discover its incredible wildlife and biodiversity.",
                    source = "National Geographic",
                    thumbnailUrl = null,
                    videoUrl = SAMPLE_VIDEO
                ),
                Video(
                    id = "3",
                    title = "Wildlife Safari",
                    description = "Experience an African safari and observe lions, elephants, giraffes, and more in their natural habitat.",
                    source = "BBC Earth",
                    thumbnailUrl = null,
                    videoUrl = SAMPLE_VIDEO
                ),
                Video(
                    id = "4",
                    title = "Ocean Life",
                    description = "Dive beneath the ocean surface and explore colorful coral reefs and fascinating marine creatures.",
                    source = "Ocean Explorer",
                    thumbnailUrl = null,
                    videoUrl = SAMPLE_VIDEO
                )
            )
        ),

        VideoCategory(
            title = "🚀 Space",
            videos = listOf(
                Video(
                    id = "5",
                    title = "NASA Live",
                    description = "Watch live coverage from NASA featuring missions, launches, and breathtaking views of Earth from space.",
                    source = "NASA",
                    thumbnailUrl = null,
                    videoUrl = null
                ),
                Video(
                    id = "6",
                    title = "Journey to Mars",
                    description = "Learn about humanity's mission to Mars, the challenges involved, and future exploration plans.",
                    source = "NASA",
                    thumbnailUrl = null,
                    videoUrl = null
                ),
                Video(
                    id = "7",
                    title = "James Webb Telescope",
                    description = "Discover the revolutionary James Webb Space Telescope and its remarkable discoveries across the universe.",
                    source = "ESA",
                    thumbnailUrl = null,
                    videoUrl = null
                ),
                Video(
                    id = "8",
                    title = "Inside the ISS",
                    description = "Take a tour inside the International Space Station and see how astronauts live and work in orbit.",
                    source = "NASA",
                    thumbnailUrl = null,
                    videoUrl = null
                )
            )
        ),

        VideoCategory(
            title = "✈ Travel",
            videos = listOf(
                Video(
                    id = "9",
                    title = "Japan in 4K",
                    description = "Experience Japan's vibrant cities, peaceful temples, and breathtaking landscapes in stunning 4K.",
                    source = "Travel XP",
                    thumbnailUrl = null,
                    videoUrl = null
                ),
                Video(
                    id = "10",
                    title = "Norway Road Trip",
                    description = "Drive through Norway's majestic fjords, mountains, and scenic coastal highways.",
                    source = "Scenic World",
                    thumbnailUrl = null,
                    videoUrl = null
                ),
                Video(
                    id = "11",
                    title = "Swiss Alps",
                    description = "Enjoy panoramic views of the Swiss Alps, charming villages, and snow-covered mountain peaks.",
                    source = "Adventure TV",
                    thumbnailUrl = null,
                    videoUrl = null
                ),
                Video(
                    id = "12",
                    title = "Kerala Backwaters",
                    description = "Cruise through Kerala's peaceful backwaters and experience its rich culture and natural beauty.",
                    source = "India Travel",
                    thumbnailUrl = null,
                    videoUrl = null
                )
            )
        ),

        VideoCategory(
            title = "📚 Education",
            videos = listOf(
                Video(
                    id = "13",
                    title = "AI Basics",
                    description = "A beginner-friendly introduction to Artificial Intelligence, Machine Learning, and modern AI applications.",
                    source = "freeCodeCamp",
                    thumbnailUrl = null,
                    videoUrl = null
                ),
                Video(
                    id = "14",
                    title = "History of Rome",
                    description = "Explore the rise and fall of one of history's greatest civilizations and its lasting legacy.",
                    source = "History Channel",
                    thumbnailUrl = null,
                    videoUrl = null
                ),
                Video(
                    id = "15",
                    title = "Quantum Physics",
                    description = "Understand the fascinating principles of quantum mechanics explained in an engaging and accessible way.",
                    source = "Veritasium",
                    thumbnailUrl = null,
                    videoUrl = null
                ),
                Video(
                    id = "16",
                    title = "The Solar System",
                    description = "Journey across our solar system and learn about the planets, moons, asteroids, and the Sun.",
                    source = "Kurzgesagt",
                    thumbnailUrl = null,
                    videoUrl = null
                )
            )
        )
    )

    fun getCategories(): List<VideoCategory> = categories

    fun getVideo(id: String): Video? {
        return categories
            .flatMap { it.videos }
            .firstOrNull { it.id == id }
    }
}