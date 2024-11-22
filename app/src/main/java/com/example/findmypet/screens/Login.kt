package com.example.findmypet.screens

import androidx.compose.foundation.Canvas
import com.example.findmypet.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.findmypet.dataClasses.IpData
import com.example.findmypet.navigation.AppScreens
import com.example.findmypet.network.NetworkUtils.httpClient
import com.example.findmypet.network.models.ApiResponse
import com.example.findmypet.network.models.User
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var userList by remember { mutableStateOf<List<User>>(emptyList()) }
    var successResponse by remember { mutableStateOf(false) }
    var response by remember { mutableStateOf("") }
    var colorText by remember { mutableStateOf(Color.Gray) }

    val coroutineScope = rememberCoroutineScope()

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
                .offset(x = (-80).dp, y = (160).dp)
        ) {
            drawCircle(color = Color(0xFF2D2772))
        }
        Canvas(
            modifier = Modifier
                .size(280.dp)
                .align(Alignment.BottomCenter)
                .offset(x = (30).dp, y = (170).dp)
        ) {
            drawCircle(color = Color(0xFFDCBA43))
        }
        Canvas(
            modifier = Modifier
                .size(260.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 90.dp, y = (190).dp)
        ) {
            drawCircle(color = Color(0xFFA59EF8))
        }
        Image(
            painter = painterResource(id = R.drawable.ic_fingerprint),
            contentDescription = "Imagen superior",
            modifier = Modifier
                .size(140.dp)
                .align(Alignment.TopEnd)
                .padding(14.dp)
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
                text = "Bienvenido de nuevo",
                color = Color.Black,
                fontSize = 46.sp,
                lineHeight = 48.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 120.dp, bottom = 32.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, shape = RoundedCornerShape(16.dp))
                    .background(Color.White, shape = RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                Text(
                    text = "Iniciar sesión",
                    color = Color.Black,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top =  26.dp, bottom = 26.dp)
                )
                Text(
                    text = "Email",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                TextField(
                    value = email,
                    onValueChange = { email = it },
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
                Text(
                    text = "Contraseña",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                TextField(
                    value = password,
                    onValueChange = { password = it },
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
                        .padding(bottom = 24.dp)
                )
                Text(
                    text = "$response",
                    color = colorText,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Button(
                    onClick = {
                        coroutineScope.launch {
                            getUser(email, password) { success, message, color, user ->
                                if (!success) {
                                    response = message
                                    colorText = color
                                } else {
                                    user?.let {
                                        val usuarioJson = Json.encodeToString(it)
                                        navController.navigate(route = AppScreens.HomeScreen.route + "/$usuarioJson")
                                    }
                                }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Text("INGRESAR", color = Color.White)
                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Olvidé mi contraseña",
                        color = Color.Gray,
                        fontSize = 16.sp,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier.clickable { navController.navigate(route = AppScreens.ForgottenPassword.route) }
                    )
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    val navController = rememberNavController()
    LoginScreen(navController)
}

suspend fun getUser(user: String, password: String, onSuccessResponse:(Boolean, String, Color, User?) -> Unit) {
    //val url = "https://www.superheroapi.com/api.php/79c99fda9894cf4017793cdb40721cb6/search/$user"
    //@Serializable
    //data class ApiRequest(val usuario: String, val contrasena: String)
    //if (user.isBlank() && password.isBlank()) return
    val ip = IpData().ip
    if (user.isBlank()) {
        onSuccessResponse(false, "Ingrese el usuario", Color(0xFFA7A008), null)
    } else if (password.isBlank()) {
        onSuccessResponse(false, "Ingrese la contraseña", Color(0xFFA7A008), null)
    } else {
        val url = "http://$ip/api/buscar-usuario?usuario=$user&contrasena=$password"
        try {
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val response = httpClient.get(url).body<ApiResponse>()
                    /*
                    val response = httpClient.post(url) {
                        contentType(ContentType.Application.Json)
                        setBody(ApiRequest(usuario = user, contrasena = password))
                    }.body<ApiResponse>()
                     */

                    if (!response.existUser) {
                        withContext(Dispatchers.Main) {
                            onSuccessResponse(false, "Usuario o contraseña incorrecto", Color.Red, null)
                        }
                    } else {
                        withContext(Dispatchers.Main) {
                            onSuccessResponse(true, "" + response.results?.nombreUsuario, Color.Green, response.results)
                        }
                    }

                } catch (ex: Exception) {
                    withContext(Dispatchers.Main) {
                        onSuccessResponse(false, "La conexión ha fallado, intente de nuevo", Color.Blue, null)
                    }
                }
            }
        } catch (ex: Exception) {
            withContext(Dispatchers.Main) {
                onSuccessResponse(false, "La conexión ha fallado, intente de nuevo", Color.Blue, null)
            }
        }
    }
}