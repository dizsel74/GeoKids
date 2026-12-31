package com.example.ui.screens

import android.provider.Settings
import androidx.compose.animation.*
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Circle
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Square
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.FeedbackManager
import com.example.ui.components.GeometryWebView

sealed class GeometricShape(
    val id: String,
    val nameEs: String,
    val nameEn: String,
    val vertices: Int,
    val edges: Int,
    val faces: Int,
    val descriptionEs: String,
    val descriptionEn: String
) {
    object Cube : GeometricShape(
        id = "cube",
        nameEs = "Cubo",
        nameEn = "Cube",
        vertices = 8,
        edges = 12,
        faces = 6,
        descriptionEs = "¡Tiene 6 caras y todas son cuadrados iguales! Como un dado.",
        descriptionEn = "It has 6 faces, and they're all the same square. Just like a dice!"
    )

    object RectangularPrism : GeometricShape(
        id = "prism",
        nameEs = "Prisma rectangular",
        nameEn = "Rectangular prism",
        vertices = 8,
        edges = 12,
        faces = 6,
        descriptionEs = "Sus caras son rectángulos. ¡Piensa en una caja de cereal o en tu libro favorito!",
        descriptionEn = "Its faces are rectangles. Think of a cereal box or your favorite book!"
    )

    object TriangularPrism : GeometricShape(
        id = "triangular_prism",
        nameEs = "Prisma triangular",
        nameEn = "Triangular prism",
        vertices = 6,
        edges = 9,
        faces = 5,
        descriptionEs = "¡Tiene 2 triángulos y 3 rectángulos! Como una casa de campaña.",
        descriptionEn = "It has 2 triangles and 3 rectangles. Just like a camping tent!"
    )

    object Pyramid : GeometricShape(
        id = "pyramid",
        nameEs = "Pirámide de base cuadrada",
        nameEn = "Square-based pyramid",
        vertices = 5,
        edges = 8,
        faces = 5,
        descriptionEs = "¡Un cuadrado abajo, y sus lados se juntan en una punta arriba!",
        descriptionEn = "A square on the bottom, and its sides meet in a point on top!"
    )

    object TriangularPyramid : GeometricShape(
        id = "triangular_pyramid",
        nameEs = "Pirámide de base triangular",
        nameEn = "Triangular pyramid",
        vertices = 4,
        edges = 6,
        faces = 4,
        descriptionEs = "¡Un triángulo abajo y 3 triángulos a los lados!",
        descriptionEn = "A triangle on the bottom and 3 triangles on the sides!"
    )

    object Cone : GeometricShape(
        id = "cone",
        nameEs = "Cono",
        nameEn = "Cone",
        vertices = 1,
        edges = 1,
        faces = 2,
        descriptionEs = "Un círculo plano abajo y un lado curvo que termina en punta. ¡Como un cono de helado o un gorrito de fiesta!",
        descriptionEn = "A flat circle on the bottom and a curved side that ends in a point. Like an ice cream cone or a party hat!"
    )

    object Cylinder : GeometricShape(
        id = "cylinder",
        nameEs = "Cilindro",
        nameEn = "Cylinder",
        vertices = 0,
        edges = 2,
        faces = 3,
        descriptionEs = "¡2 círculos planos y 1 lado curvo alrededor! Como una lata de refresco.",
        descriptionEn = "2 flat circles and 1 curved side all around. Just like a soda can!"
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun Explorer3DScreen(
    isSpanish: Boolean,
    showHelpDialog: Boolean = false,
    onDismissHelpDialog: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val shapes = listOf(
        GeometricShape.Cube,
        GeometricShape.RectangularPrism,
        GeometricShape.TriangularPrism,
        GeometricShape.Pyramid,
        GeometricShape.TriangularPyramid,
        GeometricShape.Cone,
        GeometricShape.Cylinder
    )
    var selectedShape by remember { mutableStateOf<GeometricShape>(GeometricShape.Cube) }
    
    // Automatically report viewed shapes to the reward system & speak name in English
    LaunchedEffect(selectedShape) {
        com.example.ui.AchievementManager.exploreShape(selectedShape.id)
        com.example.ui.TtsManager.speak(selectedShape.nameEn)
    }
    
    var showVertices by remember { mutableStateOf(true) }
    var showEdges by remember { mutableStateOf(true) }
    var showFaces by remember { mutableStateOf(true) }
    
    var dropdownExpanded by remember { mutableStateOf(false) }

    val screenContext = LocalContext.current
    val animationsEnabled = remember(screenContext) {
        try {
            Settings.Global.getFloat(
                screenContext.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f
            ) != 0f
        } catch (_: Exception) {
            true
        }
    }
    var autoRotate by remember { mutableStateOf(animationsEnabled) }

    val scrollState = rememberScrollState()

    val backgroundColor = MaterialTheme.colorScheme.background

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ElevatedCard(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Dropdown Menu Selector
                val selectorDescription = if (isSpanish) {
                    "Elige figura, actual: ${selectedShape.nameEs}"
                } else {
                    "Choose shape, current: ${selectedShape.nameEn}"
                }
                val arrowRotation by animateFloatAsState(
                    targetValue = if (dropdownExpanded) 180f else 0f,
                    animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec(),
                    label = "dropdown_arrow_rotation"
                )
                ExposedDropdownMenuBox(
                    expanded = dropdownExpanded,
                    onExpandedChange = { dropdownExpanded = it },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                            .padding(bottom = 4.dp)
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .semantics {
                                    role = Role.DropdownList
                                    contentDescription = selectorDescription
                                }
                                .testTag("shape_selector_dropdown"),
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
                            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(horizontal = 16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = if (isSpanish) selectedShape.nameEs else selectedShape.nameEn,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    imageVector = Icons.Default.ArrowDropDown,
                                    contentDescription = null,
                                    tint = if (dropdownExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier
                                        .size(30.dp)
                                        .rotate(arrowRotation)
                                )
                            }
                        }
                    }

                    ExposedDropdownMenu(
                        expanded = dropdownExpanded,
                        onDismissRequest = { dropdownExpanded = false },
                        shape = MaterialTheme.shapes.large,
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                        shadowElevation = 6.dp
                    ) {
                        shapes.forEach { shape ->
                            val isSelected = selectedShape == shape
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = if (isSpanish) shape.nameEs else shape.nameEn,
                                        style = if (isSelected) {
                                            MaterialTheme.typography.titleMedium
                                        } else {
                                            MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Medium)
                                        },
                                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                                    )
                                },
                                trailingIcon = if (isSelected) {
                                    {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                } else {
                                    null
                                },
                                onClick = {
                                    selectedShape = shape
                                    dropdownExpanded = false
                                },
                                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp)
                                    .heightIn(min = 56.dp)
                                    .clip(MaterialTheme.shapes.medium)
                                    .background(if (isSelected) MaterialTheme.colorScheme.surfaceContainerHigh else Color.Transparent)
                                    .testTag("dropdown_item_${shape.id}")
                            )
                        }
                    }
                }

                // 3D Viewer Container
                val viewerDescription = if (isSpanish) {
                    "${selectedShape.nameEs} en 3D, ${selectedShape.vertices} vértices, ${selectedShape.edges} aristas, ${selectedShape.faces} caras"
                } else {
                    "${selectedShape.nameEn} in 3D, ${selectedShape.vertices} vertices, ${selectedShape.edges} edges, ${selectedShape.faces} faces"
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .clip(MaterialTheme.shapes.large)
                        .background(MaterialTheme.colorScheme.surfaceContainerLowest)
                ) {
                    GeometryWebView(
                        shape = selectedShape.id,
                        showVertices = showVertices,
                        showEdges = showEdges,
                        showFaces = showFaces,
                        autoRotate = autoRotate,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(MaterialTheme.shapes.large)
                            .semantics { contentDescription = viewerDescription }
                            .testTag("geometry_3d_view")
                    )

                    OutlinedIconButton(
                        onClick = { autoRotate = !autoRotate },
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(12.dp)
                            .size(48.dp)
                            .testTag("toggle_auto_rotate_button"),
                        colors = IconButtonDefaults.outlinedIconButtonColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            contentColor = MaterialTheme.colorScheme.onSurface
                        ),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Icon(
                            imageVector = if (autoRotate) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = if (autoRotate) {
                                if (isSpanish) "Pausar giro" else "Pause spin"
                            } else {
                                if (isSpanish) "Girar figura" else "Spin shape"
                            },
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 12.dp),
                    thickness = 1.dp,
                    color = MaterialTheme.colorScheme.outlineVariant
                )

                // Interactive Shape Statistics Section (Tap Vertices, Edges, or Faces to toggle)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = if (isSpanish) "Partes" else "Parts",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    // Interactive Stats Toggle Counters
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Vertices Toggle Counter
                        StatCounter(
                            count = selectedShape.vertices,
                            labelEs = "Vértices",
                            labelEn = "Vertices",
                            subLabelEs = "Esquinas",
                            subLabelEn = "Corners",
                            isSelected = showVertices,
                            onToggle = { showVertices = it },
                            activeColor = Color(0xFFFF5A36),
                            bgColor = Color(0xFFFFF1EC),
                            numberColor = Color(0xFFE0401C),
                            isSpanish = isSpanish,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("stat_vertices")
                        )

                        // Edges Toggle Counter
                        StatCounter(
                            count = selectedShape.edges,
                            labelEs = "Aristas",
                            labelEn = "Edges",
                            subLabelEs = "Bordes",
                            subLabelEn = "Lines",
                            isSelected = showEdges,
                            onToggle = { showEdges = it },
                            activeColor = Color(0xFF0B1A4F),
                            bgColor = Color(0xFFEEF0F7),
                            numberColor = Color(0xFF0B1A4F),
                            isSpanish = isSpanish,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("stat_edges")
                        )

                        // Faces Toggle Counter
                        StatCounter(
                            count = selectedShape.faces,
                            labelEs = "Caras",
                            labelEn = "Faces",
                            subLabelEs = "Lados planos",
                            subLabelEn = "Flat sides",
                            isSelected = showFaces,
                            onToggle = { showFaces = it },
                            activeColor = Color(0xFF4E7DFF),
                            bgColor = Color(0xFFEEF3FF),
                            numberColor = Color(0xFF4E7DFF),
                            isSpanish = isSpanish,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("stat_faces")
                        )
                    }

                    // Plain shape description on white card background
                    Text(
                        text = if (isSpanish) selectedShape.descriptionEs else selectedShape.descriptionEn,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    )
                }
            }
        }
    }

    // Interactive Help Dialog for kids
    if (showHelpDialog) {
        ExplorerHelpDialog(
            isSpanish = isSpanish,
            onDismiss = onDismissHelpDialog
        )
    }
}

@Composable
fun ExplorerHelpDialog(
    isSpanish: Boolean,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
        titleContentColor = MaterialTheme.colorScheme.onSurface,
        textContentColor = MaterialTheme.colorScheme.onSurface,
        title = {
            Text(
                text = if (isSpanish) "¿Cómo se usa?" else "How it works",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                BulletPoint(
                    icon = Icons.Default.Autorenew,
                    iconTint = MaterialTheme.colorScheme.primary,
                    textEs = "Gíralo: Desliza tu dedo sobre la figura para voltearla como quieras.",
                    textEn = "Spin it: Slide your finger on the shape to turn it any way you want.",
                    isSpanish = isSpanish
                )
                BulletPoint(
                    icon = Icons.Default.Circle,
                    iconTint = Color(0xFFFF5A36),
                    textEs = "Vértices: Las esquinas donde se juntan las líneas. ¡Tienen bolitas rojas!",
                    textEn = "Vertices: The corners where the lines meet. They have red dots!",
                    isSpanish = isSpanish
                )
                BulletPoint(
                    iconContent = {
                        Box(
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(18.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(width = 18.dp, height = 6.dp)
                                    .background(Color(0xFF0B1A4F), RoundedCornerShape(3.dp))
                            )
                        }
                    },
                    textEs = "Aristas: Las líneas que unen las esquinas. ¡Son líneas gruesas azul marino!",
                    textEn = "Edges: The lines that connect the corners. They're thick, dark blue lines!",
                    isSpanish = isSpanish
                )
                BulletPoint(
                    icon = Icons.Default.Square,
                    iconTint = Color(0xFF4E7DFF),
                    textEs = "Caras: Las partes planas de la figura. ¡Están pintadas de azul!",
                    textEn = "Faces: The flat parts of the shape. They're painted blue!",
                    isSpanish = isSpanish
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                modifier = Modifier.height(48.dp)
            ) {
                Text(
                    text = if (isSpanish) "¡Listo!" else "Got it!",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        },
        shape = MaterialTheme.shapes.extraLarge
    )
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun StatCounter(
    count: Int,
    labelEs: String,
    labelEn: String,
    subLabelEs: String,
    subLabelEn: String,
    isSelected: Boolean,
    onToggle: (Boolean) -> Unit,
    activeColor: Color,
    bgColor: Color,
    numberColor: Color = activeColor,
    isSpanish: Boolean,
    modifier: Modifier = Modifier
) {
    val containerColor by animateColorAsState(
        targetValue = if (isSelected) bgColor else MaterialTheme.colorScheme.surfaceContainerLow,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
        label = "stat_container_color"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) activeColor else MaterialTheme.colorScheme.outline,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
        label = "stat_border_color"
    )
    val primaryContentColor by animateColorAsState(
        targetValue = if (isSelected) numberColor else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
        label = "stat_primary_content_color"
    )
    val secondaryContentColor by animateColorAsState(
        targetValue = if (isSelected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
        label = "stat_secondary_content_color"
    )
    val badgeBgColor by animateColorAsState(
        targetValue = if (isSelected) activeColor else Color.Transparent,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
        label = "stat_badge_bg_color"
    )
    val badgeBorderColor by animateColorAsState(
        targetValue = if (isSelected) activeColor else MaterialTheme.colorScheme.outline,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
        label = "stat_badge_border_color"
    )

    val context = LocalContext.current
    val view = LocalView.current
    val toggleStateDesc = if (isSelected) {
        "Visible"
    } else {
        if (isSpanish) "Oculto" else "Hidden"
    }

    Card(
        modifier = modifier
            .clip(MaterialTheme.shapes.large)
            .toggleable(
                value = isSelected,
                role = Role.Switch,
                onValueChange = { newValue ->
                    FeedbackManager.vibrateToggle(context, view)
                    onToggle(newValue)
                }
            )
            .semantics {
                stateDescription = toggleStateDesc
            },
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(
            width = 1.5.dp,
            color = borderColor
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 10.dp)
        ) {
            // Active / inactive status badge in top-right corner
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(18.dp)
                    .clip(CircleShape)
                    .background(badgeBgColor)
                    .border(
                        width = 1.5.dp,
                        color = badgeBorderColor,
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.animation.AnimatedVisibility(
                    visible = isSelected,
                    enter = scaleIn(animationSpec = MaterialTheme.motionScheme.fastSpatialSpec()),
                    exit = scaleOut(animationSpec = MaterialTheme.motionScheme.fastSpatialSpec())
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = count.toString(),
                    style = MaterialTheme.typography.headlineMedium,
                    color = primaryContentColor
                )
                Text(
                    text = if (isSpanish) labelEs else labelEn,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = secondaryContentColor,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "(${if (isSpanish) subLabelEs else subLabelEn})",
                    style = MaterialTheme.typography.labelMedium,
                    color = secondaryContentColor,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun BulletPoint(
    icon: ImageVector,
    iconTint: Color,
    textEs: String,
    textEn: String,
    isSpanish: Boolean
) {
    BulletPoint(
        iconContent = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier
                    .padding(top = 2.dp)
                    .size(18.dp)
            )
        },
        textEs = textEs,
        textEn = textEn,
        isSpanish = isSpanish
    )
}

@Composable
fun BulletPoint(
    iconContent: @Composable () -> Unit,
    textEs: String,
    textEn: String,
    isSpanish: Boolean
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        iconContent()
        Text(
            text = if (isSpanish) textEs else textEn,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
