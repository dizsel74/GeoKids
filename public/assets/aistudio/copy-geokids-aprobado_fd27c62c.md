# Copy aprobado GeoKids (3er grado)

Aplica estos textos en el código de GeoKids. En cada tabla, reemplaza "Inglés actual" por "Inglés propuesto" y "Español actual" por "Español propuesto" (en los campos En/Es o en las ramas `if (isSpanish) ... else ...`). Si la columna actual y la propuesta son iguales, no cambies nada.


## Criterios

La app hoy habla como un libro de texto: frases largas, palabras técnicas de secundaria (tetraedro, cúspide, paralelepípedo) y varias palabras de España (tobogán, cometa). La propuesta deja el vocabulario que se ve en 3er grado y suena como habla un niño de 8 o 9 años.

- **Frases cortas:** máximo 12 palabras por frase en el texto para leer.
- **Vocabulario de 3er grado:** se quedan vértices, aristas, caras, base, triángulo equilátero, isósceles y escaleno, que sí se ven en la escuela. Se van tetraedro, cúspide, ápice, paralelepípedo, simetría y polígono regular.
- **Objetos del día a día:** dado, caja de zapatos, lata, casa de campaña, papalote, resbaladilla, señal de alto.
- **Español de México coloquial:** «¡Qué padre!», «le atinaste», «te sale», «bolitas», «redondito». Sin regionalismos de España.
- **Inglés de EE. UU. para niños:** «dice» en lugar de «die», «stop sign», contracciones (it’s, you’re) y exclamaciones cortas.
- **Un solo nombre por cosa:** el mismo nombre en la pestaña, el título, el menú y los logros.
- **Mayúsculas de oración:** «Siguiente pregunta», no «Siguiente Pregunta».
- **Sin ceros a la izquierda en frases:** «1 de 4 insignias». El formato 01 / 10 se queda solo en los contadores.

## Errores e inconsistencias

Estos 12 detalles conviene corregirlos aunque no se cambie nada más.

| # | Problema | Dónde | Arreglo |
| --- | --- | --- | --- |
| 1 | “lados paralelos paralelos” (palabra repetida) | Paralelogramo, ES | “Tiene dos pares de lados paralelos” |
| 2 | “señal de Stop” | Octágono, ES | En México es “señal de alto” |
| 3 | “balón de fútbol” con forma de huevo | Óvalo, ES | En México el balón de fútbol es redondo. Usar “huevo” |
| 4 | “tobogán” y “cometa” | Prisma triangular y rombo, ES | “resbaladilla” y “papalote” |
| 5 | “Prisma rectangular / Paralelepípedo” | 3D Solid y Flashcards, ES | Solo “Prisma rectangular” |
| 6 | “Mis Logros” y “Logros” para lo mismo | Menú y diálogo | Un solo nombre: “Insignias” / “Badges” |
| 7 | “Prueba Rápida” y “Prueba” | Pestaña y título | Un solo nombre: “Reto” / “Quiz” |
| 8 | “Curious Mind” en el diálogo y “Explorer” en resultados | Logros | Un solo nombre: “Explorer” / “Explorador” |
| 9 | “Sabio de Tarjetas” y “Sabio” | Logros | Un solo nombre: “Card Master” / “Maestro de tarjetas” |
| 10 | El texto de logro ganado de Curious Mind dice cosas distintas en EN y ES | Logros | Mismo mensaje en los dos idiomas |
| 11 | “Flip” / “Girar” y “Flip over!” / “¡Voltear!” | Flashcards | Un solo verbo: “flip” / “voltear” |
| 12 | La explicación de la pregunta 4 empieza con “Correct!” pero también se muestra cuando el niño falla | Exit Ticket | Quitar “Correct!” / “¡Muy bien!” de la explicación |

Aparte, verifica el conteo de flashcards: el logro pide voltear 12, pero el código tiene 13 tarjetas.

## Navegación, menú y diálogos

| Dónde | Inglés actual | Inglés propuesto | Español actual | Español propuesto |
| --- | --- | --- | --- | --- |
| Pestaña 2 | Flat to Solid | 2D to 3D | De 2D a 3D | De 2D a 3D |
| Pestaña 3 | Flashcards | Flashcards | Tarjetas | Tarjetas |
| Pestaña 4 y título | Exit Ticket | Quiz | Prueba Rápida / Prueba | Reto |
| Botón de logros | Achievements | My badges | Mis Logros | Mis insignias |
| Menú | How does it work? | How it works | ¿Cómo funciona? | ¿Cómo se usa? |
| Menú | Reset achievements | Erase badges | Reiniciar logros | Borrar insignias |
| Confirmación | Reset achievements? | Erase all your badges? | ¿Reiniciar logros? | ¿Borrar todas tus insignias? |
| Confirmación, botón | Reset | Erase | Reiniciar | Borrar |
| Confirmación, botón | Cancel | Keep them | Cancelar | Mejor no |
| Ayuda, botón | Got it! | Got it! | ¡Entendido! | ¡Listo! |
| Logros, botón | Awesome! | Awesome! | ¡Excelente! | ¡Qué padre! |

Se quedan igual: 3D Shapes / Figuras 3D, Settings / Ajustes, Language / Idioma, Sound and vibration / Sonido y vibración, For parents and teachers / Para papás y maestros, Menu / Menú y Close / Cerrar.

## 3D Shapes

| Dónde | Inglés actual | Inglés propuesto | Español actual | Español propuesto |
| --- | --- | --- | --- | --- |
| Título de la sección | Elements | Parts | Elementos | Partes |
| Toggle | Edges (Lines) | Edges (Lines) | Aristas (Líneas) | Aristas (Bordes) |
| Toggle | Faces (Sides) | Faces (Flat sides) | Caras (Lados) | Caras (Lados planos) |
| Cubo | It has 6 faces that are identical perfect squares! It’s just like a playing die. | It has 6 faces, and they’re all the same square. Just like a dice! | ¡Tiene 6 caras que son cuadrados perfectos iguales! Es como un dado de juego. | ¡Tiene 6 caras y todas son cuadrados iguales! Como un dado. |
| Prisma rectangular | It has rectangular faces. Think of a cereal box or your favorite book! | Its faces are rectangles. Think of a cereal box or your favorite book! | Tiene caras rectangulares. ¡Piensa en una caja de cereal o en tu libro favorito! | Sus caras son rectángulos. ¡Piensa en una caja de cereal o en tu libro favorito! |
| Prisma triangular | It has 2 identical triangular bases and 3 rectangular side faces! Just like a camping tent. | It has 2 triangles and 3 rectangles. Just like a camping tent! | ¡Tiene 2 bases triangulares iguales y 3 caras laterales rectangulares! Como una tienda de campaña. | ¡Tiene 2 triángulos y 3 rectángulos! Como una casa de campaña. |
| Pirámide cuadrada | It has a square base at the bottom, and all its sides meet at a point (apex) at the top! | A square on the bottom, and its sides meet in a point on top! | ¡Tiene una base cuadrada abajo y sus lados terminan en una punta arriba (cúspide)! | ¡Un cuadrado abajo, y sus lados se juntan en una punta arriba! |
| Pirámide triangular | It has a triangular base at the bottom and 3 triangular sides! It is also known as a tetrahedron. | A triangle on the bottom and 3 triangles on the sides! | ¡Tiene una base triangular abajo y 3 caras triangulares laterales! También se llama tetraedro. | ¡Un triángulo abajo y 3 triángulos a los lados! |
| Cono | It has 1 flat circular base at the bottom and 1 curved surface that meets at a single tip (apex) at the top! Just like an ice cream cone or a party hat. | A flat circle on the bottom and a curved side that ends in a point. Like an ice cream cone or a party hat! | ¡Tiene 1 base plana circular abajo y 1 superficie curva que termina en una sola punta arriba (vértice)! Como un cono de helado o un gorro de fiesta. | Un círculo plano abajo y un lado curvo que termina en punta. ¡Como un cono de helado o un gorrito de fiesta! |
| Cilindro | It has 2 flat circular faces (bases) and 1 curved surface around it! Just like a soda can. | 2 flat circles and 1 curved side all around. Just like a soda can! | ¡Tiene 2 caras planas circulares (bases) y 1 superficie curva a su alrededor! Como una lata de refresco. | ¡2 círculos planos y 1 lado curvo alrededor! Como una lata de refresco. |
| Ayuda, título | How does it work? | How it works | ¿Cómo funciona? | ¿Cómo se usa? |
| Ayuda, girar | Spin with your finger: Drag across the screen to rotate the shape in all directions. | Spin it: Slide your finger on the shape to turn it any way you want. | Gira con tu dedo: Arrastra tu dedo por el visor para girar el cuerpo en todas direcciones. | Gíralo: Desliza tu dedo sobre la figura para voltearla como quieras. |
| Ayuda, vértices | Vertices: These are the ‘corners’ where lines meet. They glow with red spheres! | Vertices: The corners where the lines meet. They have red dots! | Vértices: Son las ‘esquinas’ donde se juntan las líneas. ¡Se iluminan con esferas rojas! | Vértices: Las esquinas donde se juntan las líneas. ¡Tienen bolitas rojas! |
| Ayuda, aristas | Edges: These are the ‘lines’ or borders connecting corners. They are thick dark navy lines! | Edges: The lines that connect the corners. They’re thick, dark blue lines! | Aristas: Son las ‘líneas’ o bordes que unen las esquinas. ¡Son líneas gruesas azul marino! | Aristas: Las líneas que unen las esquinas. ¡Son líneas gruesas azul marino! |
| Ayuda, caras | Faces: These are the flat side surfaces of the shape. They are painted blue! | Faces: The flat parts of the shape. They’re painted blue! | Caras: Son las superficies planas de los lados de la figura. ¡Están pintadas de azul! | Caras: Las partes planas de la figura. ¡Están pintadas de azul! |

Se quedan igual: los nombres de las figuras, Vertices (Corners) / Vértices (Esquinas), Pause spin / Pausar giro, Spin shape / Girar figura y Hidden / Oculto.

## Flat to Solid

| Dónde | Inglés actual | Inglés propuesto | Español actual | Español propuesto |
| --- | --- | --- | --- | --- |
| Pestaña | 2D Flat | 2D Flat | Figuras planas 2D | Planas 2D |
| Pestaña | 3D Solid | 3D Solid | Cuerpos 3D | Figuras 3D |
| Columna | 2D Flat | 2D Flat | 2D Plano | Plana 2D |
| Columna | 3D Solid | 3D Solid | 3D Sólido | Figura 3D |
| Flecha | Grows! | Turns into | ¡Crece! | Se vuelve |
| Título | How is it made? | How is it made? | ¿Cómo se forma? | ¿Cómo se hace? |
| Cuadrado → cubo | If you put 6 flat squares together like walls, you create a 3D cube! | Put 6 squares together like walls, and you get a cube! | Si juntas 6 cuadrados planos como si fueran paredes, ¡creas un cubo en 3D! | ¡Junta 6 cuadrados como si fueran paredes y te sale un cubo! |
| Rectángulo → prisma | Use flat rectangles to build a long 3D box with straight corners! | Use rectangles to build a long 3D box! | ¡Usa rectángulos planos para hacer una caja larga en 3D con esquinas rectas! | ¡Con rectángulos armas una caja larga en 3D! |
| Triángulo → prisma | Two triangular bases and rectangular sides make this prism. Like a playground slide! | 2 triangles and 3 rectangles make this prism. Like a slide at the park! | Dos bases triangulares y lados rectangulares forman un prisma. ¡Como un tobogán! | 2 triángulos y 3 rectángulos forman este prisma. ¡Como una resbaladilla! |
| Círculo → cilindro | Stretch a flat circle upwards to make a round cylinder. Just like a soda can! | Stretch a circle up, and you get a cylinder. Just like a soda can! | Estira un círculo hacia arriba y obtendrás un cilindro redondo. ¡Como una lata de refresco! | Estira un círculo hacia arriba y te sale un cilindro. ¡Como una lata de refresco! |
| Nombre 3D | Rectangular prism | Rectangular prism | Prisma rectangular / Paralelepípedo | Prisma rectangular |
| Categoría | Triangles (3-sides) | Triangles (3 sides) | Triángulos (3 lados) | Triángulos (3 lados) |
| Categoría | Quadrilaterals (4-sides) | Quadrilaterals (4 sides) | Cuadriláteros (4 lados) | Cuadriláteros (4 lados) |
| Categoría | Higher Regular Polygons | More sides | Polígonos Regulares Superiores | Con más lados |
| Categoría | Curved Shapes | Round shapes | Figuras curvas | Figuras redondas |
| Equilátero | It has three exactly equal sides! It’s a regular polygon with perfect symmetry. | All 3 sides are the same length! | ¡Tiene tres lados exactamente iguales! Es un polígono regular de simetría perfecta. | ¡Sus 3 lados miden lo mismo! |
| Isósceles | It has two equal sides and one different side! Like the shape of a pizza slice. | 2 sides are the same and 1 is different. Like a slice of pizza! | ¡Tiene dos lados iguales y uno diferente! Como la forma de una rebanada de pizza. | 2 lados son iguales y 1 es diferente. ¡Como una rebanada de pizza! |
| Escaleno | It has three completely different sides! None of them measure the same. | All 3 sides are different. None of them match! | ¡Tiene sus tres lados completamente diferentes! Ninguno mide lo mismo. | Sus 3 lados son diferentes. ¡Ninguno mide igual! |
| Cuadrado | It has four equal sides and four perfect 90-degree right angles! | 4 equal sides and 4 square corners! | ¡Tiene cuatro lados iguales y cuatro ángulos rectos perfectos de 90 grados! | ¡4 lados iguales y 4 esquinas rectas, como la de una hoja! |
| Rectángulo | Four sides parallel two-by-two, opposite sides are equal with straight corners. | 2 long sides, 2 short sides and 4 square corners. Like a door! | Cuatro lados paralelos dos a dos, opuestos de la misma medida con esquinas rectas. | 2 lados largos, 2 cortos y 4 esquinas rectas. ¡Como una puerta! |
| Rombo | It has four equal sides but tilted corners, just like a flying kite! | 4 equal sides, but it leans over. Like a kite! | ¡Tiene cuatro lados iguales pero esquinas inclinadas, como una cometa voladora! | 4 lados iguales, pero está inclinado. ¡Como un papalote! |
| Trapecio | It has only one pair of parallel sides. It resembles the shape of a skirt! | A short top, a long bottom and slanted sides. Like a skirt! | Tiene solamente un par de lados paralelos. ¡Se parece a la forma de una falda! | Corto arriba, largo abajo y con lados inclinados. ¡Como una falda! |
| Paralelogramo | It has two pairs of parallel sides. It is like a tilted rectangle. | It’s like a rectangle that’s leaning over! | Tiene dos pares de lados paralelos paralelos. Es como un rectángulo inclinado. | ¡Es como un rectángulo que se ladeó! |
| Pentágono | A regular polygon with 5 equal sides! It has the iconic shape of a small house. | 5 equal sides. It looks like a little house! | ¡Un polígono regular de 5 lados iguales! Tiene la forma icónica de una casita. | 5 lados iguales. ¡Parece una casita! |
| Hexágono | A regular polygon with 6 equal sides! It is the shape of a honeycomb cell. | 6 equal sides. Bees build their honeycomb with this shape! | ¡Un polígono regular de 6 lados iguales! Es la forma de un panal de abejas. | 6 lados iguales. ¡Las abejas hacen su panal con esta forma! |
| Octágono | A regular polygon with 8 equal sides! It is the shape of a street Stop sign. | 8 equal sides. It’s the shape of a stop sign! | ¡Un polígono regular de 8 lados iguales! Es la forma de una señal de Stop en la calle. | 8 lados iguales. ¡Es la forma de la señal de alto! |
| Círculo | Perfectly round! All of its points are at the same distance from the center. | Perfectly round! Every point is the same distance from the middle. | ¡Perfectamente redondo! Todos sus puntos están a la misma distancia del centro. | ¡Bien redondito! Todos sus puntos están igual de lejos del centro. |
| Nombre | Oval / Ellipse | Oval | Óvalo / Elipse | Óvalo |
| Óvalo | It’s like a stretched circle! It has the shape of an egg or a football. | It’s like a stretched circle. It’s shaped like an egg! | ¡Es como un círculo estirado! Tiene la forma de un huevo o de un balón de fútbol. | Es como un círculo estirado. ¡Tiene forma de huevo! |

Se quedan igual: los nombres de las figuras 2D y Listen to name / Escuchar nombre.

## Flashcards

Las respuestas pasan a una frase completa (“It’s a cube!” / “¡Es un cubo!”), que es como contesta un niño en voz alta.

| Dónde | Inglés actual | Inglés propuesto | Español actual | Español propuesto |
| --- | --- | --- | --- | --- |
| Botón | Back | Back | Anterior | Atrás |
| Pista y lector de pantalla | Flip over! / Flip | Tap to flip! | ¡Voltear! / Girar | ¡Toca para voltear! |
| Cubo, pregunta | 3D shape with 6 equal square faces. It’s like a playing die! | A 3D shape with 6 square faces. It looks like a dice! | Figura 3D con 6 caras cuadradas iguales. ¡Es como un dado! | Figura 3D con 6 caras cuadradas. ¡Parece un dado! |
| Cubo, respuesta | The Cube | It’s a cube! | El Cubo | ¡Es un cubo! |
| Prisma rect., pregunta | 3D shape with 8 vertices (corners) and 6 rectangular faces. It’s like a shoebox! | A 3D shape with 8 corners and 6 rectangle faces. It’s like a shoebox! | Figura 3D con 8 vértices (esquinas) y 6 caras rectangulares. ¡Es como una caja de zapatos! | Figura 3D con 8 esquinas y 6 caras rectangulares. ¡Es como una caja de zapatos! |
| Prisma rect., respuesta | The Rectangular Prism | It’s a rectangular prism! | El Prisma Rectangular / Paralelepípedo | ¡Es un prisma rectangular! |
| Pirámide cuadrada, pregunta | It has a flat square base at the bottom, and all its sides meet at a single point at the top. | A square on the bottom, and its sides meet in a point on top. | Tiene una base cuadrada plana abajo y sus lados terminan en una sola punta arriba. | Un cuadrado abajo, y sus lados se juntan en una punta arriba. |
| Pirámide cuadrada, respuesta | The Square-based pyramid | It’s a square pyramid! | La Pirámide de base cuadrada | ¡Es una pirámide de base cuadrada! |
| Cilindro, pregunta | Round solid with two equal circular bases that can roll. Just like a can of juice! | A round 3D shape with a circle on each end. It can roll, like a can of juice! | Cuerpo redondo con dos bases circulares iguales y que puede rodar. ¡Como una lata de jugo! | Figura 3D redonda con un círculo en cada lado. ¡Puede rodar, como una lata de jugo! |
| Cilindro, respuesta | The Cylinder | It’s a cylinder! | El Cilindro | ¡Es un cilindro! |
| Aristas, pregunta | What do we call the lines formed when two faces of a 3D solid meet? | What do we call the lines where 2 faces of a 3D shape meet? | ¿Cómo se llaman las líneas formadas cuando dos caras de un cuerpo 3D se juntan? | ¿Cómo se llaman las líneas donde se juntan 2 caras de una figura 3D? |
| Aristas, respuesta | The Edges | They’re edges! | Las Aristas | ¡Son las aristas! |
| Equilátero, pregunta | A 3-sided polygon that has all of its sides and angles equal. | A triangle with all 3 sides the same. | Polígono de 3 lados que tiene todos sus lados y ángulos iguales. | Triángulo con sus 3 lados iguales. |
| Equilátero, respuesta | The Equilateral Triangle | It’s an equilateral triangle! | El Triángulo Equilátero | ¡Es un triángulo equilátero! |
| Isósceles, pregunta | A triangle that has exactly two equal sides and one different side. | A triangle with 2 sides the same and 1 different. | Triángulo que tiene exactamente dos lados iguales y uno diferente. | Triángulo con 2 lados iguales y 1 diferente. |
| Isósceles, respuesta | The Isosceles Triangle | It’s an isosceles triangle! | El Triángulo Isósceles | ¡Es un triángulo isósceles! |
| Escaleno, pregunta | A triangle with three sides of completely different lengths. | A triangle where every side is a different length. | Triángulo con tres lados de diferentes medidas. | Triángulo con sus 3 lados de diferente medida. |
| Escaleno, respuesta | The Scalene Triangle | It’s a scalene triangle! | El Triángulo Escaleno | ¡Es un triángulo escaleno! |
| Rombo, pregunta | A quadrilateral with 4 equal sides, but its angles are not right angles. It looks like a diamond! | A shape with 4 equal sides that leans over. It looks like a diamond! | Cuadrilátero con 4 lados iguales, pero sus ángulos no son rectos. ¡Parece un diamante! | Figura con 4 lados iguales que está inclinada. ¡Parece un diamante! |
| Rombo, respuesta | The Rhombus | It’s a rhombus! | El Rombo | ¡Es un rombo! |
| Trapecio, pregunta | A quadrilateral with exactly one pair of parallel sides. | A 4-sided shape with a short top and a long bottom. | Cuadrilátero con un solo par de lados paralelos. | Figura de 4 lados, corta arriba y larga abajo. |
| Trapecio, respuesta | The Trapezoid | It’s a trapezoid! | El Trapecio | ¡Es un trapecio! |
| Pentágono, pregunta | A regular polygon with exactly 5 equal sides and 5 equal angles. | A shape with 5 equal sides. It looks like a little house! | Polígono regular con exactamente 5 lados y 5 ángulos iguales. | Figura con 5 lados iguales. ¡Parece una casita! |
| Pentágono, respuesta | The Pentagon | It’s a pentagon! | El Pentágono | ¡Es un pentágono! |
| Prisma triangular, pregunta | A 3D solid with 2 identical triangular bases and 3 rectangular side faces. Just like a camping tent! | A 3D shape with 2 triangles and 3 rectangles. Like a camping tent! | Cuerpo 3D con 2 bases triangulares iguales y 3 caras laterales rectangulares. ¡Como una tienda de campaña! | Figura 3D con 2 triángulos y 3 rectángulos. ¡Como una casa de campaña! |
| Prisma triangular, respuesta | The Triangular Prism | It’s a triangular prism! | El Prisma Triangular | ¡Es un prisma triangular! |
| Pirámide triangular, pregunta | A 3D solid with 4 triangular faces in total, 4 vertices, and 6 edges. Also known as a tetrahedron! | A 3D shape made of 4 triangles. It has 4 corners and 6 edges. | Cuerpo 3D con 4 caras triangulares en total, 4 vértices y 6 aristas. ¡También se le llama tetraedro! | Figura 3D hecha de 4 triángulos. Tiene 4 esquinas y 6 aristas. |
| Pirámide triangular, respuesta | The Triangular Pyramid | It’s a triangular pyramid! | La Pirámide de base triangular | ¡Es una pirámide de base triangular! |

Se quedan igual: QUESTION / PREGUNTA, ANSWER / RESPUESTA y Next / Siguiente.

## Exit Ticket

La retroalimentación al fallar empieza con “¡Casi!” para que no se sienta como regaño, y las explicaciones ya no dicen “¡Correcto!” porque también se muestran cuando el niño se equivoca.

| Dónde | Inglés actual | Inglés propuesto | Español actual | Español propuesto |
| --- | --- | --- | --- | --- |
| Acierto | Excellent! | You got it! | ¡Excelente! | ¡Le atinaste! |
| Error | Tip: | Almost! Look: | Recuerda: | ¡Casi! Mira: |
| Botón | Check Answer | Check | Comprobar Respuesta | Revisar |
| Botón | Next Question | Next question | Siguiente Pregunta | Siguiente pregunta |
| Botón | View Results | See my score | Ver Resultados | Ver mi resultado |
| Resultado, título | Great job! | Great job! | ¡Gran trabajo! | ¡Muy bien! |
| Resultado 10 | You are a geometry expert! Excellent! | 10 out of 10! You’re a shape pro! | ¡Eres un pro de la geometría! ¡Te sacaste un diez! | ¡Te sacaste un diez! ¡Eres un pro de las figuras! |
| Resultado 8 a 9 | Almost perfect! Keep going, you’re doing great! | So close to perfect! Great work! | ¡Casi perfecto! ¡Vas con todo, súper bien! | ¡Casi perfecto! ¡Vas súper bien! |
| Resultado medio | Well done! You’ve learned a lot today! | Nice job! You learned a lot today! | ¡Súper bien hecho! ¡Aprendiste un montón hoy! | ¡Bien hecho! ¡Hoy aprendiste un montón! |
| Resultado bajo | Keep practicing! With practice you will be the best! | Keep practicing! You’ll get it next time! | ¡Sigue practicando! ¡A la próxima te sale de diez! | ¡Sigue practicando! ¡A la próxima te sale! |
| Insignias, título | Your Session Badges | Badges you earned | Tus Insignias de la Sesión | Insignias que ganaste |
| Botón | Try Again | Play again | Volver a Intentar | Jugar otra vez |
| P2, pregunta | Which flat shape (2D) is stretched to make a cylinder? | Which flat shape makes a cylinder when you stretch it up? | ¿Cuál es la figura plana (2D) que se estira para formar un cilindro? | ¿Qué figura plana forma un cilindro si la estiras hacia arriba? |
| P2, explicación | A flat circle gains volume to become a round cylinder! | Stretch a circle up, and you get a cylinder! | ¡Un círculo plano al tomar volumen se convierte en cilindro redondo! | ¡Si estiras un círculo hacia arriba, se vuelve un cilindro! |
| P3, pregunta | How many faces (flat surfaces) does a rectangular prism have? | How many faces (flat sides) does a rectangular prism have? | ¿Cuántas caras (superficies planas) tiene un prisma rectangular? | ¿Cuántas caras (lados planos) tiene un prisma rectangular? |
| P3, explicación | It has 6 faces, just like a shoe box or a long cube! | It has 6 faces, just like a shoebox! | ¡Tiene 6 caras, igual que una caja de zapatos o un cubo largo! | ¡Tiene 6 caras, como una caja de zapatos! |
| P4, pregunta | If you join 1 square base at the bottom and 4 triangular faces on the sides, what shape do you build? | A square on the bottom and 4 triangles on the sides. What shape is it? | Si juntas 1 base cuadrada abajo y 4 caras triangulares en los lados, ¿qué figura construyes? | Un cuadrado abajo y 4 triángulos a los lados. ¿Qué figura es? |
| P4, explicación | Correct! It forms a square-based pyramid that points up at the top. | It’s a square pyramid, with a point on top! | ¡Muy bien! Se forma una pirámide de base cuadrada que termina en punta arriba. | ¡Es una pirámide de base cuadrada, con punta arriba! |
| P5, pregunta | What is an edge in a 3D geometric solid? | What is an edge on a 3D shape? | ¿Qué es una arista en un cuerpo geométrico? | ¿Qué es una arista en una figura 3D? |
| P5, opciones | One of the flat surfaces / The corner where points meet / The line where two faces meet | One of the flat parts / A corner / The line where 2 faces meet | Una de las superficies planas / La esquina donde se juntan los puntos / La línea donde se unen dos caras | Una de las partes planas / Una esquina / La línea donde se juntan 2 caras |
| P5, explicación | An edge is the border line where two faces connect! | An edge is the line where 2 faces meet! | ¡Una arista es la línea de borde donde se conectan dos caras! | ¡Una arista es la línea donde se juntan 2 caras! |
| P6, pregunta | How many faces does a triangular prism have in total? | How many faces does a triangular prism have? | ¿Cuántas caras tiene un prisma triangular en total? | ¿Cuántas caras tiene un prisma triangular? |
| P6, explicación | It has 5 faces in total (2 triangular bases and 3 rectangular side faces)! | It has 5 faces: 2 triangles and 3 rectangles! | ¡Tiene 5 caras en total (2 bases triangulares y 3 caras rectangulares a los lados)! | ¡Tiene 5 caras: 2 triángulos y 3 rectángulos! |
| P7, pregunta | How many vertices does a triangular pyramid (tetrahedron) have? | How many vertices (corners) does a triangular pyramid have? | ¿Cuántos vértices tiene una pirámide de base triangular (tetraedro)? | ¿Cuántos vértices (esquinas) tiene una pirámide de base triangular? |
| P7, explicación | It has 4 vertices in total (3 at the triangular base and 1 at the top apex)! | It has 4: 3 on the bottom and 1 on top! | ¡Tiene 4 vértices en total (3 en la base triangular y 1 arriba en la punta)! | ¡Tiene 4: 3 abajo y 1 en la punta! |
| P8, pregunta | What is a triangle with exactly two equal sides and one different side called? | What do we call a triangle with 2 equal sides? | ¿Cómo se le llama a un triángulo con exactamente dos lados iguales y uno diferente? | ¿Cómo se llama el triángulo que tiene 2 lados iguales? |
| P8, explicación | A triangle with two equal sides is an isosceles triangle! | A triangle with 2 equal sides is isosceles! | ¡Un triángulo con dos lados iguales es un triángulo isósceles! | ¡El triángulo con 2 lados iguales es el isósceles! |
| P9, pregunta | What is a regular polygon with exactly 5 equal sides called? | What do we call a shape with 5 equal sides? | ¿Cómo se le llama al polígono regular que tiene exactamente 5 lados iguales? | ¿Cómo se llama la figura que tiene 5 lados iguales? |
| P9, explicación | A 5-sided polygon is called a pentagon! | A shape with 5 sides is a pentagon! | ¡Un polígono de 5 lados se llama pentágono! | ¡La figura de 5 lados es el pentágono! |
| P10, pregunta | Which quadrilateral has 4 equal sides but its interior angles are not right angles (diamond shape)? | Which shape has 4 equal sides but leans over, like a diamond? | ¿Cuál cuadrilátero tiene 4 lados iguales pero sus ángulos interiores no son rectos (diamante)? | ¿Qué figura tiene 4 lados iguales pero está inclinada, como un diamante? |
| P10, explicación | It’s the rhombus! It has equal sides, like a diamond. | It’s a rhombus! All its sides are the same, like a diamond. | ¡Es el rombo! Tiene todos sus lados de la misma medida, como un diamante. | ¡Es el rombo! Todos sus lados miden lo mismo, como un diamante. |

Se quedan igual: Question N / Pregunta N, la pregunta 1 con su explicación y las opciones de respuesta (excepto la pregunta 5).

## Logros e insignias

Cada insignia lleva el mismo nombre en el diálogo y en la pantalla de resultados. El texto de bloqueada dice qué hacer; el de ganada, qué logró el niño.

| Dónde | Inglés actual | Inglés propuesto | Español actual | Español propuesto |
| --- | --- | --- | --- | --- |
| Diálogo, título | Achievements | My badges | Logros | Mis insignias |
| Progreso | You have 01 of 04 badges! | You have 1 of 4 badges! | ¡Llevas 01 de 04 insignias! | ¡Llevas 1 de 4 insignias! |
| Insignia 1, nombre | Curious Mind / Explorer | Explorer | Mente Curiosa / Explorador | Explorador |
| Insignia 1, bloqueada | Explore all shapes in the 3D Explorer. | Look at every 3D shape. | Explora todas las figuras en el Explorador 3D. | Mira todas las figuras 3D. |
| Insignia 1, ganada | You have closely inspected all shapes! | You checked out every shape! | ¡Has observado de cerca todas las caras y vértices! | ¡Ya viste todas las figuras! |
| Insignia 2, nombre | Card Wise | Card Master | Sabio de Tarjetas / Sabio | Maestro de tarjetas |
| Insignia 2, bloqueada | Flip 12 flashcards to study. | Flip all 12 cards. | Voltea 12 tarjetas en Tarjetas Pregunta. | Voltea las 12 tarjetas. |
| Insignia 2, ganada | You read and learned all the secret questions! | You flipped every card! | ¡Leíste y aprendiste todas las preguntas secretas! | ¡Volteaste todas las tarjetas! |
| Insignia 3, nombre | Super Star | Super Star | Súper Estrella / Estrella | Súper estrella |
| Insignia 3, bloqueada | Score 8 out of 10 or more in the Exit Ticket. | Get 8 or more right in the Quiz. | Saca 8 de 10 o más en la Prueba Rápida. | Saca 8 o más en el Reto. |
| Insignia 3, ganada | You demonstrated great geometric knowledge! | You really know your shapes! | ¡Demostraste un gran conocimiento geométrico! | ¡Sí que sabes de figuras! |
| Insignia 4, nombre | Geometry Wizard / Wizard | Shape Wizard | Mago Geométrico / Mago | Mago de las figuras |
| Insignia 4, bloqueada | Get a perfect score of 10 out of 10 in the Exit Ticket. | Get all 10 right in the Quiz. | Puntuación perfecta de 10 de 10 en la Prueba Rápida. | Saca 10 de 10 en el Reto. |
| Insignia 4, ganada | You are an expert with perfect spatial vision! | 10 out of 10! You’re a shape wizard! | ¡Eres un experto total con visión espacial perfecta! | ¡10 de 10! ¡Eres un mago de las figuras! |

En la pantalla de resultados, “Maestro de tarjetas” y “Mago de las figuras” ocupan 2 líneas bajo el círculo de 60 px. Si prefieres una sola línea ahí, usa “Maestro” y “Mago” solo en esa pantalla.
