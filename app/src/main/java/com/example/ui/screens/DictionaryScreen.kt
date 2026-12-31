package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.ui.FeedbackManager

sealed class ProgressionData(
    val id: String,
    val flatEs: String,
    val flatEn: String,
    val solidEs: String,
    val solidEn: String,
    val explanationEs: String,
    val explanationEn: String,
    val color2D: Color,
    val color3D: Color
) {
    object SquareToCube : ProgressionData(
        id = "square_to_cube",
        flatEs = "Cuadrado",
        flatEn = "Square",
        solidEs = "Cubo",
        solidEn = "Cube",
        explanationEs = "¡Junta 6 cuadrados como si fueran paredes y te sale un cubo!",
        explanationEn = "Put 6 squares together like walls, and you get a cube!",
        color2D = Color(0xFFFF8A65), // Pastel orange
        color3D = Color(0xFFEF4444)  // Bold red-orange
    )

    object RectangleToPrism : ProgressionData(
        id = "rect_to_prism",
        flatEs = "Rectángulo",
        flatEn = "Rectangle",
        solidEs = "Prisma rectangular",
        solidEn = "Rectangular prism",
        explanationEs = "¡Con rectángulos armas una caja larga en 3D!",
        explanationEn = "Use rectangles to build a long 3D box!",
        color2D = Color(0xFF4FC3F7), // Pastel blue
        color3D = Color(0xFF2563EB)  // Bold blue
    )

    object TriangleToPrism : ProgressionData(
        id = "tri_to_prism",
        flatEs = "Triángulo",
        flatEn = "Triangle",
        solidEs = "Prisma Triangular",
        solidEn = "Triangular Prism",
        explanationEs = "2 triángulos y 3 rectángulos forman este prisma. ¡Como una resbaladilla!",
        explanationEn = "2 triangles and 3 rectangles make this prism. Like a slide at the park!",
        color2D = Color(0xFF81C784), // Pastel green
        color3D = Color(0xFF10B981)  // Bold green
    )

    object CircleToCylinder : ProgressionData(
        id = "circle_to_cylinder",
        flatEs = "Círculo",
        flatEn = "Circle",
        solidEs = "Cilindro",
        solidEn = "Cylinder",
        explanationEs = "Estira un círculo hacia arriba y te sale un cilindro. ¡Como una lata de refresco!",
        explanationEn = "Stretch a circle up, and you get a cylinder. Just like a soda can!",
        color2D = Color(0xFFFFD54F), // Pastel yellow
        color3D = Color(0xFFF59E0B)  // Bold amber
    )
}

data class Polygon2DData(
    val id: String,
    val categoryEs: String,
    val categoryEn: String,
    val nameEs: String,
    val nameEn: String,
    val descEs: String,
    val descEn: String,
    val color: Color
)

val polygons2DList = listOf(
    // Triangles
    Polygon2DData(
        id = "equilateral_tri",
        categoryEs = "Triángulos (3 lados)",
        categoryEn = "Triangles (3 sides)",
        nameEs = "Triángulo Equilátero",
        nameEn = "Equilateral Triangle",
        descEs = "¡Sus 3 lados miden lo mismo!",
        descEn = "All 3 sides are the same length!",
        color = Color(0xFFEF4444)
    ),
    Polygon2DData(
        id = "isosceles_tri",
        categoryEs = "Triángulos (3 lados)",
        categoryEn = "Triangles (3 sides)",
        nameEs = "Triángulo Isósceles",
        nameEn = "Isosceles Triangle",
        descEs = "2 lados son iguales y 1 es diferente. ¡Como una rebanada de pizza!",
        descEn = "2 sides are the same and 1 is different. Like a slice of pizza!",
        color = Color(0xFFF59E0B)
    ),
    Polygon2DData(
        id = "scalene_tri",
        categoryEs = "Triángulos (3 lados)",
        categoryEn = "Triangles (3 sides)",
        nameEs = "Triángulo Escaleno",
        nameEn = "Scalene Triangle",
        descEs = "Sus 3 lados son diferentes. ¡Ninguno mide igual!",
        descEn = "All 3 sides are different. None of them match!",
        color = Color(0xFF10B981)
    ),
    // Quadrilaterals
    Polygon2DData(
        id = "square",
        categoryEs = "Cuadriláteros (4 lados)",
        categoryEn = "Quadrilaterals (4 sides)",
        nameEs = "Cuadrado",
        nameEn = "Square",
        descEs = "¡4 lados iguales y 4 esquinas rectas, como la de una hoja!",
        descEn = "4 equal sides and 4 square corners!",
        color = Color(0xFF3B82F6)
    ),
    Polygon2DData(
        id = "rectangle",
        categoryEs = "Cuadriláteros (4 lados)",
        categoryEn = "Quadrilaterals (4 sides)",
        nameEs = "Rectángulo",
        nameEn = "Rectangle",
        descEs = "2 lados largos, 2 cortos y 4 esquinas rectas. ¡Como una puerta!",
        descEn = "2 long sides, 2 short sides and 4 square corners. Like a door!",
        color = Color(0xFF6366F1)
    ),
    Polygon2DData(
        id = "rhombus",
        categoryEs = "Cuadriláteros (4 lados)",
        categoryEn = "Quadrilaterals (4 sides)",
        nameEs = "Rombo",
        nameEn = "Rhombus",
        descEs = "4 lados iguales, pero está inclinado. ¡Como un papalote!",
        descEn = "4 equal sides, but it leans over. Like a kite!",
        color = Color(0xFF8B5CF6)
    ),
    Polygon2DData(
        id = "trapezoid",
        categoryEs = "Cuadriláteros (4 lados)",
        categoryEn = "Quadrilaterals (4 sides)",
        nameEs = "Trapecio",
        nameEn = "Trapezoid",
        descEs = "Corto arriba, largo abajo y con lados inclinados. ¡Como una falda!",
        descEn = "A short top, a long bottom and slanted sides. Like a skirt!",
        color = Color(0xFFEC4899)
    ),
    Polygon2DData(
        id = "parallelogram",
        categoryEs = "Cuadriláteros (4 lados)",
        categoryEn = "Quadrilaterals (4 sides)",
        nameEs = "Paralelogramo",
        nameEn = "Parallelogram",
        descEs = "¡Es como un rectángulo que se ladeó!",
        descEn = "It's like a rectangle that's leaning over!",
        color = Color(0xFF14B8A6)
    ),
    // More sides
    Polygon2DData(
        id = "pentagon",
        categoryEs = "Con más lados",
        categoryEn = "More sides",
        nameEs = "Pentágono",
        nameEn = "Pentagon",
        descEs = "5 lados iguales. ¡Parece una casita!",
        descEn = "5 equal sides. It looks like a little house!",
        color = Color(0xFF06B6D4)
    ),
    Polygon2DData(
        id = "hexagon",
        categoryEs = "Con más lados",
        categoryEn = "More sides",
        nameEs = "Hexágono",
        nameEn = "Hexagon",
        descEs = "6 lados iguales. ¡Las abejas hacen su panal con esta forma!",
        descEn = "6 equal sides. Bees build their honeycomb with this shape!",
        color = Color(0xFFF43F5E)
    ),
    Polygon2DData(
        id = "octagon",
        categoryEs = "Con más lados",
        categoryEn = "More sides",
        nameEs = "Octágono",
        nameEn = "Octagon",
        descEs = "8 lados iguales. ¡Es la forma de la señal de alto!",
        descEn = "8 equal sides. It's the shape of a stop sign!",
        color = Color(0xFF84CC16)
    ),
    // Round shapes
    Polygon2DData(
        id = "circle",
        categoryEs = "Figuras redondas",
        categoryEn = "Round shapes",
        nameEs = "Círculo",
        nameEn = "Circle",
        descEs = "¡Bien redondito! Todos sus puntos están igual de lejos del centro.",
        descEn = "Perfectly round! Every point is the same distance from the middle.",
        color = Color(0xFF10B981)
    ),
    Polygon2DData(
        id = "oval_ellipse",
        categoryEs = "Figuras redondas",
        categoryEn = "Round shapes",
        nameEs = "Óvalo",
        nameEn = "Oval",
        descEs = "Es como un círculo estirado. ¡Tiene forma de huevo!",
        descEn = "It's like a stretched circle. It's shaped like an egg!",
        color = Color(0xFFEAB308)
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DictionaryScreen(
    isSpanish: Boolean,
    modifier: Modifier = Modifier
) {
    var activeSubTab by remember { mutableStateOf("2d_polygons") } // "2d_polygons" or "2d_to_3d"
    var expandedCategory by rememberSaveable { mutableStateOf<String?>(null) }

    val items = listOf(
        ProgressionData.SquareToCube,
        ProgressionData.RectangleToPrism,
        ProgressionData.TriangleToPrism,
        ProgressionData.CircleToCylinder
    )

    LaunchedEffect(activeSubTab) {
        if (activeSubTab == "2d_to_3d") {
            kotlinx.coroutines.delay(200)
            com.example.ui.TtsManager.speak("Cube")
        }
    }

    val backgroundColor = MaterialTheme.colorScheme.background

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Segmented Sub-tab selector
        val context = LocalContext.current
        val view = LocalView.current
        SingleChoiceSegmentedButtonRow(
            modifier = Modifier.fillMaxWidth()
        ) {
            SegmentedButton(
                selected = activeSubTab == "2d_polygons",
                onClick = {
                    if (activeSubTab != "2d_polygons") {
                        FeedbackManager.vibrateToggle(context, view)
                        activeSubTab = "2d_polygons"
                    }
                },
                shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                modifier = Modifier.testTag("subtab_2d_polygons")
            ) {
                Text(
                    text = if (isSpanish) "Planas 2D" else "2D Flat",
                    style = MaterialTheme.typography.labelMedium
                )
            }
            SegmentedButton(
                selected = activeSubTab == "2d_to_3d",
                onClick = {
                    if (activeSubTab != "2d_to_3d") {
                        FeedbackManager.vibrateToggle(context, view)
                        activeSubTab = "2d_to_3d"
                    }
                },
                shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                modifier = Modifier.testTag("subtab_3d_solid")
            ) {
                Text(
                    text = if (isSpanish) "Figuras 3D" else "3D Solid",
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }

        // LazyColumn for lists
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .testTag("dictionary_list"),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            if (activeSubTab == "2d_polygons") {
                val grouped = polygons2DList.groupBy { it.categoryEn }
                items(
                    items = grouped.entries.toList(),
                    key = { it.key }
                ) { (categoryKey, shapeList) ->
                    val categoryName = if (isSpanish) {
                        shapeList.first().categoryEs
                    } else {
                        shapeList.first().categoryEn
                    }
                    val isExpanded = expandedCategory == categoryKey
                    CategoryAccordionCard(
                        categoryKey = categoryKey,
                        categoryName = categoryName,
                        shapes = shapeList,
                        isExpanded = isExpanded,
                        isSpanish = isSpanish,
                        onToggle = {
                            FeedbackManager.vibrateToggle(context, view)
                            expandedCategory = if (isExpanded) null else categoryKey
                        }
                    )
                }
            } else {
                items(items) { item ->
                    DictionaryCard(item = item, isSpanish = isSpanish)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun CategoryAccordionCard(
    categoryKey: String,
    categoryName: String,
    shapes: List<Polygon2DData>,
    isExpanded: Boolean,
    isSpanish: Boolean,
    onToggle: () -> Unit
) {
    val arrowRotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec(),
        label = "accordion_arrow_rotation"
    )
    val stateText = if (isSpanish) {
        if (isExpanded) "Expandido" else "Contraído"
    } else {
        if (isExpanded) "Expanded" else "Collapsed"
    }
    val clickActionLabel = if (isSpanish) {
        if (isExpanded) "Ocultar figuras" else "Mostrar figuras"
    } else {
        if (isExpanded) "Hide shapes" else "Show shapes"
    }
    val countLabel = if (isSpanish) {
        "${shapes.size} figuras"
    } else {
        "${shapes.size} shapes"
    }

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("category_accordion_${categoryKey.lowercase().replace(Regex("[^a-z0-9]+"), "_")}"),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .semantics {
                        stateDescription = stateText
                    }
                    .clickable(
                        onClickLabel = clickActionLabel,
                        onClick = onToggle
                    )
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    val secondaryColor = MaterialTheme.colorScheme.onSurfaceVariant
                    val titleAnnotated = buildAnnotatedString {
                        val parenIndex = categoryName.indexOf(" (")
                        if (parenIndex >= 0) {
                            append(categoryName.substring(0, parenIndex))
                            withStyle(
                                SpanStyle(
                                    fontWeight = FontWeight.Normal,
                                    color = secondaryColor
                                )
                            ) {
                                append(categoryName.substring(parenIndex))
                            }
                        } else {
                            append(categoryName)
                        }
                    }
                    Text(
                        text = titleAnnotated,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = countLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .size(30.dp)
                        .rotate(arrowRotation)
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically(animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec()) +
                    fadeIn(animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec()),
                exit = shrinkVertically(animationSpec = MaterialTheme.motionScheme.defaultSpatialSpec()) +
                    fadeOut(animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec())
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    shapes.forEachIndexed { index, shape ->
                        Polygon2DRow(shape = shape, isSpanish = isSpanish)
                        if (index < shapes.lastIndex) {
                            HorizontalDivider(
                                color = MaterialTheme.colorScheme.outlineVariant,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DictionaryCard(
    item: ProgressionData,
    isSpanish: Boolean
) {
    val textColor3D = if (item.color3D == Color(0xFFEF4444)) MaterialTheme.colorScheme.error else item.color3D

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.large)
            .clickable(
                onClickLabel = if (isSpanish) "Escuchar nombre" else "Listen to name"
            ) {
                com.example.ui.TtsManager.speak(item.solidEn)
            }
            .testTag("dictionary_card_${item.id}"),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLowest),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Visual comparison row (full width, clipped by Card corners)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(item.color3D.copy(alpha = 0.05f))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // 2D Part
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = if (isSpanish) "Plana 2D" else "2D Flat",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    ShapeCanvas(shapeId = item.id, is3D = false, color = item.color2D)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isSpanish) item.flatEs else item.flatEn,
                        style = MaterialTheme.typography.titleMedium,
                        color = textColor3D,
                        textAlign = TextAlign.Center
                    )
                }

                // Growth Arrow
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(horizontal = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = if (isSpanish) "Se vuelve" else "Turns into",
                        tint = textColor3D,
                        modifier = Modifier.size(24.dp)
                    )
                    Text(
                        text = if (isSpanish) "Se vuelve" else "Turns into",
                        style = MaterialTheme.typography.labelMedium,
                        color = textColor3D
                    )
                }

                // 3D Part
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = if (isSpanish) "Figura 3D" else "3D Solid",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    ShapeCanvas(shapeId = item.id, is3D = true, color = item.color3D)
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = if (isSpanish) item.solidEs else item.solidEn,
                            style = MaterialTheme.typography.titleMedium,
                            color = textColor3D,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            // Explanatory text section on white card background
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = if (isSpanish) "¿Cómo se hace?" else "How is it made?",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isSpanish) item.explanationEs else item.explanationEn,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun ShapeCanvas(
    shapeId: String,
    is3D: Boolean,
    color: Color
) {
    Canvas(
        modifier = Modifier
            .size(80.dp)
            .padding(4.dp)
    ) {
        val w = size.width
        val h = size.height

        if (!is3D) {
            // Draw 2D Shapes on Canvas
            when (shapeId) {
                "square_to_cube" -> {
                    // Square
                    val sizeSquare = w * 0.7f
                    val x = (w - sizeSquare) / 2
                    val y = (h - sizeSquare) / 2
                    drawRect(
                        color = color,
                        topLeft = Offset(x, y),
                        size = Size(sizeSquare, sizeSquare)
                    )
                    drawRect(
                        color = color.darken(),
                        topLeft = Offset(x, y),
                        size = Size(sizeSquare, sizeSquare),
                        style = Stroke(width = 3.dp.toPx(), join = StrokeJoin.Miter)
                    )
                }
                "rect_to_prism" -> {
                    // Rectangle
                    val rw = w * 0.85f
                    val rh = h * 0.5f
                    val rx = (w - rw) / 2
                    val ry = (h - rh) / 2
                    drawRect(
                        color = color,
                        topLeft = Offset(rx, ry),
                        size = Size(rw, rh)
                    )
                    drawRect(
                        color = color.darken(),
                        topLeft = Offset(rx, ry),
                        size = Size(rw, rh),
                        style = Stroke(width = 3.dp.toPx(), join = StrokeJoin.Miter)
                    )
                }
                "tri_to_prism" -> {
                    // Triangle
                    val path = Path().apply {
                        moveTo(w / 2, h * 0.15f)
                        lineTo(w * 0.15f, h * 0.85f)
                        lineTo(w * 0.85f, h * 0.85f)
                        close()
                    }
                    drawPath(path = path, color = color)
                    drawPath(path = path, color = color.darken(), style = Stroke(width = 3.dp.toPx()))
                }
                "circle_to_cylinder" -> {
                    // Circle
                    val r = w * 0.35f
                    drawCircle(color = color, radius = r, center = Offset(w / 2, h / 2))
                    drawCircle(color = color.darken(), radius = r, center = Offset(w / 2, h / 2), style = Stroke(width = 3.dp.toPx()))
                }
            }
        } else {
            // Draw 3D Isometric Projection Drawings on Canvas
            when (shapeId) {
                "square_to_cube" -> {
                    // 3D Cube isometric sketch
                    // Front face, top face, right face
                    val p = Path()
                    // Front Face
                    val fx = w * 0.15f
                    val fy = h * 0.45f
                    val cw = w * 0.5f
                    
                    // Let's sketch it manually
                    // Front Face: (fx, fy) -> (fx+cw, fy) -> (fx+cw, fy+cw) -> (fx, fy+cw)
                    p.moveTo(fx, fy)
                    p.lineTo(fx + cw, fy)
                    p.lineTo(fx + cw, fy + cw)
                    p.lineTo(fx, fy + cw)
                    p.close()
                    drawPath(path = p, color = color)

                    // Top Face: (fx, fy) -> (fx+cw, fy) -> (fx+cw+20, fy-20) -> (fx+20, fy-20)
                    val ox = 18.dp.toPx()
                    val oy = 18.dp.toPx()
                    val pTop = Path().apply {
                        moveTo(fx, fy)
                        lineTo(fx + cw, fy)
                        lineTo(fx + cw + ox, fy - oy)
                        lineTo(fx + ox, fy - oy)
                        close()
                    }
                    drawPath(path = pTop, color = color.lighten(0.15f))

                    // Right Face: (fx+cw, fy) -> (fx+cw+ox, fy-oy) -> (fx+cw+ox, fy-oy+cw) -> (fx+cw, fy+cw)
                    val pRight = Path().apply {
                        moveTo(fx + cw, fy)
                        lineTo(fx + cw + ox, fy - oy)
                        lineTo(fx + cw + ox, fy - oy + cw)
                        lineTo(fx + cw, fy + cw)
                        close()
                    }
                    drawPath(path = pRight, color = color.darken(0.15f))

                    // Draw Edges
                    drawPath(p, color.darken(0.4f), style = Stroke(width = 2.5.dp.toPx()))
                    drawPath(pTop, color.darken(0.4f), style = Stroke(width = 2.5.dp.toPx()))
                    drawPath(pRight, color.darken(0.4f), style = Stroke(width = 2.5.dp.toPx()))
                }
                "rect_to_prism" -> {
                    // Rectangular Prism isometric sketch
                    val fx = w * 0.1f
                    val fy = h * 0.45f
                    val pw = w * 0.55f
                    val ph = h * 0.35f
                    val ox = 18.dp.toPx()
                    val oy = 15.dp.toPx()

                    // Front
                    val pFront = Path().apply {
                        moveTo(fx, fy)
                        lineTo(fx + pw, fy)
                        lineTo(fx + pw, fy + ph)
                        lineTo(fx, fy + ph)
                        close()
                    }
                    drawPath(pFront, color)

                    // Top
                    val pTop = Path().apply {
                        moveTo(fx, fy)
                        lineTo(fx + pw, fy)
                        lineTo(fx + pw + ox, fy - oy)
                        lineTo(fx + ox, fy - oy)
                        close()
                    }
                    drawPath(pTop, color.lighten(0.15f))

                    // Right
                    val pRight = Path().apply {
                        moveTo(fx + pw, fy)
                        lineTo(fx + pw + ox, fy - oy)
                        lineTo(fx + pw + ox, fy - oy + ph)
                        lineTo(fx + pw, fy + ph)
                        close()
                    }
                    drawPath(pRight, color.darken(0.15f))

                    drawPath(pFront, color.darken(0.4f), style = Stroke(width = 2.5.dp.toPx()))
                    drawPath(pTop, color.darken(0.4f), style = Stroke(width = 2.5.dp.toPx()))
                    drawPath(pRight, color.darken(0.4f), style = Stroke(width = 2.5.dp.toPx()))
                }
                "tri_to_prism" -> {
                    // Triangular prism isometric sketch
                    // Base triangle at front, base triangle at back, side rectangles
                    val fx = w * 0.15f
                    val fy = h * 0.8f
                    val pw = w * 0.45f
                    val ph = h * 0.45f
                    val ox = 20.dp.toPx()
                    val oy = 18.dp.toPx()

                    // Front Triangle (fx, fy) -> (fx+pw, fy) -> (fx+pw/2, fy-ph)
                    val pFront = Path().apply {
                        moveTo(fx, fy)
                        lineTo(fx + pw, fy)
                        lineTo(fx + pw / 2, fy - ph)
                        close()
                    }
                    drawPath(pFront, color)

                    // Side Slanted Face (fx+pw/2, fy-ph) -> (fx+pw/2+ox, fy-ph-oy) -> (fx+pw+ox, fy-oy) -> (fx+pw, fy)
                    val pSlanted = Path().apply {
                        moveTo(fx + pw / 2, fy - ph)
                        lineTo(fx + pw / 2 + ox, fy - ph - oy)
                        lineTo(fx + pw + ox, fy - oy)
                        lineTo(fx + pw, fy)
                        close()
                    }
                    drawPath(pSlanted, color.lighten(0.15f))

                    // Side Bottom Face (fx, fy) -> (fx+pw, fy) -> (fx+pw+ox, fy-oy) -> (fx+ox, fy-oy) [hidden, so just draw slanted & front]
                    
                    // Draw edges
                    drawPath(pFront, color.darken(0.4f), style = Stroke(width = 2.5.dp.toPx()))
                    drawPath(pSlanted, color.darken(0.4f), style = Stroke(width = 2.5.dp.toPx()))
                    
                    // Extra back-side triangle edges to make it look truly 3D
                    val pBackLines = Path().apply {
                        moveTo(fx + pw / 2 + ox, fy - ph - oy)
                        lineTo(fx + ox, fy - oy)
                        lineTo(fx + pw + ox, fy - oy)
                        moveTo(fx, fy)
                        lineTo(fx + ox, fy - oy)
                    }
                    drawPath(pBackLines, color.darken(0.4f), style = Stroke(width = 2.5.dp.toPx()))
                }
                "circle_to_cylinder" -> {
                    // Cylinder isometric sketch
                    // Top ellipse, bottom semi-ellipse, vertical side lines
                    val cx = w * 0.5f
                    val cyTop = h * 0.3f
                    val cyBot = h * 0.7f
                    val rx = w * 0.35f
                    val ry = h * 0.12f

                    // Bottom face (filled cylinder body)
                    // Draw main body rect
                    drawRect(
                        color = color,
                        topLeft = Offset(cx - rx, cyTop),
                        size = Size(rx * 2, cyBot - cyTop)
                    )
                    
                    // Bottom cap
                    drawOval(
                        color = color,
                        topLeft = Offset(cx - rx, cyBot - ry),
                        size = Size(rx * 2, ry * 2)
                    )

                    // Top cap (lighter shade)
                    drawOval(
                        color = color.lighten(0.15f),
                        topLeft = Offset(cx - rx, cyTop - ry),
                        size = Size(rx * 2, ry * 2)
                    )

                    // Outline top
                    drawOval(
                        color = color.darken(0.4f),
                        topLeft = Offset(cx - rx, cyTop - ry),
                        size = Size(rx * 2, ry * 2),
                        style = Stroke(width = 2.5.dp.toPx())
                    )

                    // Outline bottom half
                    val pathBottomHalf = Path().apply {
                        moveTo(cx - rx, cyBot)
                        // quadratic to approximate semi circle
                        quadraticTo(cx, cyBot + ry, cx + rx, cyBot)
                    }
                    drawPath(pathBottomHalf, color.darken(0.4f), style = Stroke(width = 2.5.dp.toPx()))

                    // Vertical lines
                    drawLine(
                        color = color.darken(0.4f),
                        start = Offset(cx - rx, cyTop),
                        end = Offset(cx - rx, cyBot),
                        strokeWidth = 2.5.dp.toPx()
                    )
                    drawLine(
                        color = color.darken(0.4f),
                        start = Offset(cx + rx, cyTop),
                        end = Offset(cx + rx, cyBot),
                        strokeWidth = 2.5.dp.toPx()
                    )
                }
            }
        }
    }
}

@Composable
fun Polygon2DRow(
    shape: Polygon2DData,
    isSpanish: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(
                onClickLabel = if (isSpanish) "Escuchar nombre" else "Listen to name"
            ) {
                com.example.ui.TtsManager.speak(shape.nameEn)
            }
            .padding(16.dp)
            .testTag("polygon_card_${shape.id}"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Visual display (left)
        Box(
            modifier = Modifier
                .size(88.dp)
                .background(shape.color.copy(alpha = 0.08f), MaterialTheme.shapes.large)
                .padding(4.dp),
            contentAlignment = Alignment.Center
        ) {
            PolygonCanvas(id = shape.id, color = shape.color)
        }

        // Description and title (right)
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = if (isSpanish) shape.nameEs else shape.nameEn,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f, fill = false)
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp)
                )
            }

            Text(
                text = if (isSpanish) shape.descEs else shape.descEn,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun PolygonCanvas(
    id: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Canvas(
        modifier = modifier
            .size(80.dp)
            .padding(4.dp)
    ) {
        val w = size.width
        val h = size.height

        val strokeWidth = 3.dp.toPx()
        val outlineColor = color.darken()

        when (id) {
            "equilateral_tri" -> {
                val path = Path().apply {
                    moveTo(w / 2, h * 0.15f)
                    lineTo(w * 0.15f, h * 0.85f)
                    lineTo(w * 0.85f, h * 0.85f)
                    close()
                }
                drawPath(path = path, color = color)
                drawPath(path = path, color = outlineColor, style = Stroke(width = strokeWidth))
            }
            "isosceles_tri" -> {
                val path = Path().apply {
                    moveTo(w / 2, h * 0.1f)
                    lineTo(w * 0.3f, h * 0.9f)
                    lineTo(w * 0.7f, h * 0.9f)
                    close()
                }
                drawPath(path = path, color = color)
                drawPath(path = path, color = outlineColor, style = Stroke(width = strokeWidth))
            }
            "scalene_tri" -> {
                val path = Path().apply {
                    moveTo(w * 0.45f, h * 0.15f)
                    lineTo(w * 0.15f, h * 0.85f)
                    lineTo(w * 0.9f, h * 0.7f)
                    close()
                }
                drawPath(path = path, color = color)
                drawPath(path = path, color = outlineColor, style = Stroke(width = strokeWidth))
            }
            "square" -> {
                val sizeSquare = w * 0.7f
                val x = (w - sizeSquare) / 2
                val y = (h - sizeSquare) / 2
                drawRect(
                    color = color,
                    topLeft = Offset(x, y),
                    size = Size(sizeSquare, sizeSquare)
                )
                drawRect(
                    color = outlineColor,
                    topLeft = Offset(x, y),
                    size = Size(sizeSquare, sizeSquare),
                    style = Stroke(width = strokeWidth, join = StrokeJoin.Miter)
                )
            }
            "rectangle" -> {
                val rw = w * 0.85f
                val rh = h * 0.5f
                val rx = (w - rw) / 2
                val ry = (h - rh) / 2
                drawRect(
                    color = color,
                    topLeft = Offset(rx, ry),
                    size = Size(rw, rh)
                )
                drawRect(
                    color = outlineColor,
                    topLeft = Offset(rx, ry),
                    size = Size(rw, rh),
                    style = Stroke(width = strokeWidth, join = StrokeJoin.Miter)
                )
            }
            "rhombus" -> {
                val path = Path().apply {
                    moveTo(w / 2, h * 0.15f)
                    lineTo(w * 0.85f, h / 2)
                    lineTo(w / 2, h * 0.85f)
                    lineTo(w * 0.15f, h / 2)
                    close()
                }
                drawPath(path = path, color = color)
                drawPath(path = path, color = outlineColor, style = Stroke(width = strokeWidth, join = StrokeJoin.Miter))
            }
            "trapezoid" -> {
                val path = Path().apply {
                    moveTo(w * 0.35f, h * 0.25f)
                    lineTo(w * 0.65f, h * 0.25f)
                    lineTo(w * 0.85f, h * 0.75f)
                    lineTo(w * 0.15f, h * 0.75f)
                    close()
                }
                drawPath(path = path, color = color)
                drawPath(path = path, color = outlineColor, style = Stroke(width = strokeWidth, join = StrokeJoin.Miter))
            }
            "parallelogram" -> {
                val path = Path().apply {
                    moveTo(w * 0.35f, h * 0.25f)
                    lineTo(w * 0.85f, h * 0.25f)
                    lineTo(w * 0.65f, h * 0.75f)
                    lineTo(w * 0.15f, h * 0.75f)
                    close()
                }
                drawPath(path = path, color = color)
                drawPath(path = path, color = outlineColor, style = Stroke(width = strokeWidth, join = StrokeJoin.Miter))
            }
            "pentagon" -> {
                val path = Path()
                val cx = w / 2
                val cy = h / 2
                val r = w * 0.38f
                for (i in 0 until 5) {
                    val angle = -Math.PI / 2 + (i * 2 * Math.PI / 5)
                    val px = cx + r * Math.cos(angle).toFloat()
                    val py = cy + r * Math.sin(angle).toFloat()
                    if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
                }
                path.close()
                drawPath(path = path, color = color)
                drawPath(path = path, color = outlineColor, style = Stroke(width = strokeWidth))
            }
            "hexagon" -> {
                val path = Path()
                val cx = w / 2
                val cy = h / 2
                val r = w * 0.38f
                for (i in 0 until 6) {
                    val angle = -Math.PI / 2 + (i * 2 * Math.PI / 6)
                    val px = cx + r * Math.cos(angle).toFloat()
                    val py = cy + r * Math.sin(angle).toFloat()
                    if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
                }
                path.close()
                drawPath(path = path, color = color)
                drawPath(path = path, color = outlineColor, style = Stroke(width = strokeWidth))
            }
            "octagon" -> {
                val path = Path()
                val cx = w / 2
                val cy = h / 2
                val r = w * 0.38f
                for (i in 0 until 8) {
                    val angle = -Math.PI / 2 + Math.PI / 8 + (i * 2 * Math.PI / 8)
                    val px = cx + r * Math.cos(angle).toFloat()
                    val py = cy + r * Math.sin(angle).toFloat()
                    if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
                }
                path.close()
                drawPath(path = path, color = color)
                drawPath(path = path, color = outlineColor, style = Stroke(width = strokeWidth))
            }
            "circle" -> {
                val r = w * 0.35f
                drawCircle(color = color, radius = r, center = Offset(w / 2, h / 2))
                drawCircle(color = outlineColor, radius = r, center = Offset(w / 2, h / 2), style = Stroke(width = strokeWidth))
            }
            "oval_ellipse" -> {
                drawOval(
                    color = color,
                    topLeft = Offset(w * 0.1f, h * 0.25f),
                    size = Size(w * 0.8f, h * 0.5f)
                )
                drawOval(
                    color = outlineColor,
                    topLeft = Offset(w * 0.1f, h * 0.25f),
                    size = Size(w * 0.8f, h * 0.5f),
                    style = Stroke(width = strokeWidth)
                )
            }
        }
    }
}

// Helper Extensions for colors
private fun Color.darken(factor: Float = 0.2f): Color {
    return Color(
        red = (this.red * (1f - factor)).coerceIn(0f, 1f),
        green = (this.green * (1f - factor)).coerceIn(0f, 1f),
        blue = (this.blue * (1f - factor)).coerceIn(0f, 1f),
        alpha = this.alpha
    )
}

private fun Color.lighten(factor: Float = 0.2f): Color {
    return Color(
        red = (this.red + (1f - this.red) * factor).coerceIn(0f, 1f),
        green = (this.green + (1f - this.green) * factor).coerceIn(0f, 1f),
        blue = (this.blue + (1f - this.blue) * factor).coerceIn(0f, 1f),
        alpha = this.alpha
    )
}
