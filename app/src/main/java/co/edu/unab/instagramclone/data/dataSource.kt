package co.edu.unab.instagramclone.data

import co.edu.unab.instagramclone.model.Post
import co.edu.unab.instagramclone.model.Story


object DataSource {

    fun getPosts(): List<Post> = listOf(
        Post(
            id = 1,
            username = "android_developer",
            profileImageUrl = "https://picsum.photos/seed/user1/200/200",
            imageUrl = "https://picsum.photos/seed/post1/800/800",
            likes = 1204,
            caption = "Explorando Jetpack Compose  #Android #Kotlin"
        ),
        Post(
            id = 2,
            username = "kotlin_ninja",
            profileImageUrl = "https://picsum.photos/seed/user2/200/200",
            imageUrl = "https://picsum.photos/seed/post2/800/800",
            likes = 847,
            caption = "Data classes son la mejor feature de Kotlin ",
            isLiked = true
        ),
        Post(
            id = 3,
            username = "compose_ui",
            profileImageUrl = "https://picsum.photos/seed/user3/200/200",
            imageUrl = "https://picsum.photos/seed/post3/800/800",
            likes = 3456,
            caption = "Material 3 + Compose = tremenda combinación "
        ),
        Post(
            id = 4,
            username = "google_devs",
            profileImageUrl = "https://picsum.photos/seed/user4/200/200",
            imageUrl = "https://picsum.photos/seed/post4/800/800",
            likes = 12891,
            caption = "Android 15 trae mejoras brutales de rendimiento "
        ),
        Post(
            id = 5,
            username = "mobile_craft",
            profileImageUrl = "https://picsum.photos/seed/user5/200/200",
            imageUrl = "https://picsum.photos/seed/post5/800/800",
            likes = 629,
            caption = "LazyColumn vs RecyclerView... la guerra sigue "
        ),
        Post(
            id = 6,
            username = "ux_android",
            profileImageUrl = "https://picsum.photos/seed/user6/200/200",
            imageUrl = "https://picsum.photos/seed/post6/800/800",
            likes = 2103,
            caption = "Animaciones fluidas con Compose se ven demasiado bien ",
            isLiked = true
        ),
        Post(
            id = 7,
            username = "dev_colombia",
            profileImageUrl = "https://picsum.photos/seed/user7/200/200",
            imageUrl = "https://picsum.photos/seed/post7/800/800",
            likes = 445,
            caption = "Coil hace muy fácil cargar imágenes en Compose "
        ),
        Post(
            id = 8,
            username = "code_master",
            profileImageUrl = "https://picsum.photos/seed/user8/200/200",
            imageUrl = "https://picsum.photos/seed/post8/800/800",
            likes = 985,
            caption = "Probando el feed completo y quedó bastante decente "
        ),
        Post(
            id = 9,
            username = "jetpack_fan",
            profileImageUrl = "https://picsum.photos/seed/user9/200/200",
            imageUrl = "https://picsum.photos/seed/post9/800/800",
            likes = 1760,
            caption = "Las stories horizontales con LazyRow quedan limpias "
        ),
        Post(
            id = 10,
            username = "compose_lab",
            profileImageUrl = "https://picsum.photos/seed/user10/200/200",
            imageUrl = "https://picsum.photos/seed/post10/800/800",
            likes = 3021,
            caption = "Proyecto funcional, cero excusas para no entregarlo "
        )
    )

    fun getStories(): List<Story> = listOf(
        Story(
            id = 1,
            username = "Tu historia",
            profileImageUrl = "https://picsum.photos/seed/s1/200/200",
            hasSeen = false
        ),
        Story(
            id = 2,
            username = "android_dev",
            profileImageUrl = "https://picsum.photos/seed/s2/200/200",
            hasSeen = false
        ),
        Story(
            id = 3,
            username = "kotlin_fan",
            profileImageUrl = "https://picsum.photos/seed/s3/200/200",
            hasSeen = false
        ),
        Story(
            id = 4,
            username = "google_io",
            profileImageUrl = "https://picsum.photos/seed/s4/200/200",
            hasSeen = true
        ),
        Story(
            id = 5,
            username = "compose_col",
            profileImageUrl = "https://picsum.photos/seed/s5/200/200",
            hasSeen = false
        ),
        Story(
            id = 6,
            username = "lazy_row",
            profileImageUrl = "https://picsum.photos/seed/s6/200/200",
            hasSeen = true
        ),
        Story(
            id = 7,
            username = "coil_user",
            profileImageUrl = "https://picsum.photos/seed/s7/200/200",
            hasSeen = false
        )
    )
}