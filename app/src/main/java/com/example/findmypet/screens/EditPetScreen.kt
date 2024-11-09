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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.rememberAsyncImagePainter
import com.example.findmypet.R
import com.example.findmypet.navigation.AppScreens

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditPet(navController: NavController) {
    val sexOptions = listOf("Macho", "Hembra")
    var petSex by remember { mutableStateOf(sexOptions[0]) }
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
        /*Image(
            painter = painterResource(id = R.drawable.ic_fingerprint),
            contentDescription = "Fingerprint",
            modifier = Modifier
                .size(140.dp)
                .align(Alignment.BottomStart)
                .padding(10.dp)
                .rotate(-30f)
        )
        Image(
            painter = painterResource(id = R.drawable.ic_fingerprint),
            contentDescription = "Fingerprint",
            modifier = Modifier
                .size(140.dp)
                .align(Alignment.BottomEnd)
                .padding(10.dp)
                .rotate(-30f)
        )*/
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
                                painter = painterResource(R.drawable.ic_pet),
                                contentDescription = "Pet Icon",
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .clip(CircleShape)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Nombre de la mascota",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = "",
                        onValueChange = {  },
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
                        text = "Color",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = "",
                        onValueChange = {  },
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
                        text = "Sexo",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Row(verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.padding(bottom = 16.dp)) {
                        sexOptions.forEach { sexo ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .clickable { petSex = sexo }
                            ) {
                                RadioButton(
                                    selected = (sexo == petSex),
                                    onClick = { petSex = sexo },
                                    colors = RadioButtonDefaults.colors(
                                        selectedColor = Color(0xFFDCBA43)
                                    )
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = sexo, color = Color.Gray)
                            }
                        }
                    }
                    Text(
                        text = "Edad (meses)",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = "",
                        onValueChange = {  },
                        placeholder = { Text("Escribe aquí...") },
                        leadingIcon = { Icon(Icons.Default.Phone, contentDescription = "Email Icon") },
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
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Raza",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = "",
                        onValueChange = {  },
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
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Mascota",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextField(
                        value = "",
                        onValueChange = {  },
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

@Preview(showSystemUi = true)
@Composable
fun EditPetPreview() {
    val navController = rememberNavController()
    EditPet(navController = navController)
}