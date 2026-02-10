package com.example.gitanicosclub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gitanicosclub.ui.theme.GitanicosClubTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GitanicosClubTheme {
                GitanicosClubApp()
            }
        }
    }
}

@Composable
fun GitanicosClubApp() {
    var currentScreen by remember { mutableStateOf("cliente") }

    when (currentScreen) {
        "cliente" -> CrearCuentaScreen(
            onNavigateToManager = { currentScreen = "manager" }
        )
        "manager" -> IniciarSesionScreen(
            onNavigateToCliente = { currentScreen = "cliente" }
        )
    }
}

@Composable
fun CrearCuentaScreen(onNavigateToManager: () -> Unit) {
    var showPopup by remember { mutableStateOf(false) }
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header con línea azul
            Header(
                subtitle = "Todo un restaurante al alcance de tu mano."
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Logo y formulario centrados
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Logo del plato con texto
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(120.dp)
                ) {
                    // AQUÍ INSERTAR IMAGEN: Logo del plato con cubiertos
                    Image(
                        painter = painterResource(id = R.drawable.ic_plate_cutlery),
                        contentDescription = "Logo plato",
                        modifier = Modifier.size(120.dp)
                    )
                    // Fin de inserción de imagen

                    Text(
                        text = "Crear Cuenta",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))

                // Formulario
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 50.dp)
                ) {
                    // Campo Usuario
                    Text(
                        text = "Usuario",
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 5.dp)
                    )

                    OutlinedTextField(
                        value = usuario,
                        onValueChange = { usuario = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(8.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Campo Contraseña
                    Text(
                        text = "Contraseña",
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 5.dp)
                    )

                    OutlinedTextField(
                        value = contrasena,
                        onValueChange = { contrasena = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(8.dp),
                        visualTransformation = PasswordVisualTransformation()
                    )
                }
            }
        }

        // Logo inferior derecha con popup
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(15.dp)
        ) {
            // Popup
            if (showPopup) {
                Box(
                    modifier = Modifier
                        .offset(x = (-10).dp, y = (-90).dp)
                        .background(
                            color = Color.White,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .padding(10.dp)
                ) {
                    Text(
                        text = "¿Cambiar a\nmodo\nmanager?",
                        color = Color(0xFF0066FF),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Logo clickeable
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .clickable {
                        if (!showPopup) {
                            showPopup = true
                        } else {
                            onNavigateToManager()
                            showPopup = false
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                // AQUÍ INSERTAR IMAGEN: Logo RG
                Image(
                    painter = painterResource(id = R.drawable.ic_logo_rg),
                    contentDescription = "Logo Manager",
                    modifier = Modifier
                        .size(60.dp)
                        .padding(10.dp)
                )
                // Fin de inserción de imagen
            }
        }
    }
}

@Composable
fun IniciarSesionScreen(onNavigateToCliente: () -> Unit) {
    var showPopup by remember { mutableStateOf(false) }
    var usuario by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header con línea azul
            Header(
                subtitle = "Toda una CADENA de restaurantes al alcance de tu mano."
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Logo y formulario centrados
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Logo del plato con texto
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(120.dp)
                ) {
                    // AQUÍ INSERTAR IMAGEN: Logo del plato con cubiertos
                    Image(
                        painter = painterResource(id = R.drawable.ic_plate_cutlery),
                        contentDescription = "Logo plato",
                        modifier = Modifier.size(120.dp)
                    )
                    // Fin de inserción de imagen

                    Text(
                        text = "Iniciar Sesión",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))

                // Formulario
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 50.dp)
                ) {
                    // Campo Usuario
                    Text(
                        text = "Usuario",
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 5.dp)
                    )

                    OutlinedTextField(
                        value = usuario,
                        onValueChange = { usuario = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(8.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Campo Correo Electrónico
                    Text(
                        text = "Correo Electrónico",
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 5.dp)
                    )

                    OutlinedTextField(
                        value = correo,
                        onValueChange = { correo = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(8.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Campo Contraseña
                    Text(
                        text = "Contraseña",
                        color = Color.White,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 5.dp)
                    )

                    OutlinedTextField(
                        value = contrasena,
                        onValueChange = { contrasena = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = Color.Transparent,
                            unfocusedBorderColor = Color.Transparent
                        ),
                        shape = RoundedCornerShape(8.dp),
                        visualTransformation = PasswordVisualTransformation()
                    )
                }
            }
        }

        // Logo inferior derecha con popup
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(15.dp)
        ) {
            // Popup
            if (showPopup) {
                Box(
                    modifier = Modifier
                        .offset(x = (-10).dp, y = (-100).dp)
                        .background(
                            color = Color.White,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .padding(10.dp)
                ) {
                    Text(
                        text = "No soy\nmanager,\ndevuelveme al\nmodo cliente.",
                        color = Color(0xFF0066FF),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Logo clickeable
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Color.White)
                    .clickable {
                        if (!showPopup) {
                            showPopup = true
                        } else {
                            onNavigateToCliente()
                            showPopup = false
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                // AQUÍ INSERTAR IMAGEN: Logo RG
                Image(
                    painter = painterResource(id = R.drawable.ic_logo_rg),
                    contentDescription = "Logo Cliente",
                    modifier = Modifier
                        .size(60.dp)
                        .padding(10.dp)
                )
                // Fin de inserción de imagen
            }
        }
    }
}

@Composable
fun Header(subtitle: String) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        // Línea azul superior
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(3.dp)
                .background(Color(0xFF0066FF))
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Título
        Text(
            text = "Te damos la bienvenida a",
            color = Color.White,
            fontSize = 22.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Text(
            text = "Gitanicos Club",
            color = Color.White,
            fontSize = 22.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Línea blanca
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(2.dp)
                .background(Color.White)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Subtítulo en cursiva
        Text(
            text = subtitle,
            color = Color.White,
            fontSize = 14.sp,
            fontStyle = FontStyle.Italic,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
    }
}