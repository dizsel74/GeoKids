package com.example

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Hexagon
import androidx.compose.material.icons.filled.LocalActivity
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.filled._3dRotation
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Hexagon
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocalActivity
import androidx.compose.material.icons.outlined._3dRotation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import java.util.Locale
import com.example.ui.FeedbackManager
import com.example.ui.screens.DictionaryScreen
import com.example.ui.screens.Explorer3DScreen
import com.example.ui.screens.ExplorerHelpDialog
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.theme.GeoBlue
import com.example.ui.theme.GeoBorder
import com.example.ui.theme.GeoCard
import com.example.ui.theme.GeoNavy
import com.example.ui.theme.GeoNavyMuted
import com.example.ui.theme.GeoOutline
import com.example.ui.theme.GeoRedStrong
import com.example.ui.theme.GeoSurface
import com.example.ui.theme.GeoYellow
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

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                // In RTL, topEnd/bottomEnd correspond to the left corners of the right-side sheet
                ModalDrawerSheet(
                    modifier = Modifier.width(320.dp),
                    drawerContainerColor = Color.White,
                    drawerShape = RoundedCornerShape(topEnd = 24.dp, bottomEnd = 24.dp)
                ) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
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
            }
        ) {
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Scaffold(
                    topBar = {
                        val topBarTitle = when (selectedTab) {
                            "explorer" -> if (isSpanish) "Figuras 3D" else "3D Shapes"
                            "dictionary" -> if (isSpanish) "De 2D a 3D" else "Flat to Solid"
                            "flashcards" -> if (isSpanish) "Tarjetas" else "Flashcards"
                            "quiz" -> if (isSpanish) "Prueba Rápida" else "Exit Ticket"
                            else -> "GeoKids"
                        }
                        TopAppBar(
                            title = {
                                Text(
                                    text = topBarTitle,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 22.sp,
                                    lineHeight = 30.sp,
                                    color = GeoNavy
                                )
                            },
                            actions = {
                                // Achievements Trophy Button
                                IconButton(
                                    onClick = { showAchievementsDialog = true },
                                    modifier = Modifier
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

                                // Drawer Menu Button
                                IconButton(
                                    onClick = { scope.launch { drawerState.open() } },
                                    modifier = Modifier
                                        .padding(end = 4.dp)
                                        .size(48.dp)
                                        .testTag("menu_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Menu,
                                        contentDescription = if (isSpanish) "Menú" else "Menu",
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
    }
}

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
            .padding(20.dp)
    ) {
        // Header: Settings / Ajustes + Close button
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isSpanish) "Ajustes" else "Settings",
                fontSize = 22.sp,
                lineHeight = 30.sp,
                fontWeight = FontWeight.SemiBold,
                color = GeoNavy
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
                    tint = GeoNavy,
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
            Text(
                text = if (isSpanish) "Idioma" else "Language",
                fontSize = 14.sp,
                lineHeight = 19.sp,
                fontWeight = FontWeight.Medium,
                color = GeoNavyMuted
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(GeoCard)
                    .border(1.5.dp, GeoOutline, RoundedCornerShape(16.dp)),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LanguageSegmentOption(
                    label = "English",
                    selected = !isSpanish,
                    onClick = { onLanguageChange(false) },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .testTag("language_option_en")
                )
                LanguageSegmentOption(
                    label = "Español",
                    selected = isSpanish,
                    onClick = { onLanguageChange(true) },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .testTag("language_option_es")
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = GeoBorder, thickness = 1.dp)
            Spacer(modifier = Modifier.height(4.dp))

            // How does it work?
            DrawerMenuRow(
                icon = Icons.Outlined.HelpOutline,
                label = if (isSpanish) "¿Cómo funciona?" else "How does it work?",
                onClick = onOpenHelp,
                modifier = Modifier.testTag("drawer_help_row")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = GeoNavyMuted,
                    modifier = Modifier.size(24.dp)
                )
            }

            // Sound and vibration
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .toggleable(
                        value = soundVibrationEnabled,
                        role = Role.Switch,
                        onValueChange = onSoundVibrationChange
                    )
                    .testTag("drawer_sound_row"),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = null,
                    tint = GeoNavy,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = if (isSpanish) "Sonido y vibración" else "Sound and vibration",
                    fontSize = 16.sp,
                    lineHeight = 22.sp,
                    fontWeight = FontWeight.Medium,
                    color = GeoNavy,
                    modifier = Modifier.weight(1f)
                )
                Switch(
                    checked = soundVibrationEnabled,
                    onCheckedChange = null,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = GeoBlue,
                        uncheckedThumbColor = Color.White,
                        uncheckedTrackColor = GeoOutline.copy(alpha = 0.45f),
                        uncheckedBorderColor = GeoOutline
                    )
                )
            }

            // For parents and teachers
            DrawerMenuRow(
                icon = Icons.Outlined.Info,
                label = if (isSpanish) "Para papás y maestros" else "For parents and teachers",
                onClick = onOpenParentsInfo,
                modifier = Modifier.testTag("drawer_parents_row")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = GeoNavyMuted,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))
            HorizontalDivider(color = GeoBorder, thickness = 1.dp)
            Spacer(modifier = Modifier.height(4.dp))

            // Reset achievements
            DrawerMenuRow(
                icon = Icons.Default.Refresh,
                label = if (isSpanish) "Reiniciar logros" else "Reset achievements",
                tint = GeoRedStrong,
                textColor = GeoRedStrong,
                onClick = onRequestResetAchievements,
                modifier = Modifier.testTag("drawer_reset_achievements_row")
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // App version footer
        Text(
            text = "GeoKids v${BuildConfig.VERSION_NAME}",
            fontSize = 14.sp,
            lineHeight = 19.sp,
            fontWeight = FontWeight.Normal,
            color = GeoNavyMuted
        )
    }
}

@Composable
private fun LanguageSegmentOption(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clickable(role = Role.Tab, onClick = onClick)
            .semantics { this.selected = selected }
            .padding(3.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(12.dp))
                .background(if (selected) GeoBlue else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                fontSize = 16.sp,
                lineHeight = 22.sp,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                color = if (selected) Color.White else GeoNavy
            )
        }
    }
}

@Composable
private fun DrawerMenuRow(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tint: Color = GeoNavy,
    textColor: Color = GeoNavy,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = label,
            fontSize = 16.sp,
            lineHeight = 22.sp,
            fontWeight = FontWeight.Medium,
            color = textColor,
            modifier = Modifier.weight(1f)
        )
        if (trailing != null) {
            trailing()
        }
    }
}

@Composable
private fun ParentsTeachersDialog(
    isSpanish: Boolean,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(24.dp),
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = null,
                    tint = GeoBlue,
                    modifier = Modifier.size(26.dp)
                )
                Text(
                    text = if (isSpanish) "Para papás y maestros" else "For parents and teachers",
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
            Text(
                text = if (isSpanish) {
                    "GeoKids es una app bilingüe diseñada para ayudar a niñas y niños de primaria a explorar figuras geométricas en 2D y 3D, comprender vértices, aristas y caras, practicar vocabulario con tarjetas interactivas y reforzar lo aprendido con una prueba rápida."
                } else {
                    "GeoKids is a bilingual app designed to help elementary students explore 2D and 3D geometric shapes, understand vertices, edges, and faces, practice vocabulary with interactive flashcards, and check their progress with a quick exit ticket."
                },
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    lineHeight = 22.sp
                ),
                color = GeoNavy
            )
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = GeoBlue,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.testTag("dismiss_parents_dialog_button")
            ) {
                Text(
                    text = if (isSpanish) "¡Entendido!" else "Got it!",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    lineHeight = 24.sp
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
        containerColor = Color.White,
        shape = RoundedCornerShape(24.dp),
        title = {
            Text(
                text = if (isSpanish) "¿Reiniciar logros?" else "Reset achievements?",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 22.sp,
                    lineHeight = 30.sp
                ),
                color = GeoNavy
            )
        },
        text = {
            Text(
                text = if (isSpanish) {
                    "Se borrarán todas tus insignias desbloqueadas y el progreso guardado. Esta acción no se puede deshacer."
                } else {
                    "All unlocked badges and saved progress will be erased. This action cannot be undone."
                },
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    lineHeight = 22.sp
                ),
                color = GeoNavy
            )
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = GeoRedStrong,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.testTag("confirm_reset_achievements_button")
            ) {
                Text(
                    text = if (isSpanish) "Reiniciar" else "Reset",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    lineHeight = 24.sp
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("cancel_reset_achievements_button")
            ) {
                Text(
                    text = if (isSpanish) "Cancelar" else "Cancel",
                    fontWeight = FontWeight.Medium,
                    fontSize = 18.sp,
                    lineHeight = 24.sp,
                    color = GeoNavyMuted
                )
            }
        }
    )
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
