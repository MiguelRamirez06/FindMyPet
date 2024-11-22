package com.example.findmypet.screens

import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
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
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.rememberAsyncImagePainter
import com.example.findmypet.R
import com.example.findmypet.navigation.AppScreens
import com.example.findmypet.network.models.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfile(navController: NavController, user: User) {
    var nameOwner by rememberSaveable { mutableStateOf(user?.data_person?.nombre) }
    var firstLastnameOwner by rememberSaveable { mutableStateOf(user?.data_person?.primerApellido) }
    var secondLastnameOwner by rememberSaveable { mutableStateOf(user?.data_person?.segundoApellido) }
    var emailOwner by rememberSaveable { mutableStateOf(user?.data_person?.correo) }
    var addressOwner by rememberSaveable { mutableStateOf(user?.data_person?.domicilio) }
    var phoneOwner by rememberSaveable { mutableStateOf(user?.data_person?.telefono) }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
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
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(8.dp, shape = RoundedCornerShape(16.dp))
                .background(Color.White, shape = RoundedCornerShape(16.dp))
        ) {
            Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Cerrar",
                tint = Color.Gray,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .size(24.dp)
                    .clickable { navController.navigate(route = AppScreens.HomeScreen.route) }
            )
            LazyColumn(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                item {
                    Box(modifier = Modifier
                        .width(170.dp)
                        .height(170.dp)
                        .padding(bottom = 14.dp)
                        .clickable {
                            val intent = Intent(Intent.ACTION_PICK)
                            intent.type = "image/*"
                            launcher.launch(intent)
                        }
                        .background(Color.White)
                    ) {
                        imageUri?.let { uri ->
                            Image(
                                painter = rememberAsyncImagePainter(uri),
                                contentDescription = "Selected Image",
                                modifier = Modifier
                                    .fillMaxSize()
                                    .clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        } ?: run {
                            Image(
                                painter = painterResource(R.drawable.ic_user),
                                contentDescription = "user",
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .clip(CircleShape)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Nombres",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = nameOwner ?: "",
                        onValueChange = { nameOwner = it },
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
                        text = "Primer apellido",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = firstLastnameOwner ?: "",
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
                    Text(
                        text = "Segundo apellido",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = secondLastnameOwner ?: "",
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
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = emailOwner ?: "",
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
                    Text(
                        text = "Domicilio",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    TextField(
                        value = addressOwner ?: "",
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
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = phoneOwner ?: "",
                        onValueChange = { phoneOwner = it },
                        placeholder = { Text("Escribe aquí...") },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Email Icon") },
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
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_logo),
                            contentDescription = "Logo",
                            modifier = Modifier
                                .size(70.dp)
                                //.align(Alignment.BottomEnd)
                                .padding(bottom = 16.dp)
                                .clickable { /* Acción para navegar */ },
                        )

                        Button(
                            colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),
                            onClick = { /* Acción del botón derecho */ },
                        ) {
                            Text("Guardar", color = Color.White, modifier = Modifier.padding(6.dp))
                        }
                    }
                }
            }
        }
    }
}

/*
@Preview(showSystemUi = true)
@Composable
fun EditProfileScreenPreview() {
    val navController = rememberNavController()
    EditProfile(navController = navController, null)
}

 */