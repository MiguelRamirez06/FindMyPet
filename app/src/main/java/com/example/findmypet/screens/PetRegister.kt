package com.example.findmypet.screens

import androidx.compose.foundation.Canvas
import com.example.findmypet.R
import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.rememberAsyncImagePainter
import com.example.findmypet.navigation.AppScreens
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetRegisterScreen(navController: NavController) {
    var imageUri by remember { mutableStateOf<Uri?>(null) }

    // Launcher para abrir la galería de imágenes
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.data?.let { uri ->
                imageUri = uri
            }
        }
    }

    var expanded by remember { mutableStateOf(false) } // Estado para expandir/contraer el menú
    var selectedOption by remember { mutableStateOf("Selecciona una opción") } // Opción seleccionada

    var expandedRaza by remember { mutableStateOf(false) } // Estado para expandir/contraer el menú
    var selectedOptionRaza by remember { mutableStateOf("Selecciona") } // Opción seleccionada

    // Lista de opciones
    val tipoMascota = listOf("Gato", "Perro")

    val sexo = listOf("Macho", "Hembra")

    val razaMascota = listOf("Chihuahua", "Pitbull","Bulldog")
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Canvas(
            modifier = Modifier
                .size(250.dp)
                .align(Alignment.BottomStart)
                .offset(x = (-80).dp, y = (120).dp)
        ) {
            drawCircle(color = Color(0xFF2D2772))
        }
        Canvas(
            modifier = Modifier
                .size(280.dp)
                .align(Alignment.BottomCenter)
                .offset(x = (30).dp, y = (130).dp)
        ) {
            drawCircle(color = Color(0xFFDCBA43))
        }
        Canvas(
            modifier = Modifier
                .size(260.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 90.dp, y = (150).dp)
        ) {
            drawCircle(color = Color(0xFFA59EF8))
        }
        Image(
            painter = painterResource(id = R.drawable.fingerprint),
            contentDescription = "Imagen superior",
            modifier = Modifier
                .size(150.dp)
                .align(Alignment.TopCenter)
                .padding(start = 64.dp, top = 10.dp)
                .rotate(-10f)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Crear",
                color = Color.Black,
                fontSize = 50.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 10.dp,).align(Alignment.Start)
            )
            Text(
                text = "cuenta",
                color = Color.Black,
                fontSize = 50.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 0.dp, bottom = 0.dp).align(Alignment.Start)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, shape = RoundedCornerShape(16.dp)) // Sombra y bordes redondeados
                    .background(Color.White, shape = RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                Text(
                    text = "Nombre de la mascota",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                TextField(
                    value = "",
                    onValueChange = { /* Actualizar el estado */ },
                    placeholder = { Text("Escribe aquí...") },
                    leadingIcon = { Icon(Icons.Default.AccountCircle, contentDescription = "Email Icon") },
                    singleLine = true,
                    colors = TextFieldDefaults.textFieldColors(
                        focusedTextColor = Color.Gray,
                        unfocusedTextColor = Color.Gray,
                        containerColor = Color(0xFFE9E8D6),
                        focusedIndicatorColor = Color(0xFFDCBA43),
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp)
                )
                Text(
                    text = "Mascota",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                // Campo que muestra la opción seleccionada
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    TextField(
                        readOnly = true,
                        value = selectedOption,
                        onValueChange = { },
                        label = { Text("Perro") },
                        leadingIcon = { Icon(Icons.Default.Home, contentDescription = "Lock Icon") },
                       /* trailingIcon = {
                            Icon(
                                if (expanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                                contentDescription = null
                            )
                        },*/
                        colors = TextFieldDefaults.textFieldColors(
                            focusedTextColor = Color.Gray,
                            unfocusedTextColor = Color.Gray,
                            containerColor = Color(0xFFE9E8D6),
                            focusedIndicatorColor = Color(0xFFDCBA43),
                        ),

                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expanded = !expanded }
                    )

                    // Menú desplegable
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        tipoMascota.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    selectedOption = option // Actualiza la opción seleccionada
                                    expanded = false // Cierra el menú
                                }
                            )
                        }
                    }
                }
                Text(
                    text = "Raza",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                // Campo que muestra la opción seleccionada
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    TextField(
                        readOnly = true,
                        value = selectedOption,
                        onValueChange = { },
                        leadingIcon = { Icon(Icons.Default.Add, contentDescription = "Lock Icon") },
                        /* trailingIcon = {
                             Icon(
                                 if (expanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                                 contentDescription = null
                             )
                         },*/
                        colors = TextFieldDefaults.textFieldColors(
                            focusedTextColor = Color.Gray,
                            unfocusedTextColor = Color.Gray,
                            containerColor = Color(0xFFE9E8D6),
                            focusedIndicatorColor = Color(0xFFDCBA43),
                        ),

                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expanded = !expanded }
                    )

                    // Menú desplegable
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        razaMascota.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    selectedOption = option // Actualiza la opción seleccionada
                                    expanded = false // Cierra el menú
                                }
                            )
                        }
                    }
                }
                Text(
                    text = "Edad",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                TextField(
                    value = "",
                    onValueChange = { /* Actualizar el estado */ },
                    placeholder = { Text("Escribe aquí...") },
                    leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = "Email Icon") },
                    singleLine = true,
                    colors = TextFieldDefaults.textFieldColors(
                        focusedTextColor = Color.Gray,
                        unfocusedTextColor = Color.Gray,
                        containerColor = Color(0xFFE9E8D6),
                        focusedIndicatorColor = Color(0xFFDCBA43),
                    ),

                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )
                Text(
                    text = "Color",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                TextField(
                    value = "",
                    onValueChange = { /* Actualizar el estado */ },
                    placeholder = { Text("Escribe aquí...") },
                    leadingIcon = { Icon(Icons.Default.Info, contentDescription = "Email Icon") },
                    singleLine = true,
                    colors = TextFieldDefaults.textFieldColors(
                        focusedTextColor = Color.Gray,
                        unfocusedTextColor = Color.Gray,
                        containerColor = Color(0xFFE9E8D6),
                        focusedIndicatorColor = Color(0xFFDCBA43),
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )
                Text(
                    text = "Sexo",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                // Campo que muestra la opción seleccionada
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    TextField(
                        readOnly = true,
                        value = selectedOption,
                        onValueChange = { },
                       // leadingIcon = { Icon(Icons.Default.Home, contentDescription = "Lock Icon") },
                        /* trailingIcon = {
                             Icon(
                                 if (expanded) Icons.Default.ArrowDropUp else Icons.Default.ArrowDropDown,
                                 contentDescription = null
                             )
                         },*/
                        colors = TextFieldDefaults.textFieldColors(
                            focusedTextColor = Color.Gray,
                            unfocusedTextColor = Color.Gray,
                            containerColor = Color(0xFFE9E8D6),
                            focusedIndicatorColor = Color(0xFFDCBA43),
                        ),

                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expanded = !expanded }
                    )

                    // Menú desplegable
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        sexo.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    selectedOption = option // Actualiza la opción seleccionada
                                    expanded = false // Cierra el menú
                                }
                            )
                        }
                    }
                }

                Text(
                    text = "Foto de la mascota",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )

                // Componente para subir imagen
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .padding(bottom = 30.dp)
                        .clickable {
                            val intent = Intent(Intent.ACTION_PICK)
                            intent.type = "image/*"
                            launcher.launch(intent)
                        }
                        .background(Color.LightGray) // Opcional para mostrar fondo gris
                ) {
                    imageUri?.let { uri ->
                        // Si hay imagen seleccionada, la muestra
                        Image(
                            painter = rememberAsyncImagePainter(uri),
                            contentDescription = "Imagen seleccionada",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } ?: run {
                        // Texto placeholder
                        Text(
                            text = "Selecciona una imagen",
                            color = Color.DarkGray,
                            fontSize = 14.sp,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    }
                }
                Button(
                    onClick = { /* Acción para cambiar la contraseña */ },
                    colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    Text("CREAR CUENTA", color = Color.White)
                }

            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun PetRegisterScreenPreview() {
    val navController = rememberNavController()
    PetRegisterScreen(navController)
}
