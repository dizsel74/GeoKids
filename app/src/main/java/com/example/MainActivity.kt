package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Hexagon
import androidx.compose.material.icons.filled.LocalActivity
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.filled._3dRotation
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Hexagon
import androidx.compose.material.icons.outlined.LocalActivity
import androidx.compose.material.icons.outlined._3dRotation
import androidx.compose.material3.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import com.example.R
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import java.util.Locale
import com.example.ui.screens.DictionaryScreen
import com.example.ui.screens.Explorer3DScreen
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.theme.GeoBlue
import com.example.ui.theme.GeoBorder
import com.example.ui.theme.GeoCard
import com.example.ui.theme.GeoNavy
import com.example.ui.theme.GeoNavyMuted
import com.example.ui.theme.GeoOutline
import com.example.ui.theme.GeoSurface
import com.example.ui.theme.GeoYellow
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        com.example.ui.AchievementManager.init(applicationContext)
        com.example.ui.TtsManager.init(applicationContext)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppLayout()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        com.example.ui.TtsManager.shutdown()
        com.example.ui.FeedbackManager.release()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppLayout() {
    // Persistent global states across config changes
    var isSpanish by rememberSaveable { mutableStateOf(Locale.getDefault().language == "es") }
    var selectedTab by rememberSaveable { mutableStateOf("explorer") }
    var showAchievementsDialog by rememberSaveable { mutableStateOf(false) }
    var showExplorerHelpDialog by rememberSaveable { mutableStateOf(false) }

    if (showAchievementsDialog) {
        AchievementsDialog(
            isSpanish = isSpanish,
            onDismiss = { showAchievementsDialog = false }
        )
    }

    Scaffold(
        topBar = {
            val topBarTitle = when (selectedTab) {
                "explorer" -> if (isSpanish) "Figuras 3D" else "3D Shapes"
                "dictionary" -> if (isSpanish) "De 2D a 3D" else "Flat to Solid"
                "flashcards" -> if (isSpanish) "Tarjetas" else "Flashcards"
                "quiz" -> if (isSpanish) "Prueba Rápida" else "Exit Ticket"
                else -> "GeoKids"
            }
            val topBarSubtitle = when (selectedTab) {
                "explorer" -> if (isSpanish) "¡Gira las figuras!" else "Spin the shapes!"
                else -> null
            }

            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = topBarTitle,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 22.sp,
                            lineHeight = 30.sp,
                            color = GeoNavy
                        )
                        if (topBarSubtitle != null) {
                            Text(
                                text = topBarSubtitle,
                                fontWeight = FontWeight.Normal,
                                fontSize = 14.sp,
                                lineHeight = 19.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                color = GeoNavyMuted
                            )
                        }
                    }
                },
                actions = {
                    if (selectedTab == "explorer") {
                        IconButton(
                            onClick = { showExplorerHelpDialog = true },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("help_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.HelpOutline,
                                contentDescription = if (isSpanish) "Ayuda" else "Help",
                                tint = GeoNavy,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }

                    // Language toggle pill ("ES / EN")
                    Box(
                        modifier = Modifier
                            .height(48.dp)
                            .clickable(
                                role = Role.Button,
                                onClick = { isSpanish = !isSpanish }
                            )
                            .semantics {
                                contentDescription = if (isSpanish) {
                                    "Cambiar idioma, actual: Español"
                                } else {
                                    "Change language, current: English"
                                }
                            }
                            .testTag("language_toggle_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Row(
                            modifier = Modifier
                                .height(40.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(GeoYellow)
                                .border(1.5.dp, GeoNavy, RoundedCornerShape(20.dp))
                                .padding(horizontal = 10.dp)
                                .clearAndSetSemantics { },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "ES",
                                fontSize = 15.sp,
                                fontWeight = if (isSpanish) FontWeight.SemiBold else FontWeight.Normal,
                                color = GeoNavy
                            )
                            Text(
                                text = " / ",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Normal,
                                color = GeoNavyMuted
                            )
                            Text(
                                text = "EN",
                                fontSize = 15.sp,
                                fontWeight = if (!isSpanish) FontWeight.SemiBold else FontWeight.Normal,
                                color = GeoNavy
                            )
                        }
                    }

                    // Achievements Trophy Button
                    IconButton(
                        onClick = { showAchievementsDialog = true },
                        modifier = Modifier
                            .padding(end = 4.dp)
                            .size(48.dp)
                            .testTag("achievements_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.EmojiEvents,
                            contentDescription = if (isSpanish) "Mis Logros" else "Achievements",
                            tint = GeoNavy,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                ),
                modifier = Modifier.border(width = 1.dp, color = GeoBorder)
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 4.dp,
                modifier = Modifier
                    .border(width = 1.dp, color = GeoBorder)
                    .testTag("bottom_nav_bar")
            ) {
                val navItemColors = NavigationBarItemDefaults.colors(
                    selectedIconColor = GeoNavy,
                    selectedTextColor = GeoNavy,
                    indicatorColor = GeoYellow,
                    unselectedIconColor = GeoNavyMuted,
                    unselectedTextColor = GeoNavyMuted
                )

                // Tab 1: 3D Shapes
                NavigationBarItem(
                    selected = selectedTab == "explorer",
                    onClick = { selectedTab = "explorer" },
                    icon = {
                        Icon(
                            imageVector = if (selectedTab == "explorer") Icons.Filled._3dRotation else Icons.Outlined._3dRotation,
                            contentDescription = "3D Shapes"
                        )
                    },
                    label = {
                        Text(
                            text = if (isSpanish) "Figuras 3D" else "3D Shapes",
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp,
                            lineHeight = 19.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = navItemColors,
                    modifier = Modifier.testTag("tab_explorer")
                )

                // Tab 2: Flat to Solid
                NavigationBarItem(
                    selected = selectedTab == "dictionary",
                    onClick = { selectedTab = "dictionary" },
                    icon = {
                        Icon(
                            imageVector = if (selectedTab == "dictionary") Icons.Filled.Hexagon else Icons.Outlined.Hexagon,
                            contentDescription = "Flat to Solid"
                        )
                    },
                    label = {
                        Text(
                            text = if (isSpanish) "De 2D a 3D" else "Flat to Solid",
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp,
                            lineHeight = 19.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = navItemColors,
                    modifier = Modifier.testTag("tab_dictionary")
                )

                // Tab 3: Flashcards
                NavigationBarItem(
                    selected = selectedTab == "flashcards",
                    onClick = { selectedTab = "flashcards" },
                    icon = {
                        Icon(
                            painter = painterResource(
                                id = if (selectedTab == "flashcards") {
                                    R.drawable.ic_cards_stack_filled
                                } else {
                                    R.drawable.ic_cards_stack_outlined
                                }
                            ),
                            contentDescription = "Flashcards"
                        )
                    },
                    label = {
                        Text(
                            text = if (isSpanish) "Tarjetas" else "Flashcards",
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp,
                            lineHeight = 19.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = navItemColors,
                    modifier = Modifier.testTag("tab_flashcards")
                )

                // Tab 4: Exit Ticket
                NavigationBarItem(
                    selected = selectedTab == "quiz",
                    onClick = { selectedTab = "quiz" },
                    icon = {
                        Icon(
                            imageVector = if (selectedTab == "quiz") Icons.Filled.LocalActivity else Icons.Outlined.LocalActivity,
                            contentDescription = "Exit Ticket"
                        )
                    },
                    label = {
                        Text(
                            text = if (isSpanish) "Prueba" else "Exit Ticket",
                            fontWeight = FontWeight.Medium,
                            fontSize = 14.sp,
                            lineHeight = 19.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    colors = navItemColors,
                    modifier = Modifier.testTag("tab_quiz")
                )
            }
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            color = GeoSurface
        ) {
            when (selectedTab) {
                "explorer" -> Explorer3DScreen(
                    isSpanish = isSpanish,
                    showHelpDialog = showExplorerHelpDialog,
                    onDismissHelpDialog = { showExplorerHelpDialog = false }
                )
                "dictionary" -> DictionaryScreen(isSpanish = isSpanish)
                "flashcards" -> FlashcardsScreen(isSpanish = isSpanish)
                "quiz" -> QuizScreen(isSpanish = isSpanish)
            }
        }
    }
}

@Composable
fun AchievementsDialog(
    isSpanish: Boolean,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = GeoBlue,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.testTag("dismiss_achievements_button")
            ) {
                Text(
                    text = if (isSpanish) "¡Excelente!" else "Awesome!",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    lineHeight = 24.sp
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    com.example.ui.AchievementManager.resetAchievements()
                },
                modifier = Modifier.testTag("reset_achievements_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    tint = GeoNavyMuted,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = if (isSpanish) "Reiniciar" else "Reset",
                    fontWeight = FontWeight.Medium,
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                    color = GeoNavyMuted
                )
            }
        },
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Outlined.EmojiEvents,
                    contentDescription = null,
                    tint = GeoBlue,
                    modifier = Modifier.size(26.dp)
                )
                Text(
                    text = if (isSpanish) "Mis Logros" else "My Achievements",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 22.sp,
                        lineHeight = 30.sp
                    ),
                    color = GeoNavy
                )
            }
        },
        text = {
            val exploredAll = com.example.ui.AchievementManager.hasExploredAll()
            val flippedAll = com.example.ui.AchievementManager.hasFlippedAll()
            val hasHighQuiz = com.example.ui.AchievementManager.hasHighQuizScore()
            val hasPerfectQuiz = com.example.ui.AchievementManager.hasPerfectQuizScore()

            val unlockedCount = (if (exploredAll) 1 else 0) +
                               (if (flippedAll) 1 else 0) +
                               (if (hasHighQuiz) 1 else 0) +
                               (if (hasPerfectQuiz) 1 else 0)

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = GeoCard),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, GeoBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val unlockedFormatted = unlockedCount.toString().padStart(2, '0')
                        Text(
                            text = if (isSpanish) "¡Llevas $unlockedFormatted de 04 insignias!" else "You have $unlockedFormatted of 04 badges!",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 16.sp,
                                lineHeight = 22.sp
                            ),
                            color = GeoNavy
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { unlockedCount.toFloat() / 4f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(12.dp)
                                .border(1.dp, GeoBorder, RoundedCornerShape(6.dp)),
                            color = GeoBlue,
                            trackColor = Color.White,
                            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                        )
                    }
                }

                AchievementCard(
                    icon = Icons.Default.Explore,
                    title = if (isSpanish) "Mente Curiosa" else "Curious Mind",
                    req = if (isSpanish) "Explora todas las figuras en el Explorador 3D." else "Explore all shapes in the 3D Explorer.",
                    desc = if (isSpanish) "¡Has observado de cerca todas las caras y vértices!" else "You have closely inspected all shapes!",
                    isUnlocked = exploredAll,
                    activeColor = Color(0xFFCD7F32)
                )

                AchievementCard(
                    icon = Icons.Default.Style,
                    title = if (isSpanish) "Sabio de Tarjetas" else "Card Wise",
                    req = if (isSpanish) "Voltea 12 tarjetas en Tarjetas Pregunta." else "Flip 12 flashcards to study.",
                    desc = if (isSpanish) "¡Leíste y aprendiste todas las preguntas secretas!" else "You read and learned all the secret questions!",
                    isUnlocked = flippedAll,
                    activeColor = Color(0xFF64748B)
                )

                AchievementCard(
                    icon = Icons.Default.Star,
                    title = if (isSpanish) "Súper Estrella" else "Super Star",
                    req = if (isSpanish) "Saca 8 de 10 o más en la Prueba Rápida." else "Score 8 out of 10 or more in the Exit Ticket.",
                    desc = if (isSpanish) "¡Demostraste un gran conocimiento geométrico!" else "You demonstrated great geometric knowledge!",
                    isUnlocked = hasHighQuiz,
                    activeColor = Color(0xFFF59E0B)
                )

                AchievementCard(
                    icon = Icons.Default.WorkspacePremium,
                    title = if (isSpanish) "Mago Geométrico" else "Geometry Wizard",
                    req = if (isSpanish) "Puntuación perfecta de 10 de 10 en la Prueba Rápida." else "Get a perfect score of 10 out of 10 in the Exit Ticket.",
                    desc = if (isSpanish) "¡Eres un experto total con visión espacial perfecta!" else "You are an expert with perfect spatial vision!",
                    isUnlocked = hasPerfectQuiz,
                    activeColor = Color(0xFF0EA5E9)
                )
            }
        },
        shape = RoundedCornerShape(24.dp),
        containerColor = Color.White
    )
}

@Composable
fun AchievementCard(
    icon: ImageVector,
    title: String,
    req: String,
    desc: String,
    isUnlocked: Boolean,
    activeColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlocked) activeColor.copy(alpha = 0.08f) else Color.White
        ),
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(
            width = if (isUnlocked) 2.dp else 1.dp,
            color = if (isUnlocked) activeColor else Color(0xFFE2E8F0)
        )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .background(
                        if (isUnlocked) activeColor.copy(alpha = 0.2f) else Color(0xFFF1F5F9),
                        RoundedCornerShape(27.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = if (isUnlocked) activeColor else Color(0xFFE2E8F0),
                        shape = RoundedCornerShape(27.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (isUnlocked) activeColor else Color(0xFF94A3B8),
                    modifier = Modifier.size(26.dp)
                )
                if (!isUnlocked) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .background(Color.White, RoundedCornerShape(8.dp))
                            .border(1.dp, Color(0xFF94A3B8), RoundedCornerShape(8.dp))
                            .align(Alignment.BottomEnd),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Locked",
                            tint = Color(0xFF64748B),
                            modifier = Modifier.size(10.dp)
                        )
                    }
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp,
                        lineHeight = 22.sp
                    ),
                    color = if (isUnlocked) GeoNavy else GeoNavyMuted
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isUnlocked) desc else req,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Normal,
                        fontSize = 16.sp,
                        lineHeight = 22.sp
                    ),
                    color = if (isUnlocked) GeoNavyMuted else GeoOutline
                )
            }
        }
    }
}
