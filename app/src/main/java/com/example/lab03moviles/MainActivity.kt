package com.example.lab03moviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab03moviles.ui.theme.Lab03movilesTheme

// ============================================================================
// MainActivity - Punto de entrada de la aplicación
// ============================================================================
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab03movilesTheme {
                // Surface actúa como contenedor raíz con el color de fondo del tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaPrincipal()
                }
            }
        }
    }
}

// ============================================================================
// FUNCIÓN PRINCIPAL - Organiza todos los elementos en un Scaffold
// ============================================================================
/**
 * Scaffold: Contenedor principal de Material Design 3.
 * Proporciona la estructura básica de la pantalla con:
 * - topBar: Barra superior de la aplicación
 * - floatingActionButton: Botón flotante de acción
 * - content: Contenido principal (padding automático)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPrincipal() {
    Scaffold(
        // TopAppBar: Barra superior con título y acciones
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Lab 03 - Compose",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                // Acciones en la barra superior (iconos a la derecha)
                actions = {
                    IconButton(onClick = { /* Acción de búsqueda */ }) {
                        Icon(Icons.Filled.Search, contentDescription = "Buscar")
                    }
                    IconButton(onClick = { /* Acción de más opciones */ }) {
                        Icon(Icons.Filled.MoreVert, contentDescription = "Más opciones")
                    }
                }
            )
        },
        // FloatingActionButton: Botón flotante en la esquina inferior derecha
        floatingActionButton = {
            DemoFloatingActionButton()
        }
    ) { paddingValues ->
        // Contenido principal dentro del Scaffold
        ContenidoPrincipal(modifier = Modifier.padding(paddingValues))
    }
}

// ============================================================================
// 1. LazyColumn - Lista desplazable con carga perezosa
// ============================================================================
/**
 * LazyColumn: Contenedor de lista vertical con carga perezosa (lazy loading).
 *
 * Características principales:
 * - Solo renderiza los elementos visibles en pantalla (eficiente en memoria)
 * - Ideal para listas largas o dinámicas
 * - Soporta items individuales y listas con items()
 * - Permite agregar headers, footers y separadores
 * - Similar a RecyclerView pero declarativo
 *
 * Atributos importantes:
 * - modifier: Modificadores de tamaño, padding, etc.
 * - contentPadding: Padding interno del contenido
 * - verticalArrangement: Espaciado entre elementos
 * - state: Estado del scroll (para control programático)
 */
@Composable
fun ContenidoPrincipal(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        // Espaciado vertical entre cada elemento de la lista
        verticalArrangement = Arrangement.spacedBy(16.dp),
        // Padding interno (arriba y abajo) para evitar que el contenido
        // quede pegado a los bordes
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        // Cada item {} es un elemento individual de la LazyColumn
        item {
            TituloSeccion("📋 Contenedores")
        }

        item {
            DemoCard()
        }

        item {
            DemoRowColumn()
        }

        item {
            TituloSeccion("🎛️ Controles de Entrada")
        }

        item {
            DemoTextField()
        }

        item {
            DemoButton()
        }

        item {
            DemoCheckbox()
        }

        item {
            DemoSwitch()
        }

        item {
            TituloSeccion("📝 Texto y Estilos")
        }

        item {
            DemoTextStyles()
        }

        item {
            TituloSeccion("🖼️ Imagen e Iconos")
        }

        item {
            DemoIcon()
        }

        item {
            DemoImage()
        }

        // Ejemplo de items() con una lista dinámica
        item {
            TituloSeccion("📃 Lista Dinámica (items)")
        }

        // items(): Renderiza una lista de datos de forma eficiente
        items(listOf("Elemento A", "Elemento B", "Elemento C", "Elemento D")) { elemento ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Filled.ChevronRight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = elemento,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

        // Espacio extra al final para que el FAB no tape contenido
        item {
            Spacer(modifier = Modifier.height(72.dp))
        }
    }
}

// ============================================================================
// Título de sección - Componente auxiliar reutilizable
// ============================================================================
@Composable
fun TituloSeccion(titulo: String) {
    Text(
        text = titulo,
        style = MaterialTheme.typography.headlineSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(vertical = 4.dp)
    )
}

// ============================================================================
// 2. Card - Tarjeta con elevación y contenido
// ============================================================================
/**
 * Card: Contenedor con forma, elevación y estilo de Material Design.
 *
 * Características principales:
 * - Superficie elevada que agrupa contenido relacionado
 * - Soporta diferentes variantes: Filled, Outlined, Elevated
 * - Esquinas redondeadas configurables con shape
 * - Puede ser clickeable (onClick)
 *
 * Atributos importantes:
 * - modifier: Tamaño, padding, etc.
 * - shape: Forma de las esquinas (RoundedCornerShape)
 * - colors: Colores del fondo y contenido (CardDefaults.cardColors)
 * - elevation: Sombra de elevación (CardDefaults.cardElevation)
 * - border: Borde opcional (BorderStroke)
 */
@Composable
fun DemoCard() {
    // Card con elevación - variante ElevatedCard
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Encabezado de la tarjeta con icono
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Filled.CreditCard,
                    contentDescription = "Tarjeta",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Card (Tarjeta)",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            // Contenido descriptivo
            Text(
                text = "Las Cards agrupan contenido relacionado en un contenedor " +
                        "con elevación. Son ideales para mostrar información resumida " +
                        "como perfiles, productos o noticias.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
            // Card anidada - variante OutlinedCard
            OutlinedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "📌 Esta es una OutlinedCard anidada dentro de la Card principal",
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

// ============================================================================
// 3. Row y Column - Contenedores de diseño lineal
// ============================================================================
/**
 * Row: Contenedor que organiza elementos en una fila horizontal.
 * Column: Contenedor que organiza elementos en una columna vertical.
 *
 * Características principales:
 * - Row alinea hijos de izquierda a derecha
 * - Column alinea hijos de arriba hacia abajo
 * - Se pueden anidar para crear layouts complejos
 *
 * Atributos importantes:
 * - modifier: Tamaño, padding, fondo, etc.
 * - horizontalArrangement (Row) / verticalArrangement (Column):
 *   Distribución del espacio (Start, Center, End, SpaceBetween, SpaceEvenly, SpaceAround)
 * - verticalAlignment (Row) / horizontalAlignment (Column):
 *   Alineación perpendicular al eje principal
 */
@Composable
fun DemoRowColumn() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Row y Column",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Row: Fila horizontal con distribución SpaceEvenly
            // Los elementos se distribuyen con el mismo espacio entre ellos
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Cada columna dentro del Row crea un bloque vertical
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Filled.Home,
                        contentDescription = "Inicio",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(28.dp)
                    )
                    Text("Inicio", style = MaterialTheme.typography.labelSmall)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Filled.Favorite,
                        contentDescription = "Favoritos",
                        tint = MaterialTheme.colorScheme.error,
                        modifier = Modifier.size(28.dp)
                    )
                    Text("Favoritos", style = MaterialTheme.typography.labelSmall)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Filled.Person,
                        contentDescription = "Perfil",
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(28.dp)
                    )
                    Text("Perfil", style = MaterialTheme.typography.labelSmall)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        Icons.Filled.Settings,
                        contentDescription = "Ajustes",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(28.dp)
                    )
                    Text("Ajustes", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

// ============================================================================
// 4. TextField - Campo de texto para entrada del usuario
// ============================================================================
/**
 * TextField / OutlinedTextField: Campo de entrada de texto.
 *
 * Características principales:
 * - Permite al usuario ingresar y editar texto
 * - Variantes: TextField (filled) y OutlinedTextField (con borde)
 * - Soporta etiquetas, placeholders, iconos (leading/trailing)
 * - Validación visual con isError
 * - Teclado configurable (keyboardOptions)
 *
 * Atributos importantes:
 * - value: Texto actual del campo
 * - onValueChange: Lambda que se ejecuta al cambiar el texto
 * - label: Etiqueta flotante del campo
 * - placeholder: Texto de ayuda cuando está vacío
 * - leadingIcon / trailingIcon: Iconos al inicio/final
 * - isError: Indica estado de error visual
 * - singleLine: Limita a una sola línea
 * - maxLines: Número máximo de líneas
 */
@Composable
fun DemoTextField() {
    // remember: Almacena estado que sobrevive a recomposiciones
    // mutableStateOf: Crea un estado observable por Compose
    var textoNombre by remember { mutableStateOf("") }
    var textoEmail by remember { mutableStateOf("") }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "TextField (Campo de Texto)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            // OutlinedTextField: Variante con borde visible
            OutlinedTextField(
                value = textoNombre,
                onValueChange = { textoNombre = it },
                label = { Text("Nombre completo") },
                placeholder = { Text("Ingresa tu nombre") },
                // leadingIcon: Icono al inicio del campo
                leadingIcon = {
                    Icon(Icons.Filled.Person, contentDescription = "Nombre")
                },
                // trailingIcon: Icono al final (ej: botón para limpiar)
                trailingIcon = {
                    if (textoNombre.isNotEmpty()) {
                        IconButton(onClick = { textoNombre = "" }) {
                            Icon(Icons.Filled.Clear, contentDescription = "Limpiar")
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            // TextField con estilo Filled (relleno)
            OutlinedTextField(
                value = textoEmail,
                onValueChange = { textoEmail = it },
                label = { Text("Correo electrónico") },
                placeholder = { Text("ejemplo@correo.com") },
                leadingIcon = {
                    Icon(Icons.Filled.Email, contentDescription = "Email")
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            // Texto informativo mostrando lo que se ha escrito
            if (textoNombre.isNotEmpty() || textoEmail.isNotEmpty()) {
                Text(
                    text = "👋 Hola, ${textoNombre.ifEmpty { "..." }}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

// ============================================================================
// 5. Button - Botón de acción
// ============================================================================
/**
 * Button: Elemento interactivo para ejecutar acciones.
 *
 * Características principales:
 * - Variantes: Button (filled), OutlinedButton, TextButton, ElevatedButton,
 *   FilledTonalButton, FloatingActionButton
 * - Cada variante tiene un nivel de énfasis diferente
 * - Soporta iconos, texto y contenido personalizado
 *
 * Atributos importantes:
 * - onClick: Lambda que se ejecuta al presionar
 * - modifier: Tamaño, padding, etc.
 * - enabled: Habilitar/deshabilitar el botón
 * - shape: Forma de las esquinas
 * - colors: Colores del fondo y texto (ButtonDefaults.buttonColors)
 * - elevation: Sombra (ButtonDefaults.buttonElevation)
 * - contentPadding: Padding interno del contenido
 */
@Composable
fun DemoButton() {
    var contadorClicks by remember { mutableIntStateOf(0) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Button (Botones)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            // Fila con botones principales
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Button: Botón principal con máximo énfasis
                Button(
                    onClick = { contadorClicks++ },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        Icons.Filled.Add,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Filled")
                }

                // OutlinedButton: Botón con borde, énfasis medio
                OutlinedButton(
                    onClick = { contadorClicks++ },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Outlined")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // ElevatedButton: Botón elevado con sombra
                ElevatedButton(
                    onClick = { contadorClicks++ },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Elevated")
                }

                // FilledTonalButton: Botón tonal, énfasis bajo
                FilledTonalButton(
                    onClick = { contadorClicks++ },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Tonal")
                }
            }

            // TextButton: Botón solo texto, mínimo énfasis
            TextButton(onClick = { contadorClicks = 0 }) {
                Icon(
                    Icons.Filled.Refresh,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Reiniciar contador")
            }

            // Contador de clicks
            Text(
                text = "Total de clicks: $contadorClicks",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

// ============================================================================
// 6. Checkbox - Casilla de verificación
// ============================================================================
/**
 * Checkbox: Control de selección tipo casilla de verificación.
 *
 * Características principales:
 * - Permite seleccionar/deseleccionar una opción
 * - Estado booleano: checked / unchecked
 * - Puede tener estado indeterminado (TriStateCheckbox)
 * - Se suele acompañar de un Text descriptivo
 *
 * Atributos importantes:
 * - checked: Estado actual (true/false)
 * - onCheckedChange: Lambda cuando cambia el estado
 * - enabled: Habilitar/deshabilitar
 * - colors: Colores personalizados (CheckboxDefaults.colors)
 */
@Composable
fun DemoCheckbox() {
    var opcion1 by remember { mutableStateOf(true) }
    var opcion2 by remember { mutableStateOf(false) }
    var opcion3 by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Checkbox (Casilla de verificación)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Cada checkbox en una fila con su etiqueta
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = opcion1,
                    onCheckedChange = { opcion1 = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = MaterialTheme.colorScheme.primary
                    )
                )
                Text(
                    text = "Aceptar términos y condiciones",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = opcion2,
                    onCheckedChange = { opcion2 = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = MaterialTheme.colorScheme.secondary
                    )
                )
                Text(
                    text = "Recibir notificaciones por email",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Checkbox(
                    checked = opcion3,
                    onCheckedChange = { opcion3 = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = MaterialTheme.colorScheme.tertiary
                    )
                )
                Text(
                    text = "Recordar mis preferencias",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(start = 4.dp)
                )
            }

            // Resumen de selección
            val seleccionados = listOf(opcion1, opcion2, opcion3).count { it }
            Text(
                text = "✅ $seleccionados de 3 opciones seleccionadas",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

// ============================================================================
// 7. Switch - Interruptor de activación
// ============================================================================
/**
 * Switch: Control tipo interruptor de encendido/apagado.
 *
 * Características principales:
 * - Ideal para activar/desactivar configuraciones
 * - Estado booleano como el Checkbox pero con estilo de interruptor
 * - Animación de deslizamiento integrada
 * - Puede incluir un ícono dentro del "thumb" (pulgar)
 *
 * Atributos importantes:
 * - checked: Estado actual (encendido/apagado)
 * - onCheckedChange: Lambda cuando cambia el estado
 * - enabled: Habilitar/deshabilitar
 * - thumbContent: Contenido dentro del indicador del switch
 * - colors: Colores personalizados (SwitchDefaults.colors)
 */
@Composable
fun DemoSwitch() {
    var modoOscuro by remember { mutableStateOf(false) }
    var notificaciones by remember { mutableStateOf(true) }
    var ubicacion by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Switch (Interruptor)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))

            // Switch con icono en el thumb
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        if (modoOscuro) Icons.Filled.DarkMode else Icons.Filled.LightMode,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Modo oscuro", style = MaterialTheme.typography.bodyLarge)
                }
                Switch(
                    checked = modoOscuro,
                    onCheckedChange = { modoOscuro = it },
                    // thumbContent: Icono dentro del indicador del switch
                    thumbContent = {
                        Icon(
                            imageVector = if (modoOscuro) Icons.Filled.Check else Icons.Filled.Close,
                            contentDescription = null,
                            modifier = Modifier.size(SwitchDefaults.IconSize)
                        )
                    }
                )
            }

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Filled.Notifications,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Notificaciones", style = MaterialTheme.typography.bodyLarge)
                }
                Switch(
                    checked = notificaciones,
                    onCheckedChange = { notificaciones = it }
                )
            }

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Filled.LocationOn,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Ubicación", style = MaterialTheme.typography.bodyLarge)
                }
                Switch(
                    checked = ubicacion,
                    onCheckedChange = { ubicacion = it }
                )
            }
        }
    }
}

// ============================================================================
// 8. Text con diferentes estilos
// ============================================================================
/**
 * Text: Componente para mostrar texto con diferentes estilos.
 *
 * Características principales:
 * - Soporta la tipografía completa de Material Design 3
 * - Estilos predefinidos: displayLarge/Medium/Small, headlineLarge/Medium/Small,
 *   titleLarge/Medium/Small, bodyLarge/Medium/Small, labelLarge/Medium/Small
 * - Personalización completa con TextStyle
 *
 * Atributos importantes:
 * - text: El contenido textual a mostrar
 * - style: Estilo tipográfico (MaterialTheme.typography.*)
 * - color: Color del texto
 * - fontSize: Tamaño de la fuente (sp)
 * - fontWeight: Peso de la fuente (Bold, SemiBold, Normal, Light, etc.)
 * - fontStyle: Estilo (Normal, Italic)
 * - fontFamily: Familia tipográfica (Serif, SansSerif, Monospace, Cursive)
 * - textAlign: Alineación del texto (Start, Center, End, Justify)
 * - textDecoration: Decoración (Underline, LineThrough)
 * - maxLines: Número máximo de líneas
 * - overflow: Comportamiento al desbordar (Ellipsis, Clip, Visible)
 * - letterSpacing: Espaciado entre letras
 * - lineHeight: Altura de línea
 */
@Composable
fun DemoTextStyles() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Text (Estilos de Texto)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            // Headline - Título grande
            Text(
                text = "Headline Medium",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )

            // Title - Título de sección
            Text(
                text = "Title Large - Título de sección",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            // Body - Texto del cuerpo normal
            Text(
                text = "Body Medium - Este es un texto de cuerpo normal, ideal para párrafos y descripciones largas en la aplicación.",
                style = MaterialTheme.typography.bodyMedium
            )

            // Texto en negrita con color personalizado
            Text(
                text = "Texto en Negrita",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.error
            )

            // Texto en itálica con serif
            Text(
                text = "Texto en Itálica con Serif",
                fontStyle = FontStyle.Italic,
                fontFamily = FontFamily.Serif,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.secondary
            )

            // Texto subrayado
            Text(
                text = "Texto Subrayado",
                textDecoration = TextDecoration.Underline,
                fontSize = 16.sp
            )

            // Texto tachado
            Text(
                text = "Texto Tachado (precio anterior: S/. 99.90)",
                textDecoration = TextDecoration.LineThrough,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Texto monoespaciado (estilo código)
            Text(
                text = "println(\"Monospace\")",
                fontFamily = FontFamily.Monospace,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .background(MaterialTheme.colorScheme.tertiaryContainer)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )

            // Label - Etiqueta pequeña
            Text(
                text = "Label Small - Texto auxiliar o pie de página",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// ============================================================================
// 9. Icon - Iconos de Material Design
// ============================================================================
/**
 * Icon: Componente para mostrar iconos vectoriales de Material Design.
 *
 * Características principales:
 * - Acceso a la biblioteca completa de Material Icons
 * - Categorías: Filled, Outlined, Rounded, TwoTone, Sharp
 * - Tamaño y color personalizables
 * - Se usa comúnmente dentro de IconButton para hacerlo interactivo
 *
 * Atributos importantes:
 * - imageVector: El icono vectorial a mostrar (Icons.Filled.*)
 * - contentDescription: Descripción para accesibilidad (puede ser null si es decorativo)
 * - modifier: Tamaño, padding, etc. (Modifier.size() para cambiar tamaño)
 * - tint: Color del icono
 */
@Composable
fun DemoIcon() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Icon (Iconos Material)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Fila de iconos con diferentes tamaños y colores
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // Iconos individuales con diferentes colores
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = "Estrella",
                        tint = Color(0xFFFFC107), // Amarillo
                        modifier = Modifier.size(36.dp)
                    )
                    Text("Star", style = MaterialTheme.typography.labelSmall)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.Favorite,
                        contentDescription = "Corazón",
                        tint = Color(0xFFE91E63), // Rosa
                        modifier = Modifier.size(36.dp)
                    )
                    Text("Favorite", style = MaterialTheme.typography.labelSmall)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.ShoppingCart,
                        contentDescription = "Carrito",
                        tint = Color(0xFF4CAF50), // Verde
                        modifier = Modifier.size(36.dp)
                    )
                    Text("Cart", style = MaterialTheme.typography.labelSmall)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.Warning,
                        contentDescription = "Advertencia",
                        tint = Color(0xFFFF9800), // Naranja
                        modifier = Modifier.size(36.dp)
                    )
                    Text("Warning", style = MaterialTheme.typography.labelSmall)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.Info,
                        contentDescription = "Información",
                        tint = Color(0xFF2196F3), // Azul
                        modifier = Modifier.size(36.dp)
                    )
                    Text("Info", style = MaterialTheme.typography.labelSmall)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // IconButton: Botón con icono interactivo
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "IconButtons: ",
                    style = MaterialTheme.typography.bodySmall
                )
                IconButton(onClick = { /* Acción compartir */ }) {
                    Icon(
                        Icons.Filled.Share,
                        contentDescription = "Compartir",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                IconButton(onClick = { /* Acción editar */ }) {
                    Icon(
                        Icons.Filled.Edit,
                        contentDescription = "Editar",
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
                IconButton(onClick = { /* Acción eliminar */ }) {
                    Icon(
                        Icons.Filled.Delete,
                        contentDescription = "Eliminar",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

// ============================================================================
// 10. Image - Componente de imagen
// ============================================================================
/**
 * Image: Componente para mostrar imágenes.
 *
 * Características principales:
 * - Muestra imágenes desde recursos (painterResource), bitmaps o vectores
 * - Escalado configurable con ContentScale
 * - Se puede recortar con clip() para formas personalizadas
 * - Para imágenes de red se suele usar librerías como Coil o Glide
 *
 * Atributos importantes:
 * - painter: Fuente de la imagen (painterResource(R.drawable.imagen))
 * - contentDescription: Descripción para accesibilidad
 * - modifier: Tamaño, forma, bordes, etc.
 * - contentScale: Escalado (Crop, Fit, FillBounds, Inside, etc.)
 * - alpha: Transparencia de la imagen (0f a 1f)
 * - alignment: Alineación dentro del contenedor
 */
@Composable
fun DemoImage() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Image (Imagen)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Imagen con forma circular usando clip()
            // Nota: Se usa el icono del launcher como imagen de ejemplo
            // En un proyecto real, usarías painterResource(R.drawable.tu_imagen)
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.tertiary
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Simulación de imagen con icono grande
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = "Foto de perfil",
                    modifier = Modifier.size(100.dp),
                    tint = Color.White
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Imagen circular con clip(CircleShape)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Imagen con esquinas redondeadas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primaryContainer,
                                MaterialTheme.colorScheme.secondaryContainer,
                                MaterialTheme.colorScheme.tertiaryContainer
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Filled.Image,
                        contentDescription = null,
                        modifier = Modifier.size(48.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "Imagen con RoundedCornerShape",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "💡 Usa painterResource(R.drawable.imagen) para cargar imágenes reales",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

// ============================================================================
// FloatingActionButton - Botón flotante de acción
// ============================================================================
/**
 * FloatingActionButton (FAB): Botón circular flotante para la acción principal.
 *
 * Características principales:
 * - Se posiciona flotando sobre el contenido (usualmente esquina inferior derecha)
 * - Representa la acción más importante de la pantalla
 * - Variantes: FAB, SmallFAB, LargeFAB, ExtendedFAB
 *
 * Atributos importantes:
 * - onClick: Lambda que se ejecuta al presionar
 * - containerColor: Color de fondo del FAB
 * - contentColor: Color del contenido (icono/texto)
 * - shape: Forma del botón
 * - elevation: Sombra del FAB
 */
@Composable
fun DemoFloatingActionButton() {
    FloatingActionButton(
        onClick = { /* Acción principal de la pantalla */ },
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        shape = CircleShape
    ) {
        Icon(
            imageVector = Icons.Filled.Add,
            contentDescription = "Agregar nuevo elemento"
        )
    }
}

// ============================================================================
// TEMA DE LA APLICACIÓN
// ============================================================================
// Nota: En un proyecto real, este tema estaría en un archivo separado
// (ui/theme/Theme.kt), pero se incluye aquí para completar el proyecto

// ============================================================================
// PREVIEW - Vista previa en Android Studio
// ============================================================================
/**
 * @Preview: Anotación que permite visualizar el composable en Android Studio
 * sin necesidad de ejecutar la app en un dispositivo o emulador.
 *
 * Parámetros opcionales:
 * - name: Nombre de la vista previa
 * - showBackground: Mostrar fondo blanco
 * - showSystemUi: Mostrar la UI del sistema (barra de estado, navegación)
 * - device: Dispositivo simulado (Devices.PIXEL_4, etc.)
 * - uiMode: Modo de UI (noche, día)
 * - widthDp / heightDp: Dimensiones personalizadas
 */
@Preview(
    name = "Lab03 - Vista Completa",
    showBackground = true,
    showSystemUi = true
)
@Composable
fun PantallaPrincipalPreview() {
    Lab03movilesTheme {
        PantallaPrincipal()
    }
}

// Preview individual de los componentes
@Preview(
    name = "Card Preview",
    showBackground = true,
    widthDp = 380
)
@Composable
fun DemoCardPreview() {
    Lab03movilesTheme {
        DemoCard()
    }
}

@Preview(
    name = "Buttons Preview",
    showBackground = true,
    widthDp = 380
)
@Composable
fun DemoButtonPreview() {
    Lab03movilesTheme {
        DemoButton()
    }
}

@Preview(
    name = "Text Styles Preview",
    showBackground = true,
    widthDp = 380
)
@Composable
fun DemoTextStylesPreview() {
    Lab03movilesTheme {
        DemoTextStyles()
    }
}
