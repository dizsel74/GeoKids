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
import androidx.compose.material.icons.filled.Translate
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
import androidx.compose.ui.unit.sp
import com.example.ui.FeedbackManager
import com.example.ui.components.GeometryWebView
import com.example.ui.theme.GeoBlue
import com.example.ui.theme.GeoCard
import com.example.ui.theme.GeoNavy
import com.example.ui.theme.GeoOutline
import com.example.ui.theme.GeoSurface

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
        descriptionEs = "¡Tiene 6 caras que son cuadrados perfectos iguales! Es como un dado de juego.",
        descriptionEn = "It has 6 faces that are identical perfect squares! It's just like a playing die."
    )

    object RectangularPrism : GeometricShape(
        id = "prism",
        nameEs = "Prisma rectangular / Paralelepípedo",
        nameEn = "Rectangular prism",
        vertices = 8,
        edges = 12,
        faces = 6,
        descriptionEs = "Tiene caras rectangulares. ¡Piensa en una caja de cereal o en tu libro favorito!",
        descriptionEn = "It has rectangular faces. Think of a cereal box or your favorite book!"
    )

    object TriangularPrism : GeometricShape(
        id = "triangular_prism",
        nameEs = "Prisma triangular",
        nameEn = "Triangular prism",
        vertices = 6,
        edges = 9,
        faces = 5,
        descriptionEs = "¡Tiene 2 bases triangulares iguales y 3 caras laterales rectangulares! Como una tienda de campaña.",
        descriptionEn = "It has 2 identical triangular bases and 3 rectangular side faces! Just like a camping tent."
    )

    object Pyramid : GeometricShape(
        id = "pyramid",
        nameEs = "Pirámide de base cuadrada",
        nameEn = "Square-based pyramid",
        vertices = 5,
        edges = 8,
        faces = 5,
        descriptionEs = "¡Tiene una base cuadrada abajo y sus lados terminan en una punta arriba (cúspide)!",
        descriptionEn = "It has a square base at the bottom, and all its sides meet at a point (apex) at the top!"
    )

    object TriangularPyramid : GeometricShape(
        id = "triangular_pyramid",
        nameEs = "Pirámide de base triangular",
        nameEn = "Triangular pyramid",
        vertices = 4,
        edges = 6,
        faces = 4,
        descriptionEs = "¡Tiene una base triangular abajo y 3 caras triangulares laterales! También se llama tetraedro.",
        descriptionEn = "It has a triangular base at the bottom and 3 triangular sides! It is also known as a tetrahedron."
    )

    object Cone : GeometricShape(
        id = "cone",
        nameEs = "Cono",
        nameEn = "Cone",
        vertices = 1,
        edges = 1,
        faces = 2,
        descriptionEs = "¡Tiene 1 base plana circular abajo y 1 superficie curva que termina en una sola punta arriba (vértice)! Como un cono de helado o un gorro de fiesta.",
        descriptionEn = "It has 1 flat circular base at the bottom and 1 curved surface that meets at a single tip (apex) at the top! Just like an ice cream cone or a party hat."
    )

    object Cylinder : GeometricShape(
        id = "cylinder",
        nameEs = "Cilindro",
        nameEn = "Cylinder",
        vertices = 0,
        edges = 2,
        faces = 3,
        descriptionEs = "¡Tiene 2 caras planas circulares (bases) y 1 superficie curva a su alrededor! Como una lata de refresco.",
        descriptionEn = "It has 2 flat circular faces (bases) and 1 curved surface around it! Just like a soda can."
    )
}

@OptIn(ExperimentalMaterial3Api::class)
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

    val backgroundColor = GeoSurface

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .verticalScroll(scrollState)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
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
                    label = "dropdown_arrow_rotation"
                )
                ExposedDropdownMenuBox(
                    expanded = dropdownExpanded,
                    onExpandedChange = { dropdownExpanded = it },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    var showTranslation by remember(selectedShape) { mutableStateOf(false) }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                            .semantics {
                                role = Role.DropdownList
                                contentDescription = selectorDescription
                            }
                            .testTag("shape_selector_dropdown"),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                        border = if (dropdownExpanded) BorderStroke(2.dp, GeoBlue) else null
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (showTranslation) selectedShape.nameEs else selectedShape.nameEn,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 18.sp,
                                        lineHeight = 24.sp,
                                        color = GeoNavy
                                    ),
                                    modifier = Modifier.weight(1f, fill = false)
                                )
                                IconButton(
                                    onClick = { showTranslation = !showTranslation },
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Translate,
                                        contentDescription = if (isSpanish) "Traducir" else "Translate",
                                        tint = GeoBlue,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                            Icon(
                                imageVector = Icons.Default.ArrowDropDown,
                                contentDescription = null,
                                tint = if (dropdownExpanded) GeoBlue else GeoNavy,
                                modifier = Modifier
                                    .size(30.dp)
                                    .rotate(arrowRotation)
                            )
                        }
                    }

                    ExposedDropdownMenu(
                        expanded = dropdownExpanded,
                        onDismissRequest = { dropdownExpanded = false },
                        shape = RoundedCornerShape(16.dp),
                        containerColor = Color.White,
                        shadowElevation = 6.dp,
                        border = BorderStroke(1.5.dp, GeoOutline)
                    ) {
                        shapes.forEach { shape ->
                            val isSelected = selectedShape == shape
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = if (isSpanish) shape.nameEs else shape.nameEn,
                                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                                        fontSize = 18.sp,
                                        lineHeight = 24.sp,
                                        color = if (isSelected) GeoBlue else GeoNavy
                                    )
                                },
                                trailingIcon = if (isSelected) {
                                    {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = null,
                                            tint = GeoBlue,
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
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(if (isSelected) GeoCard else Color.Transparent)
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
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color.White)
                ) {
                    GeometryWebView(
                        shape = selectedShape.id,
                        showVertices = showVertices,
                        showEdges = showEdges,
                        showFaces = showFaces,
                        autoRotate = autoRotate,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(24.dp))
                            .semantics { contentDescription = viewerDescription }
                            .testTag("geometry_3d_view")
                    )

                    IconButton(
                        onClick = { autoRotate = !autoRotate },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .border(1.5.dp, GeoOutline, CircleShape)
                            .testTag("toggle_auto_rotate_button")
                    ) {
                        Icon(
                            imageVector = if (autoRotate) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = if (autoRotate) {
                                if (isSpanish) "Pausar giro" else "Pause spin"
                            } else {
                                if (isSpanish) "Girar figura" else "Spin shape"
                            },
                            tint = GeoNavy,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                // Interactive Shape Statistics Section (Tap Vertices, Edges, or Faces to toggle)
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = if (isSpanish) "Elementos" else "Elements",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = GeoNavy
                        )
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
                            subLabelEs = "Líneas",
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
                            subLabelEs = "Lados",
                            subLabelEn = "Sides",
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
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Normal,
                            fontSize = 16.sp,
                            lineHeight = 22.sp
                        ),
                        color = GeoNavy,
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
        containerColor = Color.White,
        titleContentColor = GeoNavy,
        textContentColor = GeoNavy,
        title = {
            Text(
                text = if (isSpanish) "¿Cómo funciona?" else "How does it work?",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 22.sp,
                    lineHeight = 30.sp
                ),
                color = GeoNavy
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                BulletPoint(
                    icon = Icons.Default.Autorenew,
                    iconTint = GeoBlue,
                    textEs = "Gira con tu dedo: Arrastra tu dedo por el visor para girar el cuerpo en todas direcciones.",
                    textEn = "Spin with your finger: Drag across the screen to rotate the shape in all directions.",
                    isSpanish = isSpanish
                )
                BulletPoint(
                    icon = Icons.Default.Circle,
                    iconTint = Color(0xFFFF5A36),
                    textEs = "Vértices: Son las 'esquinas' donde se juntan las líneas. ¡Se iluminan con esferas rojas!",
                    textEn = "Vertices: These are the 'corners' where lines meet. They glow with red spheres!",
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
                    textEs = "Aristas: Son las 'líneas' o bordes que unen las esquinas. ¡Son líneas gruesas azul marino!",
                    textEn = "Edges: These are the 'lines' or borders connecting corners. They are thick dark navy lines!",
                    isSpanish = isSpanish
                )
                BulletPoint(
                    icon = Icons.Default.Square,
                    iconTint = Color(0xFF4E7DFF),
                    textEs = "Caras: Son las superficies planas de los lados de la figura. ¡Están pintadas de azul!",
                    textEn = "Faces: These are the flat side surfaces of the shape. They are painted blue!",
                    isSpanish = isSpanish
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(
                    containerColor = GeoBlue,
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = if (isSpanish) "¡Entendido!" else "Got it!",
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    lineHeight = 24.sp
                )
            }
        },
        shape = RoundedCornerShape(24.dp)
    )
}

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
        targetValue = if (isSelected) bgColor else Color(0xFFF1F5F9),
        label = "stat_container_color"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) activeColor else Color(0xFF64748B),
        label = "stat_border_color"
    )
    val primaryContentColor by animateColorAsState(
        targetValue = if (isSelected) numberColor else Color(0xFF475569),
        label = "stat_primary_content_color"
    )
    val secondaryContentColor by animateColorAsState(
        targetValue = if (isSelected) GeoNavy else Color(0xFF475569),
        label = "stat_secondary_content_color"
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
            .clip(RoundedCornerShape(18.dp))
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
        shape = RoundedCornerShape(18.dp),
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
                    .background(if (isSelected) activeColor else Color.Transparent)
                    .border(
                        width = 1.5.dp,
                        color = if (isSelected) activeColor else Color(0xFF64748B),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (isSelected) {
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
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 28.sp,
                        lineHeight = 32.sp
                    ),
                    color = primaryContentColor
                )
                Text(
                    text = if (isSpanish) labelEs else labelEn,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        lineHeight = 19.sp
                    ),
                    color = secondaryContentColor,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "(${if (isSpanish) subLabelEs else subLabelEn})",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Medium,
                        fontSize = 14.sp,
                        lineHeight = 19.sp
                    ),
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
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                lineHeight = 22.sp
            ),
            color = GeoNavy
        )
    }
}
