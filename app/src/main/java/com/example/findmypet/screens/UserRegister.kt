package com.example.findmypet.screens

import androidx.compose.foundation.Canvas
import com.example.findmypet.R
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Environment
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.material3.Icon
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.text.input.PasswordVisualTransformation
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import com.example.findmypet.dataClasses.IpData
import com.example.findmypet.navigation.AppScreens
import com.example.findmypet.network.NetworkUtils.httpClient
import com.example.findmypet.network.models.ApiResponse
import io.ktor.client.call.body
import io.ktor.client.request.forms.MultiPartFormDataContent
import io.ktor.client.request.forms.append
import io.ktor.client.request.forms.formData
import io.ktor.client.request.forms.submitFormWithBinaryData
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.client.statement.readText
import io.ktor.client.statement.request
import io.ktor.http.ContentType
import io.ktor.http.Headers
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.util.InternalAPI
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.core.content.ContextCompat
import io.ktor.client.HttpClient

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserRegisterScreen(navController: NavController) {
    var nameOwner by rememberSaveable { mutableStateOf("") }
    var firstLastnameOwner by rememberSaveable { mutableStateOf("") }
    var secondLastnameOwner by rememberSaveable { mutableStateOf("") }
    var emailOwner by rememberSaveable { mutableStateOf("") }
    var addressOwner by rememberSaveable { mutableStateOf("") }
    var phoneOwner by rememberSaveable { mutableStateOf("") }
    var passwordOwner by rememberSaveable { mutableStateOf("") }
    var imageUri by rememberSaveable { mutableStateOf<Uri?>(null) }
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var isIncorrectName by rememberSaveable { mutableStateOf(false) }
    var isIncorrectLastName by rememberSaveable { mutableStateOf(false) }
    var isIncorrectEmail by rememberSaveable { mutableStateOf(false) }
    var isIncorrectPhone by rememberSaveable { mutableStateOf(false) }
    var isIncorrectPassword by rememberSaveable { mutableStateOf(false) }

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
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .clipToBounds()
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
            painter = painterResource(id = R.drawable.ic_fingerprint),
            contentDescription = "Imagen superior",
            modifier = Modifier
                .size(160.dp)
                .align(Alignment.TopEnd)
                .padding(horizontal = 16.dp, vertical = 8.dp)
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
                text = "Crear cuenta",
                color = Color.Black,
                lineHeight = 54.sp,
                fontSize = 68.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = 10.dp, bottom = 16.dp)
                    .align(Alignment.Start)
            )
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, shape = RoundedCornerShape(16.dp)) // Sombra y bordes redondeados
                    .background(Color.White, shape = RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                item {
                    Text(
                        text = "Nombre del dueño",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    TextField(
                        value = nameOwner,
                        onValueChange = { nameOwner = it },
                        placeholder = { Text("Escribe aquí...") },
                        leadingIcon = { Icon(Icons.Default.AccountBox, contentDescription = "Email Icon") },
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
                    if (isIncorrectName) {
                        Text(
                            text = "Ingrese el nombre del dueño",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Text(
                        text = "Primer apellido",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    TextField(
                        value = firstLastnameOwner,
                        onValueChange = { firstLastnameOwner = it },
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
                            .padding(bottom = 16.dp)
                    )
                    if (isIncorrectLastName) {
                        Text(
                            text = "Ingrese el primer apellido del dueño",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Text(
                        text = "Segundo apellido",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    TextField(
                        value = secondLastnameOwner,
                        onValueChange = { secondLastnameOwner = it },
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
                            .padding(bottom = 16.dp)
                    )
                    Text(
                        text = "Email",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    TextField(
                        value = emailOwner,
                        onValueChange = { emailOwner = it },
                        placeholder = { Text("Escribe aquí...") },
                        leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email Icon") },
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
                    if (isIncorrectEmail) {
                        Text(
                            text = "Ingrese el correo electrónico",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Text(
                        text = "Domicilio",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    TextField(
                        value = addressOwner,
                        onValueChange = { addressOwner = it },
                        placeholder = { Text("Escribe aquí...") },
                        leadingIcon = { Icon(Icons.Default.LocationOn, contentDescription = "Email Icon") },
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
                        text = "Número de teléfono",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    TextField(
                        value = phoneOwner,
                        onValueChange = { phoneOwner = it },
                        placeholder = { Text("Escribe aquí...") },
                        leadingIcon = { Icon(Icons.Default.Call, contentDescription = "Email Icon") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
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
                    if (isIncorrectPhone) {
                        Text(
                            text = "Ingrese el número de telefono",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Text(
                        text = "Contraseña",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    TextField(
                        value = passwordOwner,
                        onValueChange = { passwordOwner = it },
                        placeholder = { Text("Escribe aquí...") },
                        leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Lock Icon") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        colors = TextFieldDefaults.textFieldColors(
                            focusedTextColor = Color.Gray,
                            unfocusedTextColor = Color.Gray,
                            containerColor = Color(0xFFE9E8D6),
                            focusedIndicatorColor = Color(0xFFDCBA43),
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                    )
                    if (isIncorrectPassword) {
                        Text(
                            text = "Ingrese una contraseña",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Button(
                        onClick = {
                            isIncorrectName = false
                            isIncorrectLastName = false
                            isIncorrectEmail = false
                            isIncorrectPhone = false
                            isIncorrectPassword = false

                            if (nameOwner.isBlank()) {
                                isIncorrectName = true
                            }
                            if (firstLastnameOwner.isBlank()) {
                                isIncorrectLastName = true
                            }
                            if (emailOwner.isBlank()) {
                                isIncorrectEmail = true
                            }
                            if (phoneOwner.isBlank()) {
                                isIncorrectPhone = true
                            }
                            if (passwordOwner.isBlank()) {
                                isIncorrectPassword = true
                            }
                            if (!nameOwner.isBlank() && !firstLastnameOwner.isBlank() && !emailOwner.isBlank() && !phoneOwner.isBlank() && !passwordOwner.isBlank()) {
                                navController.navigate(route = AppScreens.PetRegister.route + "/$nameOwner/$firstLastnameOwner/$secondLastnameOwner/$emailOwner/$addressOwner/$phoneOwner/$passwordOwner")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        Text("SIGUIENTE", color = Color.White)
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        contentAlignment = Alignment.Center
                    ) {

                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun UserRegisterScreenPreview() {
    val navController = rememberNavController()
    UserRegisterScreen(navController)
}

/*
Text(
                        text = "Foto de perfil",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )

                    // Componente para subir imagen
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .padding(bottom = 24.dp)
                            .clickable {
                                val intent = Intent(Intent.ACTION_PICK)
                                intent.type = "image/*"
                                launcher.launch(intent)
                            }
                            .background(Color(0xFFE9E8D6))
                    ) {
                        imageUri?.let { uri ->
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
                                color = Color.LightGray,
                                fontSize = 14.sp,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    }
 */