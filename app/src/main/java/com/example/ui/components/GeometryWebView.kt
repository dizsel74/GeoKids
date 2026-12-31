package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sin
import kotlin.math.sqrt

private data class Vec3(val x: Float, val y: Float, val z: Float)

private data class Face3D(
    val indices: IntArray,
    val normal: Vec3
)

private data class ShapeModel3D(
    val vertices: List<Vec3>,
    val edges: List<Pair<Int, Int>>,
    val faces: List<Face3D>,
    val highlightVertexIndices: List<Int>
)

private data class ProjectedVertex(
    val x: Float,
    val y: Float,
    val z: Float,
    val scaleFactor: Float
)

private val FaceBaseRed = 78f
private val FaceBaseGreen = 125f
private val FaceBaseBlue = 255f
private val EdgeColor = Color(0xFF0B1A4F)
private val VertexCoreColor = Color(0xFFFF5A36)
private val VertexShadowColor = Color(0xFFD93B1A)

@Composable
fun GeometryWebView(
    shape: String,
    showVertices: Boolean,
    showEdges: Boolean,
    showFaces: Boolean,
    autoRotate: Boolean = true,
    modifier: Modifier = Modifier
) {
    val models = remember { buildShapeModels() }
    val model = models[shape] ?: models.getValue("cube")

    var rotationX by remember { mutableFloatStateOf(0.45f) }
    var rotationY by remember { mutableFloatStateOf(0.6f) }
    var isDragging by remember { mutableStateOf(false) }

    LaunchedEffect(autoRotate, isDragging) {
        if (!autoRotate || isDragging) return@LaunchedEffect
        var lastFrameNanos = 0L
        while (true) {
            withFrameNanos { frameNanos ->
                if (lastFrameNanos != 0L) {
                    val deltaSeconds = ((frameNanos - lastFrameNanos) / 1_000_000_000f)
                        .coerceIn(0f, 0.05f)
                    rotationY += deltaSeconds * 0.55f
                }
                lastFrameNanos = frameNanos
            }
        }
    }

    val surfaceBg = MaterialTheme.colorScheme.surfaceContainerLowest

    Canvas(
        modifier = modifier
            .background(surfaceBg)
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { isDragging = true },
                    onDragEnd = { isDragging = false },
                    onDragCancel = { isDragging = false },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        rotationY += dragAmount.x * 0.01f
                        rotationX = (rotationX + dragAmount.y * 0.01f)
                            .coerceIn((-PI / 2.2).toFloat(), (PI / 2.2).toFloat())
                    }
                )
            }
    ) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas

        val minDim = min(w, h)
        val cameraDistance = 3.7f
        val focalLength = minDim * 1.15f

        val cosY = cos(rotationY)
        val sinY = sin(rotationY)
        val cosX = cos(rotationX)
        val sinX = sin(rotationX)

        fun rotate(p: Vec3): Vec3 {
            val x1 = p.x * cosY - p.z * sinY
            val z1 = p.x * sinY + p.z * cosY
            val y2 = p.y * cosX - z1 * sinX
            val z2 = p.y * sinX + z1 * cosX
            return Vec3(x1, y2, z2)
        }

        val rotated = Array(model.vertices.size) { i -> rotate(model.vertices[i]) }
        val projected = Array(model.vertices.size) { i ->
            val r = rotated[i]
            val denom = max(0.5f, cameraDistance - r.z)
            val perspective = focalLength / denom
            ProjectedVertex(
                x = w * 0.5f + r.x * perspective,
                y = h * 0.5f - r.y * perspective,
                z = r.z,
                scaleFactor = cameraDistance / denom
            )
        }

        // Studio light direction (top-right-front, normalized)
        val lx = 0.43f
        val ly = 0.65f
        val lz = 0.63f

        // 1. Faces (Painter's Algorithm: back-to-front)
        if (showFaces) {
            val sortedFaces = model.faces
                .map { face ->
                    var sumZ = 0f
                    for (idx in face.indices) {
                        sumZ += rotated[idx].z
                    }
                    face to (sumZ / face.indices.size)
                }
                .sortedBy { it.second }

            val path = Path()
            for ((face, _) in sortedFaces) {
                val idxs = face.indices
                if (idxs.size < 3) continue

                val rotNormal = rotate(face.normal)
                val dot = rotNormal.x * lx + rotNormal.y * ly + rotNormal.z * lz
                val facingDot = if (rotNormal.z >= 0f) dot else -dot
                val intensity = (0.48f + 0.52f * max(0f, facingDot)).coerceIn(0.42f, 1.0f)

                val r = (FaceBaseRed * intensity / 255f).coerceIn(0f, 1f)
                val g = (FaceBaseGreen * intensity / 255f).coerceIn(0f, 1f)
                val b = (FaceBaseBlue * intensity / 255f).coerceIn(0f, 1f)
                val faceAlpha = if (rotNormal.z >= 0f) 0.80f else 0.62f
                val fillColor = Color(r, g, b, faceAlpha)

                path.reset()
                val first = projected[idxs[0]]
                path.moveTo(first.x, first.y)
                for (j in 1 until idxs.size) {
                    val pt = projected[idxs[j]]
                    path.lineTo(pt.x, pt.y)
                }
                path.close()

                drawPath(path = path, color = fillColor, style = Fill)
                drawPath(
                    path = path,
                    color = fillColor.copy(alpha = faceAlpha * 0.55f),
                    style = Stroke(width = 1.2f, join = StrokeJoin.Round)
                )
            }
        }

        // 2. Edges (depth-sorted, crisp white halo + deep navy line)
        if (showEdges && model.edges.isNotEmpty()) {
            val baseHaloWidth = (minDim * 0.022f).coerceIn(4.5f, 10f)
            val baseLineWidth = (minDim * 0.013f).coerceIn(2.8f, 6.5f)

            val sortedEdges = model.edges
                .map { edge ->
                    val avgZ = (rotated[edge.first].z + rotated[edge.second].z) * 0.5f
                    edge to avgZ
                }
                .sortedBy { it.second }

            // White halo pass for clear separation against faces
            for ((edge, _) in sortedEdges) {
                val p1 = projected[edge.first]
                val p2 = projected[edge.second]
                val depthScale = ((p1.scaleFactor + p2.scaleFactor) * 0.5f).coerceIn(0.8f, 1.25f)
                drawLine(
                    color = Color.White.copy(alpha = 0.85f),
                    start = Offset(p1.x, p1.y),
                    end = Offset(p2.x, p2.y),
                    strokeWidth = baseHaloWidth * depthScale,
                    cap = StrokeCap.Round
                )
            }

            // Deep navy edge pass
            for ((edge, _) in sortedEdges) {
                val p1 = projected[edge.first]
                val p2 = projected[edge.second]
                val depthScale = ((p1.scaleFactor + p2.scaleFactor) * 0.5f).coerceIn(0.8f, 1.25f)
                drawLine(
                    color = EdgeColor,
                    start = Offset(p1.x, p1.y),
                    end = Offset(p2.x, p2.y),
                    strokeWidth = baseLineWidth * depthScale,
                    cap = StrokeCap.Round
                )
            }
        }

        // 3. Vertices (depth-sorted 3D coral spheres with specular highlight)
        if (showVertices && model.highlightVertexIndices.isNotEmpty()) {
            val baseRadius = (minDim * 0.032f).coerceIn(6f, 15f)
            val outlineWidth = (baseRadius * 0.24f).coerceIn(2f, 4f)

            val sortedVertexIndices = model.highlightVertexIndices.sortedBy { rotated[it].z }
            for (idx in sortedVertexIndices) {
                val p = projected[idx]
                val radius = (baseRadius * p.scaleFactor).coerceIn(5.5f, 18f)
                val center = Offset(p.x, p.y)

                // White border halo
                drawCircle(
                    color = Color.White,
                    radius = radius + outlineWidth * 0.6f,
                    center = center
                )

                // Shaded 3D sphere fill
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFF8A6B),
                            VertexCoreColor,
                            VertexShadowColor
                        ),
                        center = Offset(p.x - radius * 0.28f, p.y - radius * 0.28f),
                        radius = radius * 1.45f
                    ),
                    radius = radius,
                    center = center
                )

                // Specular highlight dot
                drawCircle(
                    color = Color.White.copy(alpha = 0.85f),
                    radius = radius * 0.24f,
                    center = Offset(p.x - radius * 0.30f, p.y - radius * 0.30f)
                )
            }
        }
    }
}

private fun normalize(x: Float, y: Float, z: Float): Vec3 {
    val len = sqrt(x * x + y * y + z * z)
    return if (len > 1e-6f) Vec3(x / len, y / len, z / len) else Vec3(0f, 1f, 0f)
}

private fun buildShapeModels(): Map<String, ShapeModel3D> {
    val cube = ShapeModel3D(
        vertices = listOf(
            Vec3(-0.6f, -0.6f, -0.6f), // 0
            Vec3(0.6f, -0.6f, -0.6f),  // 1
            Vec3(0.6f, 0.6f, -0.6f),   // 2
            Vec3(-0.6f, 0.6f, -0.6f),  // 3
            Vec3(-0.6f, -0.6f, 0.6f),  // 4
            Vec3(0.6f, -0.6f, 0.6f),   // 5
            Vec3(0.6f, 0.6f, 0.6f),    // 6
            Vec3(-0.6f, 0.6f, 0.6f)    // 7
        ),
        edges = listOf(
            0 to 1, 1 to 2, 2 to 3, 3 to 0,
            4 to 5, 5 to 6, 6 to 7, 7 to 4,
            0 to 4, 1 to 5, 2 to 6, 3 to 7
        ),
        faces = listOf(
            Face3D(intArrayOf(0, 1, 2, 3), Vec3(0f, 0f, -1f)),
            Face3D(intArrayOf(4, 5, 6, 7), Vec3(0f, 0f, 1f)),
            Face3D(intArrayOf(0, 1, 5, 4), Vec3(0f, -1f, 0f)),
            Face3D(intArrayOf(2, 3, 7, 6), Vec3(0f, 1f, 0f)),
            Face3D(intArrayOf(0, 3, 7, 4), Vec3(-1f, 0f, 0f)),
            Face3D(intArrayOf(1, 2, 6, 5), Vec3(1f, 0f, 0f))
        ),
        highlightVertexIndices = (0..7).toList()
    )

    val prism = ShapeModel3D(
        vertices = listOf(
            Vec3(-0.85f, -0.45f, -0.45f), // 0
            Vec3(0.85f, -0.45f, -0.45f),  // 1
            Vec3(0.85f, 0.45f, -0.45f),   // 2
            Vec3(-0.85f, 0.45f, -0.45f),  // 3
            Vec3(-0.85f, -0.45f, 0.45f),  // 4
            Vec3(0.85f, -0.45f, 0.45f),   // 5
            Vec3(0.85f, 0.45f, 0.45f),    // 6
            Vec3(-0.85f, 0.45f, 0.45f)    // 7
        ),
        edges = listOf(
            0 to 1, 1 to 2, 2 to 3, 3 to 0,
            4 to 5, 5 to 6, 6 to 7, 7 to 4,
            0 to 4, 1 to 5, 2 to 6, 3 to 7
        ),
        faces = listOf(
            Face3D(intArrayOf(0, 1, 2, 3), Vec3(0f, 0f, -1f)),
            Face3D(intArrayOf(4, 5, 6, 7), Vec3(0f, 0f, 1f)),
            Face3D(intArrayOf(0, 1, 5, 4), Vec3(0f, -1f, 0f)),
            Face3D(intArrayOf(2, 3, 7, 6), Vec3(0f, 1f, 0f)),
            Face3D(intArrayOf(0, 3, 7, 4), Vec3(-1f, 0f, 0f)),
            Face3D(intArrayOf(1, 2, 6, 5), Vec3(1f, 0f, 0f))
        ),
        highlightVertexIndices = (0..7).toList()
    )

    val pyramid = ShapeModel3D(
        vertices = listOf(
            Vec3(-0.6f, -0.5f, -0.6f), // 0 Back Left
            Vec3(0.6f, -0.5f, -0.6f),  // 1 Back Right
            Vec3(0.6f, -0.5f, 0.6f),   // 2 Front Right
            Vec3(-0.6f, -0.5f, 0.6f),  // 3 Front Left
            Vec3(0.0f, 0.7f, 0.0f)     // 4 Apex
        ),
        edges = listOf(
            0 to 1, 1 to 2, 2 to 3, 3 to 0,
            0 to 4, 1 to 4, 2 to 4, 3 to 4
        ),
        faces = listOf(
            Face3D(intArrayOf(3, 2, 1, 0), Vec3(0f, -1f, 0f)),
            Face3D(intArrayOf(0, 1, 4), normalize(0f, 0.5f, -1f)),
            Face3D(intArrayOf(1, 2, 4), normalize(1f, 0.5f, 0f)),
            Face3D(intArrayOf(2, 3, 4), normalize(0f, 0.5f, 1f)),
            Face3D(intArrayOf(3, 0, 4), normalize(-1f, 0.5f, 0f))
        ),
        highlightVertexIndices = (0..4).toList()
    )

    val triangularPrism = ShapeModel3D(
        vertices = listOf(
            Vec3(0.0f, 0.55f, -0.6f),  // 0 Top back
            Vec3(-0.6f, -0.5f, -0.6f), // 1 Left back
            Vec3(0.6f, -0.5f, -0.6f),  // 2 Right back
            Vec3(0.0f, 0.55f, 0.6f),   // 3 Top front
            Vec3(-0.6f, -0.5f, 0.6f),  // 4 Left front
            Vec3(0.6f, -0.5f, 0.6f)    // 5 Right front
        ),
        edges = listOf(
            0 to 1, 1 to 2, 2 to 0,
            3 to 4, 4 to 5, 5 to 3,
            0 to 3, 1 to 4, 2 to 5
        ),
        faces = listOf(
            Face3D(intArrayOf(0, 2, 1), Vec3(0f, 0f, -1f)),
            Face3D(intArrayOf(3, 4, 5), Vec3(0f, 0f, 1f)),
            Face3D(intArrayOf(1, 2, 5, 4), Vec3(0f, -1f, 0f)),
            Face3D(intArrayOf(0, 1, 4, 3), normalize(-1.05f, 0.6f, 0f)),
            Face3D(intArrayOf(0, 3, 5, 2), normalize(1.05f, 0.6f, 0f))
        ),
        highlightVertexIndices = (0..5).toList()
    )

    val triangularPyramid = ShapeModel3D(
        vertices = listOf(
            Vec3(0.0f, 0.7f, 0.0f),   // 0 Apex
            Vec3(0.0f, -0.5f, -0.7f), // 1 Back
            Vec3(-0.6f, -0.5f, 0.35f),// 2 Left
            Vec3(0.6f, -0.5f, 0.35f)  // 3 Right
        ),
        edges = listOf(
            1 to 2, 2 to 3, 3 to 1,
            0 to 1, 0 to 2, 0 to 3
        ),
        faces = listOf(
            Face3D(intArrayOf(1, 3, 2), Vec3(0f, -1f, 0f)),
            Face3D(intArrayOf(0, 2, 1), normalize(-0.82f, 0.41f, -0.47f)),
            Face3D(intArrayOf(0, 3, 2), normalize(0f, 0.41f, 0.91f)),
            Face3D(intArrayOf(0, 1, 3), normalize(0.82f, 0.41f, -0.47f))
        ),
        highlightVertexIndices = (0..3).toList()
    )

    // Cylinder: 24-segment smooth circular rims, 0 vertices, 2 circular rim edges
    val cylinderSegs = 24
    val cylVerts = mutableListOf<Vec3>()
    val cylEdges = mutableListOf<Pair<Int, Int>>()
    val cylFaces = mutableListOf<Face3D>()
    val cylBottomCap = IntArray(cylinderSegs)
    val cylTopCap = IntArray(cylinderSegs)
    val cylRadius = 0.52f
    val cylHalfH = 0.62f

    for (k in 0 until cylinderSegs) {
        val a = (k * 2.0 * PI / cylinderSegs).toFloat()
        cylVerts.add(Vec3(cylRadius * cos(a), -cylHalfH, cylRadius * sin(a)))
    }
    for (k in 0 until cylinderSegs) {
        val a = (k * 2.0 * PI / cylinderSegs).toFloat()
        cylVerts.add(Vec3(cylRadius * cos(a), cylHalfH, cylRadius * sin(a)))
    }
    for (k in 0 until cylinderSegs) {
        val next = (k + 1) % cylinderSegs
        cylEdges.add(k to next)
        cylEdges.add((cylinderSegs + k) to (cylinderSegs + next))
        cylBottomCap[cylinderSegs - 1 - k] = k
        cylTopCap[k] = cylinderSegs + k

        val mid = ((k + 0.5) * 2.0 * PI / cylinderSegs).toFloat()
        cylFaces.add(
            Face3D(
                intArrayOf(k, next, cylinderSegs + next, cylinderSegs + k),
                Vec3(cos(mid), 0f, sin(mid))
            )
        )
    }
    cylFaces.add(Face3D(cylBottomCap, Vec3(0f, -1f, 0f)))
    cylFaces.add(Face3D(cylTopCap, Vec3(0f, 1f, 0f)))

    val cylinder = ShapeModel3D(
        vertices = cylVerts,
        edges = cylEdges,
        faces = cylFaces,
        highlightVertexIndices = emptyList()
    )

    // Cone: 24-segment smooth circular base, 1 vertex (apex), 1 circular rim edge
    val coneSegs = 24
    val coneVerts = mutableListOf<Vec3>()
    val coneEdges = mutableListOf<Pair<Int, Int>>()
    val coneFaces = mutableListOf<Face3D>()
    val coneBaseCap = IntArray(coneSegs)
    val coneRadius = 0.62f

    for (k in 0 until coneSegs) {
        val a = (k * 2.0 * PI / coneSegs).toFloat()
        coneVerts.add(Vec3(coneRadius * cos(a), -0.65f, coneRadius * sin(a)))
        coneEdges.add(k to ((k + 1) % coneSegs))
        coneBaseCap[coneSegs - 1 - k] = k
    }
    val apexIdx = coneSegs
    coneVerts.add(Vec3(0f, 0.68f, 0f))
    coneFaces.add(Face3D(coneBaseCap, Vec3(0f, -1f, 0f)))

    for (k in 0 until coneSegs) {
        val next = (k + 1) % coneSegs
        val mid = ((k + 0.5) * 2.0 * PI / coneSegs).toFloat()
        coneFaces.add(
            Face3D(
                intArrayOf(k, next, apexIdx),
                normalize(0.91f * cos(mid), 0.42f, 0.91f * sin(mid))
            )
        )
    }

    val cone = ShapeModel3D(
        vertices = coneVerts,
        edges = coneEdges,
        faces = coneFaces,
        highlightVertexIndices = listOf(apexIdx)
    )

    return mapOf(
        "cube" to cube,
        "prism" to prism,
        "pyramid" to pyramid,
        "triangular_prism" to triangularPrism,
        "triangular_pyramid" to triangularPyramid,
        "cylinder" to cylinder,
        "cone" to cone
    )
}
