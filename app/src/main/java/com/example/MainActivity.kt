package com.example

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Hexagon
import androidx.compose.material.icons.filled.LocalActivity
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled._3dRotation
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Hexagon
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocalActivity
import androidx.compose.material.icons.outlined.SupervisorAccount
import androidx.compose.material.icons.outlined._3dRotation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import java.util.Locale
import com.example.ui.FeedbackManager
import com.example.ui.screens.DictionaryScreen
import com.example.ui.screens.Explorer3DScreen
import com.example.ui.screens.ExplorerHelpDialog
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        com.example.ui.AchievementManager.init(applicationContext)
        com.example.ui.TtsManager.init(applicationContext)
        FeedbackManager.init(applicationContext)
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
        FeedbackManager.release()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppLayout() {
    // Persistent global states across config changes
    var isSpanish by rememberSaveable { mutableStateOf(Locale.getDefault().language == "es") }
    var selectedTab by rememberSaveable { mutableStateOf("explorer") }
    var showAchievementsDialog by rememberSaveable { mutableStateOf(false) }
    var showHelpDialog by rememberSaveable { mutableStateOf(false) }
    var showParentsDialog by rememberSaveable { mutableStateOf(false) }
    var showResetConfirmDialog by rememberSaveable { mutableStateOf(false) }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    val view = LocalView.current

    // Auto-open Explorer help dialog only the very first time the user enters 3D Shapes
    LaunchedEffect(selectedTab) {
        if (selectedTab == "explorer") {
            val prefs = context.getSharedPreferences("geokids_settings", Context.MODE_PRIVATE)
            if (!prefs.getBoolean("explorer_help_shown", false)) {
                prefs.edit().putBoolean("explorer_help_shown", true).apply()
                showHelpDialog = true
            }
        }
    }

    BackHandler(enabled = drawerState.isOpen) {
        scope.launch { drawerState.close() }
    }

    if (showAchievementsDialog) {
        AchievementsDialog(
            isSpanish = isSpanish,
            onDismiss = { showAchievementsDialog = false }
        )
    }

    if (showHelpDialog) {
        ExplorerHelpDialog(
            isSpanish = isSpanish,
            onDismiss = { showHelpDialog = false }
        )
    }

    if (showParentsDialog) {
        ParentsTeachersDialog(
            isSpanish = isSpanish,
            onDismiss = { showParentsDialog = false }
        )
    }

    if (showResetConfirmDialog) {
        ResetAchievementsConfirmDialog(
            isSpanish = isSpanish,
            onConfirm = {
                com.example.ui.AchievementManager.resetAchievements()
                showResetConfirmDialog = false
                scope.launch { drawerState.close() }
            },
            onDismiss = { showResetConfirmDialog = false }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(320.dp),
                drawerContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                drawerShape = RoundedCornerShape(topEnd = 16.dp, bottomEnd = 16.dp)
            ) {
                SettingsDrawerContent(
                    isSpanish = isSpanish,
                    onLanguageChange = { spanish ->
                        if (isSpanish != spanish) {
                            FeedbackManager.vibrateToggle(context, view)
                            isSpanish = spanish
                        }
                    },
                    soundVibrationEnabled = FeedbackManager.isEnabled,
                    onSoundVibrationChange = { enabled ->
                        FeedbackManager.updateEnabled(enabled)
                        if (enabled) {
                            FeedbackManager.vibrateToggle(context, view)
                        }
                    },
                    onClose = { scope.launch { drawerState.close() } },
                    onOpenHelp = {
                        scope.launch {
                            drawerState.close()
                            showHelpDialog = true
                        }
                    },
                    onOpenParentsInfo = {
                        scope.launch {
                            drawerState.close()
                            showParentsDialog = true
                        }
                    },
                    onRequestResetAchievements = {
                        showResetConfirmDialog = true
                    }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                val topBarTitle = when (selectedTab) {
                    "explorer" -> if (isSpanish) "Figuras 3D" else "3D Shapes"
                    "dictionary" -> if (isSpanish) "De 2D a 3D" else "2D to 3D"
                    "flashcards" -> if (isSpanish) "Tarjetas" else "Flashcards"
                    "quiz" -> if (isSpanish) "Reto" else "Quiz"
                    else -> "GeoKids"
                }
                TopAppBar(
                    navigationIcon = {
                        IconButton(
                            onClick = { scope.launch { drawerState.open() } },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("menu_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = if (isSpanish) "Menú" else "Menu",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    },
                    title = {
                        Text(
                            text = topBarTitle,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    },
                    actions = {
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
                                contentDescription = if (isSpanish) "Mis insignias" else "My badges",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            },
                    bottomBar = {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            modifier = Modifier.testTag("bottom_nav_bar")
                        ) {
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
                                        style = MaterialTheme.typography.labelMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                alwaysShowLabel = true,
                                modifier = Modifier.testTag("tab_explorer")
                            )

                            // Tab 2: 2D to 3D
                            NavigationBarItem(
                                selected = selectedTab == "dictionary",
                                onClick = { selectedTab = "dictionary" },
                                icon = {
                                    Icon(
                                        imageVector = if (selectedTab == "dictionary") Icons.Filled.Hexagon else Icons.Outlined.Hexagon,
                                        contentDescription = if (isSpanish) "De 2D a 3D" else "2D to 3D"
                                    )
                                },
                                label = {
                                    Text(
                                        text = if (isSpanish) "De 2D a 3D" else "2D to 3D",
                                        style = MaterialTheme.typography.labelMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                alwaysShowLabel = true,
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
                                        contentDescription = if (isSpanish) "Tarjetas" else "Flashcards"
                                    )
                                },
                                label = {
                                    Text(
                                        text = if (isSpanish) "Tarjetas" else "Flashcards",
                                        style = MaterialTheme.typography.labelMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                alwaysShowLabel = true,
                                modifier = Modifier.testTag("tab_flashcards")
                            )

                            // Tab 4: Quiz
                            NavigationBarItem(
                                selected = selectedTab == "quiz",
                                onClick = { selectedTab = "quiz" },
                                icon = {
                                    Icon(
                                        imageVector = if (selectedTab == "quiz") Icons.Filled.LocalActivity else Icons.Outlined.LocalActivity,
                                        contentDescription = if (isSpanish) "Reto" else "Quiz"
                                    )
                                },
                                label = {
                                    Text(
                                        text = if (isSpanish) "Reto" else "Quiz",
                                        style = MaterialTheme.typography.labelMedium,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                alwaysShowLabel = true,
                                modifier = Modifier.testTag("tab_quiz")
                            )
                        }
                    }
                ) { innerPadding ->
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        color = MaterialTheme.colorScheme.surface
                    ) {
                    when (selectedTab) {
                        "explorer" -> Explorer3DScreen(
                            isSpanish = isSpanish
                        )
                        "dictionary" -> DictionaryScreen(isSpanish = isSpanish)
                        "flashcards" -> FlashcardsScreen(isSpanish = isSpanish)
                        "quiz" -> QuizScreen(isSpanish = isSpanish)
                    }
                }
            }
        }
    }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SettingsDrawerContent(
    isSpanish: Boolean,
    onLanguageChange: (Boolean) -> Unit,
    soundVibrationEnabled: Boolean,
    onSoundVibrationChange: (Boolean) -> Unit,
    onClose: () -> Unit,
    onOpenHelp: () -> Unit,
    onOpenParentsInfo: () -> Unit,
    onRequestResetAchievements: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 16.dp)
    ) {
        // Header: Settings / Ajustes + Close button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isSpanish) "Ajustes" else "Settings",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("close_drawer_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = if (isSpanish) "Cerrar" else "Close",
                    tint = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Scrollable middle section
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            // Language label + segmented control
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = if (isSpanish) "Idioma" else "Language",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(8.dp))

                SingleChoiceSegmentedButtonRow(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SegmentedButton(
                        selected = !isSpanish,
                        onClick = { onLanguageChange(false) },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        modifier = Modifier.testTag("language_option_en")
                    ) {
                        Text(
                            text = "English",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                    SegmentedButton(
                        selected = isSpanish,
                        onClick = { onLanguageChange(true) },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        modifier = Modifier.testTag("language_option_es")
                    ) {
                        Text(
                            text = "Español",
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.outlineVariant,
                thickness = 1.dp
            )
            Spacer(modifier = Modifier.height(8.dp))

            val defaultDrawerColors = NavigationDrawerItemDefaults.colors(
                unselectedContainerColor = Color.Transparent,
                unselectedTextColor = MaterialTheme.colorScheme.onSurface,
                unselectedIconColor = MaterialTheme.colorScheme.onSurface,
                unselectedBadgeColor = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // How it works
            NavigationDrawerItem(
                label = {
                    Text(
                        text = if (isSpanish) "¿Cómo se usa?" else "How it works",
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                    )
                },
                selected = false,
                onClick = onOpenHelp,
                icon = {
                    Icon(
                        imageVector = Icons.Outlined.HelpOutline,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                },
                badge = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                },
                shape = CircleShape,
                colors = defaultDrawerColors,
                modifier = Modifier
                    .padding(NavigationDrawerItemDefaults.ItemPadding)
                    .height(56.dp)
                    .testTag("drawer_help_row")
            )

            // Sound and vibration
            NavigationDrawerItem(
                label = {
                    Text(
                        text = if (isSpanish) "Sonido y vibración" else "Sound and vibration",
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                    )
                },
                selected = false,
                onClick = { onSoundVibrationChange(!soundVibrationEnabled) },
                icon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                },
                badge = {
                    Switch(
                        checked = soundVibrationEnabled,
                        onCheckedChange = onSoundVibrationChange
                    )
                },
                shape = CircleShape,
                colors = defaultDrawerColors,
                modifier = Modifier
                    .padding(NavigationDrawerItemDefaults.ItemPadding)
                    .height(56.dp)
                    .testTag("drawer_sound_row")
            )

            // For parents and teachers
            NavigationDrawerItem(
                label = {
                    Text(
                        text = if (isSpanish) "Para papás y maestros" else "For parents and teachers",
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                    )
                },
                selected = false,
                onClick = onOpenParentsInfo,
                icon = {
                    Icon(
                        imageVector = Icons.Outlined.SupervisorAccount,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                },
                badge = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                },
                shape = CircleShape,
                colors = defaultDrawerColors,
                modifier = Modifier
                    .padding(NavigationDrawerItemDefaults.ItemPadding)
                    .height(56.dp)
                    .testTag("drawer_parents_row")
            )

            Spacer(modifier = Modifier.height(8.dp))
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 16.dp),
                color = MaterialTheme.colorScheme.outlineVariant,
                thickness = 1.dp
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Erase badges
            NavigationDrawerItem(
                label = {
                    Text(
                        text = if (isSpanish) "Borrar insignias" else "Erase badges",
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                    )
                },
                selected = false,
                onClick = onRequestResetAchievements,
                icon = {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                },
                shape = CircleShape,
                colors = NavigationDrawerItemDefaults.colors(
                    unselectedContainerColor = Color.Transparent,
                    unselectedTextColor = MaterialTheme.colorScheme.error,
                    unselectedIconColor = MaterialTheme.colorScheme.error
                ),
                modifier = Modifier
                    .padding(NavigationDrawerItemDefaults.ItemPadding)
                    .height(56.dp)
                    .testTag("drawer_reset_achievements_row")
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // App version footer
        Text(
            text = "GeoKids v${BuildConfig.VERSION_NAME}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

@Composable
private fun ParentsTeachersDialog(
    isSpanish: Boolean,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = MaterialTheme.shapes.extraLarge,
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(26.dp)
                )
                Text(
                    text = if (isSpanish) "Para papás y maestros" else "For parents and teachers",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        },
        text = {
            Text(
                text = if (isSpanish) {
                    "GeoKids es una app bilingüe diseñada para ayudar a niñas y niños de primaria a explorar figuras geométricas en 2D y 3D, comprender vértices, aristas y caras, practicar vocabulario con tarjetas interactivas y reforzar lo aprendido con un reto."
                } else {
                    "GeoKids is a bilingual app designed to help elementary students explore 2D and 3D geometric shapes, understand vertices, edges, and faces, practice vocabulary with interactive flashcards, and check their progress with a quick quiz."
                },
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                modifier = Modifier
                    .height(48.dp)
                    .testTag("dismiss_parents_dialog_button")
            ) {
                Text(
                    text = if (isSpanish) "¡Listo!" else "Got it!",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    )
}

@Composable
private fun ResetAchievementsConfirmDialog(
    isSpanish: Boolean,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        shape = MaterialTheme.shapes.extraLarge,
        title = {
            Text(
                text = if (isSpanish) "¿Borrar todas tus insignias?" else "Erase all your badges?",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        text = {
            Text(
                text = if (isSpanish) {
                    "Se borrarán todas tus insignias desbloqueadas y el progreso guardado. Esta acción no se puede deshacer."
                } else {
                    "All unlocked badges and saved progress will be erased. This action cannot be undone."
                },
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError
                ),
                modifier = Modifier
                    .height(48.dp)
                    .testTag("confirm_reset_achievements_button")
            ) {
                Text(
                    text = if (isSpanish) "Borrar" else "Erase",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier
                    .height(48.dp)
                    .testTag("cancel_reset_achievements_button")
            ) {
                Text(
                    text = if (isSpanish) "Mejor no" else "Keep them",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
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
                modifier = Modifier
                    .height(48.dp)
                    .testTag("dismiss_achievements_button")
            ) {
                Text(
                    text = if (isSpanish) "¡Qué padre!" else "Awesome!",
                    style = MaterialTheme.typography.labelLarge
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
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(26.dp)
                )
                Text(
                    text = if (isSpanish) "Mis insignias" else "My badges",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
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
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp),
                    shape = MaterialTheme.shapes.large
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        Text(
                            text = if (isSpanish) "¡Llevas $unlockedCount de 4 insignias!" else "You have $unlockedCount of 4 badges!",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Start
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        val animatedBadgeProgress by animateFloatAsState(
                            targetValue = (unlockedCount.toFloat() / 4f).coerceIn(0f, 1f),
                            animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec(),
                            label = "badges_progress_value"
                        )
                        LinearProgressIndicator(
                            progress = { animatedBadgeProgress.coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.secondaryContainer,
                            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round,
                            drawStopIndicator = {}
                        )
                    }
                }

                AchievementCard(
                    iconPainter = rememberVectorPainter(Icons.Default.Explore),
                    title = if (isSpanish) "Explorador" else "Explorer",
                    req = if (isSpanish) "Mira todas las figuras 3D." else "Look at every 3D shape.",
                    desc = if (isSpanish) "¡Ya viste todas las figuras!" else "You checked out every shape!",
                    isUnlocked = exploredAll,
                    activeColor = Color(0xFFCD7F32)
                )

                AchievementCard(
                    iconPainter = rememberVectorPainter(Icons.Default.Style),
                    title = if (isSpanish) "Maestro de tarjetas" else "Card Master",
                    req = if (isSpanish) "Voltea las 13 tarjetas." else "Flip all 13 cards.",
                    desc = if (isSpanish) "¡Volteaste todas las tarjetas!" else "You flipped every card!",
                    isUnlocked = flippedAll,
                    activeColor = Color(0xFF64748B)
                )

                AchievementCard(
                    iconPainter = rememberVectorPainter(Icons.Default.Star),
                    title = if (isSpanish) "Súper estrella" else "Super Star",
                    req = if (isSpanish) "Saca 8 o más en el Reto." else "Get 8 or more right in the Quiz.",
                    desc = if (isSpanish) "¡Sí que sabes de figuras!" else "You really know your shapes!",
                    isUnlocked = hasHighQuiz,
                    activeColor = Color(0xFFF59E0B)
                )

                AchievementCard(
                    iconPainter = painterResource(R.drawable.ic_social_leaderboard),
                    title = if (isSpanish) "Mago de las figuras" else "Shape Wizard",
                    req = if (isSpanish) "Saca 10 de 10 en el Reto." else "Get all 10 right in the Quiz.",
                    desc = if (isSpanish) "¡10 de 10! ¡Eres un mago de las figuras!" else "10 out of 10! You're a shape wizard!",
                    isUnlocked = hasPerfectQuiz,
                    activeColor = Color(0xFF0EA5E9)
                )
            }
        },
        shape = MaterialTheme.shapes.extraLarge,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
    )
}

@Composable
fun AchievementCard(
    iconPainter: Painter,
    title: String,
    req: String,
    desc: String,
    isUnlocked: Boolean,
    activeColor: Color
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (isUnlocked) activeColor.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surfaceContainerLowest
        ),
        shape = MaterialTheme.shapes.large,
        border = androidx.compose.foundation.BorderStroke(
            width = if (isUnlocked) 2.dp else 1.dp,
            color = if (isUnlocked) activeColor else MaterialTheme.colorScheme.outlineVariant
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
                        if (isUnlocked) activeColor.copy(alpha = 0.2f) else MaterialTheme.colorScheme.surfaceContainer,
                        RoundedCornerShape(27.dp)
                    )
                    .border(
                        width = 1.dp,
                        color = if (isUnlocked) activeColor else MaterialTheme.colorScheme.outlineVariant,
                        shape = RoundedCornerShape(27.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = iconPainter,
                    contentDescription = title,
                    tint = if (isUnlocked) activeColor else MaterialTheme.colorScheme.outline,
                    modifier = Modifier.size(26.dp)
                )
                if (!isUnlocked) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .background(MaterialTheme.colorScheme.surfaceContainerLowest, RoundedCornerShape(8.dp))
                            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp))
                            .align(Alignment.BottomEnd),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Locked",
                            tint = MaterialTheme.colorScheme.outline,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                }
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = if (isUnlocked) desc else req,
                    style = MaterialTheme.typography.bodyLarge,
                    color = if (isUnlocked) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}
