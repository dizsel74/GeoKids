package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.FeedbackManager
import com.example.ui.components.ProgressHeader
import com.example.ui.theme.GeoGreenStrong

data class QuizQuestion(
    val id: Int,
    val textEs: String,
    val textEn: String,
    val optionsEs: List<String>,
    val optionsEn: List<String>,
    val correctIndex: Int,
    val explanationEs: String,
    val explanationEn: String
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun QuizScreen(
    isSpanish: Boolean,
    modifier: Modifier = Modifier
) {
    val questions = remember {
        listOf(
            QuizQuestion(
                id = 1,
                textEs = "¿Cuántos vértices (esquinas) tiene un cubo?",
                textEn = "How many vertices (corners) does a cube have?",
                optionsEs = listOf("4 vértices", "6 vértices", "8 vértices"),
                optionsEn = listOf("4 vertices", "6 vertices", "8 vertices"),
                correctIndex = 2,
                explanationEs = "¡Un cubo tiene 8 esquinas en total (4 arriba y 4 abajo)!",
                explanationEn = "A cube has 8 corners in total (4 on top and 4 at the bottom)!"
            ),
            QuizQuestion(
                id = 2,
                textEs = "¿Qué figura plana forma un cilindro si la estiras hacia arriba?",
                textEn = "Which flat shape makes a cylinder when you stretch it up?",
                optionsEs = listOf("Un círculo", "Un cuadrado", "Un triángulo"),
                optionsEn = listOf("A circle", "A square", "A triangle"),
                correctIndex = 0,
                explanationEs = "¡Si estiras un círculo hacia arriba, se vuelve un cilindro!",
                explanationEn = "Stretch a circle up, and you get a cylinder!"
            ),
            QuizQuestion(
                id = 3,
                textEs = "¿Cuántas caras (lados planos) tiene un prisma rectangular?",
                textEn = "How many faces (flat sides) does a rectangular prism have?",
                optionsEs = listOf("4 caras", "6 caras", "8 caras"),
                optionsEn = listOf("4 faces", "6 faces", "8 faces"),
                correctIndex = 1,
                explanationEs = "¡Tiene 6 caras, como una caja de zapatos!",
                explanationEn = "It has 6 faces, just like a shoebox!"
            ),
            QuizQuestion(
                id = 4,
                textEs = "Un cuadrado abajo y 4 triángulos a los lados. ¿Qué figura es?",
                textEn = "A square on the bottom and 4 triangles on the sides. What shape is it?",
                optionsEs = listOf("Un cubo", "Una pirámide", "Un prisma rectangular"),
                optionsEn = listOf("A cube", "A pyramid", "A rectangular prism"),
                correctIndex = 1,
                explanationEs = "¡Es una pirámide de base cuadrada, con punta arriba!",
                explanationEn = "It's a square pyramid, with a point on top!"
            ),
            QuizQuestion(
                id = 5,
                textEs = "¿Qué es una arista en una figura 3D?",
                textEn = "What is an edge on a 3D shape?",
                optionsEs = listOf(
                    "Una de las partes planas",
                    "Una esquina",
                    "La línea donde se juntan 2 caras"
                ),
                optionsEn = listOf(
                    "One of the flat parts",
                    "A corner",
                    "The line where 2 faces meet"
                ),
                correctIndex = 2,
                explanationEs = "¡Una arista es la línea donde se juntan 2 caras!",
                explanationEn = "An edge is the line where 2 faces meet!"
            ),
            QuizQuestion(
                id = 6,
                textEs = "¿Cuántas caras tiene un prisma triangular?",
                textEn = "How many faces does a triangular prism have?",
                optionsEs = listOf("3 caras", "5 caras", "6 caras"),
                optionsEn = listOf("3 faces", "5 faces", "6 faces"),
                correctIndex = 1,
                explanationEs = "¡Tiene 5 caras: 2 triángulos y 3 rectángulos!",
                explanationEn = "It has 5 faces: 2 triangles and 3 rectangles!"
            ),
            QuizQuestion(
                id = 7,
                textEs = "¿Cuántos vértices (esquinas) tiene una pirámide de base triangular?",
                textEn = "How many vertices (corners) does a triangular pyramid have?",
                optionsEs = listOf("4 vértices", "5 vértices", "6 vértices"),
                optionsEn = listOf("4 vertices", "5 vertices", "6 vertices"),
                correctIndex = 0,
                explanationEs = "¡Tiene 4: 3 abajo y 1 en la punta!",
                explanationEn = "It has 4: 3 on the bottom and 1 on top!"
            ),
            QuizQuestion(
                id = 8,
                textEs = "¿Cómo se llama el triángulo que tiene 2 lados iguales?",
                textEn = "What do we call a triangle with 2 equal sides?",
                optionsEs = listOf("Equilátero", "Isósceles", "Escaleno"),
                optionsEn = listOf("Equilateral", "Isosceles", "Scalene"),
                correctIndex = 1,
                explanationEs = "¡El triángulo con 2 lados iguales es el isósceles!",
                explanationEn = "A triangle with 2 equal sides is isosceles!"
            ),
            QuizQuestion(
                id = 9,
                textEs = "¿Cómo se llama la figura que tiene 5 lados iguales?",
                textEn = "What do we call a shape with 5 equal sides?",
                optionsEs = listOf("Pentágono", "Hexágono", "Octágono"),
                optionsEn = listOf("Pentagon", "Hexagon", "Octagon"),
                correctIndex = 0,
                explanationEs = "¡La figura de 5 lados es el pentágono!",
                explanationEn = "A shape with 5 sides is a pentagon!"
            ),
            QuizQuestion(
                id = 10,
                textEs = "¿Qué figura tiene 4 lados iguales pero está inclinada, como un diamante?",
                textEn = "Which shape has 4 equal sides but leans over, like a diamond?",
                optionsEs = listOf("Rectángulo", "Rombo", "Trapecio"),
                optionsEn = listOf("Rectangle", "Rhombus", "Trapezoid"),
                correctIndex = 1,
                explanationEs = "¡Es el rombo! Todos sus lados miden lo mismo, como un diamante.",
                explanationEn = "It's a rhombus! All its sides are the same, like a diamond."
            )
        )
    }

    var currentQuestionIndex by remember { mutableStateOf(0) }
    var selectedAnswerIndex by remember { mutableStateOf<Int?>(null) }
    var isAnswerSubmitted by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(0) }
    var quizCompleted by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    val backgroundColor = MaterialTheme.colorScheme.background

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (!quizCompleted) {
            val question = questions[currentQuestionIndex]

            // Progress Bar + Question Counter in the same row
            ProgressHeader(
                current = currentQuestionIndex + 1,
                total = questions.size
            )

            // Question Card
            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    val questionNumber = (currentQuestionIndex + 1).toString().padStart(2, '0')
                    Text(
                        text = if (isSpanish) "Pregunta $questionNumber" else "Question $questionNumber",
                        style = MaterialTheme.typography.labelMedium.copy(
                            letterSpacing = 1.5.sp
                        ),
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = if (isSpanish) question.textEs else question.textEn,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Options List
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                val options = if (isSpanish) question.optionsEs else question.optionsEn
                options.forEachIndexed { index, optionText ->
                    val isSelected = selectedAnswerIndex == index
                    val isCorrect = index == question.correctIndex

                    val interactionSource = remember(question.id, index) { MutableInteractionSource() }
                    val isPressed by interactionSource.collectIsPressedAsState()

                    val optionScale by animateFloatAsState(
                        targetValue = if (isPressed || (isSelected && !isAnswerSubmitted)) 1.03f else 1f,
                        animationSpec = MaterialTheme.motionScheme.fastSpatialSpec(),
                        label = "quiz_option_scale"
                    )

                    val targetContainerColor = when {
                        isAnswerSubmitted && isCorrect -> Color(0xFFECFDF5) // Correct highlight (green)
                        isAnswerSubmitted && isSelected && !isCorrect -> MaterialTheme.colorScheme.errorContainer // Wrong highlight (red)
                        isSelected -> MaterialTheme.colorScheme.surfaceContainerHigh // Selected highlight (soft cream/yellow)
                        else -> MaterialTheme.colorScheme.surfaceContainerLowest
                    }
                    val cardContainerColor by animateColorAsState(
                        targetValue = targetContainerColor,
                        animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec(),
                        label = "quiz_option_container_color"
                    )

                    val targetBorderColor = when {
                        isAnswerSubmitted && isCorrect -> GeoGreenStrong // Green border
                        isAnswerSubmitted && isSelected && !isCorrect -> MaterialTheme.colorScheme.error // Red border
                        isSelected -> MaterialTheme.colorScheme.onSurface // Navy border
                        else -> MaterialTheme.colorScheme.outline // Accessible outline for touchable option
                    }
                    val cardBorderColor by animateColorAsState(
                        targetValue = targetBorderColor,
                        animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec(),
                        label = "quiz_option_border_color"
                    )

                    val targetTextColor = when {
                        isAnswerSubmitted && isCorrect -> GeoGreenStrong
                        isAnswerSubmitted && isSelected && !isCorrect -> MaterialTheme.colorScheme.error
                        isSelected -> MaterialTheme.colorScheme.onSurface
                        else -> MaterialTheme.colorScheme.onSurface
                    }
                    val textColor by animateColorAsState(
                        targetValue = targetTextColor,
                        animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec(),
                        label = "quiz_option_text_color"
                    )

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .graphicsLayer {
                                scaleX = optionScale
                                scaleY = optionScale
                            }
                            .clickable(
                                interactionSource = interactionSource,
                                indication = LocalIndication.current,
                                enabled = !isAnswerSubmitted
                            ) {
                                selectedAnswerIndex = index
                            }
                            .testTag("quiz_option_$index"),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = cardContainerColor),
                        border = BorderStroke(
                            width = if (isSelected || (isAnswerSubmitted && isCorrect)) 2.dp else 1.5.dp,
                            color = cardBorderColor
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = optionText,
                                style = MaterialTheme.typography.labelLarge,
                                color = textColor,
                                modifier = Modifier.weight(1f)
                            )

                            // Status Icons
                            if (isAnswerSubmitted) {
                                if (isCorrect) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = "Correct",
                                        tint = Color(0xFF10B981)
                                    )
                                } else if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = "Incorrect",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Bottom explanation or Action Button
            AnimatedVisibility(
                visible = isAnswerSubmitted,
                enter = fadeIn(animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec()) +
                    expandVertically(animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec()),
                exit = fadeOut(animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec()) +
                    shrinkVertically(animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec())
            ) {
                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                    elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val isUserCorrect = selectedAnswerIndex == question.correctIndex
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = if (isUserCorrect) Icons.Default.CheckCircle else Icons.Default.Lightbulb,
                                contentDescription = null,
                                tint = if (isUserCorrect) GeoGreenStrong else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (isUserCorrect) {
                                    if (isSpanish) "¡Le atinaste!" else "You got it!"
                                } else {
                                    if (isSpanish) "¡Casi! Mira:" else "Almost! Look:"
                                },
                                style = MaterialTheme.typography.titleSmall,
                                color = if (isUserCorrect) GeoGreenStrong else MaterialTheme.colorScheme.primary
                            )
                        }
                        Text(
                            text = if (isSpanish) question.explanationEs else question.explanationEn,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Confirm / Next button
            val view = LocalView.current
            Button(
                onClick = {
                    if (!isAnswerSubmitted) {
                        // Submit answer
                        if (selectedAnswerIndex != null) {
                            if (selectedAnswerIndex == question.correctIndex) {
                                score++
                            }
                            isAnswerSubmitted = true
                        }
                    } else {
                        // Go to next question or complete
                        FeedbackManager.playClick(view)
                        if (currentQuestionIndex < questions.size - 1) {
                            currentQuestionIndex++
                            selectedAnswerIndex = null
                            isAnswerSubmitted = false
                        } else {
                            quizCompleted = true
                            com.example.ui.AchievementManager.submitQuizScore(score)
                        }
                    }
                },
                enabled = selectedAnswerIndex != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .testTag("quiz_action_button")
            ) {
                val actionText = if (!isAnswerSubmitted) {
                    if (isSpanish) "Revisar" else "Check"
                } else if (currentQuestionIndex < questions.size - 1) {
                    if (isSpanish) "Siguiente pregunta" else "Next question"
                } else {
                    if (isSpanish) "Ver mi resultado" else "See my score"
                }
                Text(
                    text = actionText,
                    style = MaterialTheme.typography.labelLarge
                )
                if (isAnswerSubmitted) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = if (currentQuestionIndex < questions.size - 1) {
                            Icons.AutoMirrored.Filled.ArrowForward
                        } else {
                            Icons.Outlined.EmojiEvents
                        },
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

        } else {
            // RESULTS SCREEN
            var resultsVisible by remember { mutableStateOf(false) }
            LaunchedEffect(Unit) {
                resultsVisible = true
            }

            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 24.dp)
                    .testTag("results_card"),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    AnimatedVisibility(
                        visible = resultsVisible,
                        enter = scaleIn(animationSpec = MaterialTheme.motionScheme.slowSpatialSpec()) +
                            fadeIn(animationSpec = MaterialTheme.motionScheme.slowEffectsSpec())
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            // Star decoration drawing
                            val starBgColor = MaterialTheme.colorScheme.secondaryContainer
                            Box(
                                modifier = Modifier.size(100.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    // Celebrate drawing background circles
                                    drawCircle(
                                        color = starBgColor,
                                        radius = size.minDimension / 2
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Star",
                                    tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.size(64.dp)
                                )
                            }

                            // Score Title
                            Text(
                                text = if (isSpanish) "¡Muy bien!" else "Great job!",
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )

                            // Numerical fraction
                            Text(
                                text = "%02d / %02d".format(score, questions.size),
                                style = MaterialTheme.typography.displayMedium,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    // Fun response message
                    Text(
                        text = when {
                            score == 10 -> if (isSpanish) "¡Te sacaste un diez! ¡Eres un pro de las figuras!" else "10 out of 10! You're a shape pro!"
                            score >= 8 -> if (isSpanish) "¡Casi perfecto! ¡Vas súper bien!" else "So close to perfect! Great work!"
                            score >= 6 -> if (isSpanish) "¡Bien hecho! ¡Hoy aprendiste un montón!" else "Nice job! You learned a lot today!"
                            else -> if (isSpanish) "¡Sigue practicando! ¡A la próxima te sale!" else "Keep practicing! You'll get it next time!"
                        },
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Session Reward Badges
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.EmojiEvents,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = if (isSpanish) "Insignias que ganaste" else "Badges you earned",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.Top
                    ) {
                        // Badge 1: 3D Explorer
                        val isExp = com.example.ui.AchievementManager.hasExploredAll()
                        ResultsBadgeItem(
                            iconPainter = rememberVectorPainter(Icons.Default.Explore),
                            title = if (isSpanish) "Explorador" else "Explorer",
                            isUnlocked = isExp,
                            color = Color(0xFFCD7F32), // Bronze
                            modifier = Modifier.weight(1f)
                        )

                        // Badge 2: Card Master
                        val isFlip = com.example.ui.AchievementManager.hasFlippedAll()
                        ResultsBadgeItem(
                            iconPainter = rememberVectorPainter(Icons.Default.Style),
                            title = if (isSpanish) "Maestro de tarjetas" else "Card Master",
                            isUnlocked = isFlip,
                            color = Color(0xFF64748B), // Silver
                            modifier = Modifier.weight(1f)
                        )

                        // Badge 3: Super Star (on this quiz attempt)
                        val isStar = score >= 8
                        ResultsBadgeItem(
                            iconPainter = rememberVectorPainter(Icons.Default.Star),
                            title = if (isSpanish) "Súper estrella" else "Super Star",
                            isUnlocked = isStar,
                            color = Color(0xFFF59E0B), // Gold
                            modifier = Modifier.weight(1f)
                        )

                        // Badge 4: Shape Wizard (Perfect score)
                        val isPerfect = score == 10
                        ResultsBadgeItem(
                            iconPainter = painterResource(R.drawable.ic_social_leaderboard),
                            title = if (isSpanish) "Mago de las figuras" else "Shape Wizard",
                            isUnlocked = isPerfect,
                            color = Color(0xFF0EA5E9), // Diamond Blue
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Restart button
                    Button(
                        onClick = {
                            currentQuestionIndex = 0
                            selectedAnswerIndex = null
                            isAnswerSubmitted = false
                            score = 0
                            quizCompleted = false
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .testTag("restart_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = if (isSpanish) "Jugar otra vez" else "Play again",
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isSpanish) "Jugar otra vez" else "Play again",
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun ResultsBadgeItem(
    iconPainter: Painter,
    title: String,
    isUnlocked: Boolean,
    color: Color,
    modifier: Modifier = Modifier
) {
    var badgeAppeared by remember(isUnlocked) { mutableStateOf(!isUnlocked) }
    LaunchedEffect(isUnlocked) {
        if (isUnlocked) {
            badgeAppeared = true
        }
    }
    val badgeScale by animateFloatAsState(
        targetValue = if (!isUnlocked || badgeAppeared) 1f else 0.6f,
        animationSpec = MaterialTheme.motionScheme.slowSpatialSpec(),
        label = "results_badge_scale"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.padding(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .graphicsLayer {
                    scaleX = badgeScale
                    scaleY = badgeScale
                }
                .background(
                    if (isUnlocked) color.copy(alpha = 0.18f) else MaterialTheme.colorScheme.surface,
                    RoundedCornerShape(30.dp)
                )
                .border(
                    width = if (isUnlocked) 2.dp else 1.dp,
                    color = if (isUnlocked) color else MaterialTheme.colorScheme.outlineVariant,
                    shape = RoundedCornerShape(30.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = iconPainter,
                contentDescription = title,
                tint = if (isUnlocked) color else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                modifier = Modifier.size(28.dp)
            )
            if (!isUnlocked) {
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .background(MaterialTheme.colorScheme.surfaceContainerLowest, RoundedCornerShape(9.dp))
                        .border(1.dp, MaterialTheme.colorScheme.onSurfaceVariant, RoundedCornerShape(9.dp))
                        .align(Alignment.BottomEnd),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = "Locked",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(11.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}
