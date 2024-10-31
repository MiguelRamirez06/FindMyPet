package com.example.findmypet.screens

import androidx.compose.foundation.Canvas
import com.example.findmypet.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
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
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.findmypet.navigation.AppScreens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgottenPasswordScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .clipToBounds()
    ) {
        Canvas(
            modifier = Modifier
                .size(900.dp)
                .align(Alignment.TopCenter)
                .offset(y = (-500).dp)
        ) {
            drawCircle(color = Color(0xFFA59EF8))
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Olvidé mi contraseña",
                color = Color.Black,
                fontSize = 46.sp,
                lineHeight = 48.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 70.dp, bottom = 32.dp)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, shape = RoundedCornerShape(16.dp)) // Sombra y bordes redondeados
                    .background(Color.White, shape = RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                Text(
                    text = "Cambiar contraseña",
                    color = Color.Black,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top =  26.dp, bottom = 26.dp)
                )
                Text(
                    text = "Email registrado",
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
                    text = "Número de teléfono",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                TextField(
                    value = phone,
                    onValueChange = { phone = it },
                    placeholder = { Text("Escribe aquí...") },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Phone Icon") },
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
                Text(
                    text = "Nueva contraseña",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                TextField(
                    value = newPassword,
                    onValueChange = { newPassword = it },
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
                Button(
                    onClick = { /* Acción para cambiar la contraseña */ },
                    colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Text("Cambiar contraseña", color = Color.White)
                }
            }
        }
        Image(
            painter = painterResource(id = R.drawable.ic_logo),
            contentDescription = "Imagen inferior",
            modifier = Modifier
                .size(120.dp)
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .clickable { navController.navigate(route = AppScreens.MainScreen.route) }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun ForgottenPasswordScreenPreview() {
    val navController = rememberNavController()
    ForgottenPasswordScreen(navController)
}