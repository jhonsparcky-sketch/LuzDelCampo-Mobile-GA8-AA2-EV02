package com.luzdelcampo.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luzdelcampo.app.ui.theme.LuzDelcampoTheme

// Colores de la app
val ColorFondo = Color(0xFFFFF3C4)
val ColorVerde = Color(0xFF3B5E2B)
val ColorTarjeta = Color(0xFFF5E6A3)
val ColorBoton = Color(0xFF4B7A2B)
val ColorTexto = Color(0xFF2D4A1E)

// Modelo de datos
data class Producto(
    val nombre: String,
    val precio: String,
    val imagen: Int
)


// Lista de productos de la finca
val productos = listOf(
    Producto("Huevos de Gallina", "$8.500 / docena", R.drawable.huevos),
    Producto("Leche Fresca", "$3.200 / litro", R.drawable.leche),
    Producto("Pollo de Campo", "$18.000 / kg", R.drawable.pollo),
    Producto("Maíz Criollo", "$2.500 / kg", R.drawable.maiz),
    Producto("Queso Campesino", "$12.000 / 500g", R.drawable.queso),
    Producto("Miel de Abeja", "$15.000 / 250g", R.drawable.miel)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LuzDelcampoTheme {
                var pantallaActual by remember { mutableStateOf("login") }
                var mensajeCarrito by remember { mutableStateOf("") }

                when (pantallaActual) {
                    "login" -> PantallaLogin(
                        onLoginExitoso = { pantallaActual = "catalogo" }
                    )
                    "catalogo" -> PantallaCatalogo(
                        onAgregar = { producto ->
                            mensajeCarrito = "${producto.nombre} agregado al carrito"
                        },
                        mensaje = mensajeCarrito,
                        onCerrarSesion = { pantallaActual = "login" }
                    )
                }
            }
        }
    }
}

// PANTALLA DE LOGIN
@Composable
fun PantallaLogin(onLoginExitoso: () -> Unit) {
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ColorFondo),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
        ) {
            // Logo y nombre
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo Luz del Campo",
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Luz del Campo",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = ColorVerde,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Productos de la finca",
                fontSize = 14.sp,
                color = ColorTexto
            )
            Spacer(modifier = Modifier.height(32.dp))

            // Tarjeta de login
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = ColorTarjeta)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = "Inicio de sesión",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = ColorTexto,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = usuario,
                        onValueChange = { usuario = it; error = false },
                        label = { Text("Usuario") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = contrasena,
                        onValueChange = { contrasena = it; error = false },
                        label = { Text("Contraseña") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    if (error) {
                        Text(
                            text = "⚠️ Usuario o contraseña incorrectos",
                            color = Color.Red,
                            fontSize = 13.sp,
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            if (usuario == "luz" && contrasena == "1234") {
                                onLoginExitoso()
                            } else {
                                error = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ColorBoton)
                    ) {
                        Text(
                            text = "Ingresar",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

// PANTALLA DE CATÁLOGO
@Composable
fun PantallaCatalogo(
    onAgregar: (Producto) -> Unit,
    mensaje: String,
    onCerrarSesion: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ColorFondo)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(ColorVerde)
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.logo),
                            contentDescription = "Logo",
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(8.dp))
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Luz del Campo",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                    Text(
                        text = "Productos de la finca",
                        fontSize = 12.sp,
                        color = Color.White
                    )
                }
                TextButton(onClick = onCerrarSesion) {
                    Text(text = "Salir", color = Color.White)
                }
            }
        }

        // Mensaje carrito
        if (mensaje.isNotEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF4CAF50))
                    .padding(8.dp)
            ) {
                Text(
                    text = "✅ $mensaje",
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontSize = 13.sp
                )
            }
        }

        // Título
        Text(
            text = "Productos destacados",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = ColorTexto,
            modifier = Modifier.padding(16.dp)
        )

        // Lista de productos
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(productos) { producto ->
                TarjetaProducto(producto = producto, onAgregar = onAgregar)
            }
        }
    }
}

// TARJETA DE PRODUCTO
@Composable
fun TarjetaProducto(producto: Producto, onAgregar: (Producto) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = ColorTarjeta),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = producto.imagen),
                    contentDescription = producto.nombre,
                    modifier = Modifier.size(60.dp).clip(RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = producto.nombre,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = ColorTexto
                    )
                    Text(
                        text = producto.precio,
                        fontSize = 14.sp,
                        color = ColorVerde,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            Button(
                onClick = { onAgregar(producto) },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = ColorBoton)
            ) {
                Text(text = "Agregar", color = Color.White, fontSize = 13.sp)
            }
        }
    }
}