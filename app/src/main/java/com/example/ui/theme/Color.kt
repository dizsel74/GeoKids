package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// GeoKids v2 - Paleta Cohete (azul + amarillo)
// Todas las combinaciones de texto pasan WCAG 2.1 AA (4.5:1).
// Contrastes medidos: blanco sobre GeoBlue 5.8:1, GeoNavy sobre GeoYellow 9.99:1,
// GeoBlue sobre GeoCard 5.12:1, GeoNavyMuted sobre GeoSurface 6.21:1.

// ---------- Texto ----------
val GeoNavy = Color(0xFF162B4E)           // Texto principal y estructura
val GeoNavyMuted = Color(0xFF4B5E7A)      // Texto secundario

// ---------- Superficies ----------
val GeoSurface = Color(0xFFFFF8E0)        // Fondo de pantalla (crema)
val GeoCard = Color(0xFFFFF1B8)           // Cajas de información y tarjetas suaves
val GeoBorder = Color(0xFFFFE27A)         // Bordes decorativos (NO para cosas tocables)
val GeoSurfaceWhite = Color(0xFFFFFFFF)   // Tarjetas blancas

// ---------- Acciones ----------
val GeoBlue = Color(0xFF0062CC)           // Botones con texto blanco, texto e íconos de acción, progreso
val GeoBlueBright = Color(0xFF0A84FF)     // Solo superficies grandes o texto de 24 sp+ (3.65:1 con blanco)
val GeoYellow = Color(0xFFFFD60A)         // Pestaña activa, contadores, estrellas, logros. Siempre con texto GeoNavy
val GeoOutline = Color(0xFF64748B)        // Borde de todo lo tocable (opciones, selector, tarjetas)

// ---------- Estados ----------
val GeoRedStrong = Color(0xFFC8003C)      // Texto rojo pequeño y estado de error
val GeoGreenStrong = Color(0xFF047857)    // Texto verde pequeño y estado correcto
val GeoPink = Color(0xFFE0004A)           // Acento opcional (4.92:1 con blanco)
val GeoOrangeDecor = Color(0xFFFF9500)    // Solo decoración, nunca texto ni fondo de botón con texto blanco
val GeoOrangeSoft = Color(0xFFFFF1E0)     // Tinte cálido suave
