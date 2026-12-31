package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Architecture
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.ChangeHistory
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.Loop
import androidx.compose.material.icons.filled.Pentagon
import androidx.compose.material.icons.filled.SquareFoot
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material.icons.filled.ViewInAr
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.FeedbackManager
import com.example.ui.components.ProgressHeader
import com.example.ui.theme.GeoGreenStrong

data class Flashcard(
    val id: Int,
    val questionEs: String,
    val questionEn: String,
    val answerEs: String,
    val answerEn: String,
    val icon: ImageVector,
    val color: Color
)

@Composable
fun FlashcardsScreen(
    isSpanish: Boolean,
    modifier: Modifier = Modifier
) {
    val flashcards = remember {
        listOf(
            Flashcard(
                id = 1,
                questionEs = "Figura 3D con 6 caras cuadradas.\n\n¡Parece un dado!",
                questionEn = "A 3D shape with 6 square faces.\n\nIt looks like a dice!",
                answerEs = "¡Es un cubo!",
                answerEn = "It's a cube!",
                icon = Icons.Default.ViewInAr,
                color = Color(0xFFEF4444)
            ),
            Flashcard(
                id = 2,
                questionEs = "Figura 3D con 8 esquinas y 6 caras rectangulares.\n\n¡Es como una caja de zapatos!",
                questionEn = "A 3D shape with 8 corners and 6 rectangle faces.\n\nIt's like a shoebox!",
                answerEs = "¡Es un prisma rectangular!",
                answerEn = "It's a rectangular prism!",
                icon = Icons.Default.Inventory2,
                color = Color(0xFF2563EB)
            ),
            Flashcard(
                id = 3,
                questionEs = "Un cuadrado abajo, y sus lados se juntan en una punta arriba.",
                questionEn = "A square on the bottom, and its sides meet in a point on top.",
                answerEs = "¡Es una pirámide de base cuadrada!",
                answerEn = "It's a square pyramid!",
                icon = Icons.Default.ChangeHistory,
                color = Color(0xFF10B981)
            ),
            Flashcard(
                id = 4,
                questionEs = "Figura 3D redonda con un círculo en cada lado.\n\n¡Puede rodar, como una lata de jugo!",
                questionEn = "A round 3D shape with a circle on each end.\n\nIt can roll, like a can of juice!",
                answerEs = "¡Es un cilindro!",
                answerEn = "It's a cylinder!",
                icon = Icons.Default.LocalDrink,
                color = Color(0xFFF59E0B)
            ),
            Flashcard(
                id = 5,
                questionEs = "¿Cómo se llaman las líneas donde se juntan 2 caras de una figura 3D?",
                questionEn = "What do we call the lines where 2 faces of a 3D shape meet?",
                answerEs = "¡Son las aristas!",
                answerEn = "They're edges!",
                icon = Icons.Default.Straighten,
                color = Color(0xFF8B5CF6)
            ),
            Flashcard(
                id = 6,
                questionEs = "Triángulo con sus 3 lados iguales.",
                questionEn = "A triangle with all 3 sides the same.",
                answerEs = "¡Es un triángulo equilátero!",
                answerEn = "It's an equilateral triangle!",
                icon = Icons.Default.ChangeHistory,
                color = Color(0xFFEC4899)
            ),
            Flashcard(
                id = 7,
                questionEs = "Triángulo con 2 lados iguales y 1 diferente.",
                questionEn = "A triangle with 2 sides the same and 1 different.",
                answerEs = "¡Es un triángulo isósceles!",
                answerEn = "It's an isosceles triangle!",
                icon = Icons.Default.Architecture,
                color = Color(0xFF06B6D4)
            ),
            Flashcard(
                id = 8,
                questionEs = "Triángulo con sus 3 lados de diferente medida.",
                questionEn = "A triangle where every side is a different length.",
                answerEs = "¡Es un triángulo escaleno!",
                answerEn = "It's a scalene triangle!",
                icon = Icons.Default.SquareFoot,
                color = Color(0xFF14B8A6)
            ),
            Flashcard(
                id = 9,
                questionEs = "Figura con 4 lados iguales que está inclinada.\n\n¡Parece un diamante!",
                questionEn = "A shape with 4 equal sides that leans over.\n\nIt looks like a diamond!",
                answerEs = "¡Es un rombo!",
                answerEn = "It's a rhombus!",
                icon = Icons.Default.Diamond,
                color = Color(0xFFF43F5E)
            ),
            Flashcard(
                id = 10,
                questionEs = "Figura de 4 lados, corta arriba y larga abajo.",
                questionEn = "A 4-sided shape with a short top and a long bottom.",
                answerEs = "¡Es un trapecio!",
                answerEn = "It's a trapezoid!",
                icon = Icons.Default.Category,
                color = Color(0xFF84CC16)
            ),
            Flashcard(
                id = 11,
                questionEs = "Figura con 5 lados iguales.\n\n¡Parece una casita!",
                questionEn = "A shape with 5 equal sides.\n\nIt looks like a little house!",
                answerEs = "¡Es un pentágono!",
                answerEn = "It's a pentagon!",
                icon = Icons.Default.Pentagon,
                color = Color(0xFF6366F1)
            ),
            Flashcard(
                id = 12,
                questionEs = "Figura 3D con 2 triángulos y 3 rectángulos.\n\n¡Como una casa de campaña!",
                questionEn = "A 3D shape with 2 triangles and 3 rectangles.\n\nLike a camping tent!",
                answerEs = "¡Es un prisma triangular!",
                answerEn = "It's a triangular prism!",
                icon = Icons.Default.Terrain,
                color = Color(0xFF10B981)
            ),
            Flashcard(
                id = 13,
                questionEs = "Figura 3D hecha de 4 triángulos.\n\nTiene 4 esquinas y 6 aristas.",
                questionEn = "A 3D shape made of 4 triangles.\n\nIt has 4 corners and 6 edges.",
                answerEs = "¡Es una pirámide de base triangular!",
                answerEn = "It's a triangular pyramid!",
                icon = Icons.Default.ChangeHistory,
                color = Color(0xFFEF4444)
            )
        )
    }

    var currentIndex by remember { mutableStateOf(0) }
    var isFlipped by remember { mutableStateOf(false) }

    val backgroundColor = MaterialTheme.colorScheme.background

    // Current flashcard
    val card = flashcards[currentIndex]

    // Reset rotation state when switching cards
    LaunchedEffect(currentIndex) {
        isFlipped = false
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Progress Bar + Card Counter
        ProgressHeader(
            current = currentIndex + 1,
            total = flashcards.size
        )

        // The Flippable Card Container
        FlippableCard(
            isFlipped = isFlipped,
            onFlip = { 
                isFlipped = !isFlipped
                if (isFlipped) {
                    com.example.ui.AchievementManager.flipCard(card.id)
                    // Speak the answer in US English!
                    val cleanText = card.answerEn.replace(Regex("[^a-zA-Z0-9\\s()\\-]"), "").replace("\n", " ").trim()
                    com.example.ui.TtsManager.speak(cleanText)
                }
            },
            frontContent = {
                CardSideContent(
                    title = if (isSpanish) "PREGUNTA" else "QUESTION",
                    text = if (isSpanish) card.questionEs else card.questionEn,
                    icon = card.icon,
                    cardColor = card.color,
                    isSpanish = isSpanish,
                    isBack = false
                )
            },
            backContent = {
                CardSideContent(
                    title = if (isSpanish) "RESPUESTA" else "ANSWER",
                    text = if (isSpanish) card.answerEs else card.answerEn,
                    icon = card.icon,
                    cardColor = card.color,
                    isSpanish = isSpanish,
                    isBack = true
                )
            },
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(vertical = 16.dp)
                .testTag("flashcard_box")
        )

        // Bottom Controls Row
        val view = LocalView.current
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Previous Button
            FilledTonalButton(
                onClick = {
                    if (currentIndex > 0) {
                        FeedbackManager.playClick(view)
                        currentIndex--
                    }
                },
                enabled = currentIndex > 0,
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp)
                    .testTag("prev_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Previous",
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (isSpanish) "Atrás" else "Back",
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // Next Button
            Button(
                onClick = {
                    if (currentIndex < flashcards.size - 1) {
                        FeedbackManager.playClick(view)
                        currentIndex++
                    }
                },
                enabled = currentIndex < flashcards.size - 1,
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp)
                    .testTag("next_button")
            ) {
                Text(
                    text = if (isSpanish) "Siguiente" else "Next",
                    style = MaterialTheme.typography.labelLarge
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Next",
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun FlippableCard(
    isFlipped: Boolean,
    onFlip: () -> Unit,
    frontContent: @Composable () -> Unit,
    backContent: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    // Rotation value state
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec(),
        label = "flashcard_rotation"
    )

    Card(
        modifier = modifier
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12 * density
            }
            .clickable { onFlip() },
        shape = MaterialTheme.shapes.extraLarge,
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            if (rotation <= 90f) {
                // Front Side view
                frontContent()
            } else {
                // Back Side view, must flip the content horizontally to draw correctly
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .graphicsLayer {
                            rotationY = 180f
                        }
                ) {
                    backContent()
                }
            }
        }
    }
}

@Composable
fun CardSideContent(
    title: String,
    text: String,
    icon: ImageVector,
    cardColor: Color,
    isSpanish: Boolean,
    isBack: Boolean
) {
    val accentColor = if (isBack) GeoGreenStrong else cardColor
    val smallTextColor = if (isBack) {
        GeoGreenStrong
    } else if (cardColor == Color(0xFFEF4444)) {
        MaterialTheme.colorScheme.error
    } else {
        cardColor
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.surfaceContainerLowest)
            .border(
                width = 5.dp,
                color = if (isBack) GeoGreenStrong else cardColor,
                shape = MaterialTheme.shapes.extraLarge
            )
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxSize()
        ) {
            // Label / Title of side
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 2.sp
                ),
                color = smallTextColor,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Material Icon Badge
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(
                        color = accentColor.copy(alpha = 0.12f),
                        shape = MaterialTheme.shapes.large
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = smallTextColor,
                    modifier = Modifier.size(34.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Text Content
            Text(
                text = text,
                style = if (isBack) MaterialTheme.typography.headlineMedium else MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Tap prompt helper
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier
                    .background(
                        color = if (isBack) Color(0xFFE6F4EA) else cardColor.copy(alpha = 0.08f),
                        shape = MaterialTheme.shapes.medium
                    )
                    .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Loop,
                    contentDescription = if (isSpanish) "¡Toca para voltear!" else "Tap to flip!",
                    tint = smallTextColor,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = if (isSpanish) "¡Toca para voltear!" else "Tap to flip!",
                    style = MaterialTheme.typography.titleSmall,
                    color = smallTextColor
                )
            }
        }
    }
}
