package dev.aalan.estados

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.aalan.estados.ui.theme.EstadosTheme




class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            EstadosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(navController)
        }
        composable("colors") {
            ColorsScreen(navController)
        }
        composable("profiles") {
            ProfilesScreen(navController)
        }
        composable("trivia") {
            TriviaScreen(navController)
        }
        composable("emoji_map") {
            EmojiMapScreen(navController)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🎯 Ejemplos de Navegación")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE8F5E9)
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NavigationButton(
                text = "🌈 Navegación entre Colores",
                onClick = { navController.navigate("colors") }
            )

            NavigationButton(
                text = "👤 Perfiles de Usuarios",
                onClick = { navController.navigate("profiles") }
            )

            NavigationButton(
                text = "💡 Juego de Trivia",
                onClick = { navController.navigate("trivia") }
            )

            NavigationButton(
                text = "🗺️ Mapa con Emojis",
                onClick = { navController.navigate("emoji_map") }
            )
        }
    }
}

@Composable
fun NavigationButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        shape = RoundedCornerShape(30.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFF5C6BC0)
        )
    ) {
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColorsScreen(navController: NavController) {
    val colors = listOf(
        Color(0xFFFF5252) to "Rojo",
        Color(0xFF448AFF) to "Azul",
        Color(0xFF69F0AE) to "Verde",
        Color(0xFFFFD740) to "Amarillo"
    )
    var selectedColor by remember { mutableStateOf(colors[0]) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🌈 Navegación entre Colores") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Text("←", fontSize = 24.sp)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = selectedColor.first,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = selectedColor.second,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            colors.forEach { (color, name) ->
                Button(
                    onClick = { selectedColor = color to name },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = color)
                ) {
                    Text(name, fontSize = 18.sp, color = Color.White)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfilesScreen(navController: NavController) {
    val profiles = listOf(
        "👨‍💻 Desarrollador" to "Crea apps increíbles",
        "🎨 Diseñador" to "Hace interfaces hermosas",
        "📊 Analista" to "Trabaja con datos",
        "🎓 Estudiante" to "Siempre aprendiendo"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("👤 Perfiles de Usuarios") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Text("←", fontSize = 24.sp)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            profiles.forEach { (title, description) ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFF5F5F5)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = title,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = description,
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TriviaScreen(navController: NavController) {
    val questions = listOf(
        "¿Cuál es la capital de Francia?" to listOf("París", "Londres", "Madrid", "Roma"),
        "¿Cuántos continentes hay?" to listOf("7", "5", "6", "8")
    )
    var currentQuestion by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("💡 Juego de Trivia") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Text("←", fontSize = 24.sp)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Puntuación: $score",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            if (currentQuestion < questions.size) {
                Text(
                    text = questions[currentQuestion].first,
                    fontSize = 20.sp,
                    modifier = Modifier.padding(vertical = 16.dp)
                )

                questions[currentQuestion].second.forEach { answer ->
                    Button(
                        onClick = {
                            if (currentQuestion == 0 && answer == "París" ||
                                currentQuestion == 1 && answer == "7") {
                                score++
                            }
                            currentQuestion++
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                    ) {
                        Text(answer, fontSize = 16.sp)
                    }
                }
            } else {
                Text(
                    text = "¡Juego terminado!\nPuntuación final: $score/${questions.size}",
                    fontSize = 24.sp,
                    modifier = Modifier.padding(vertical = 32.dp)
                )
                Button(
                    onClick = {
                        currentQuestion = 0
                        score = 0
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Reiniciar")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmojiMapScreen(navController: NavController) {
    val emojis = listOf(
        "😀", "😎", "🚀", "⭐", "🎉",
        "🌟", "💻", "🎨", "🎵", "🏆"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("🗺️ Mapa con Emojis") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Text("←", fontSize = 24.sp)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            emojis.chunked(5).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    row.forEach { emoji ->
                        Surface(
                            modifier = Modifier.size(60.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFE3F2FD)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = emoji, fontSize = 32.sp)
                            }
                        }
                    }
                }
            }
        }
    }
}