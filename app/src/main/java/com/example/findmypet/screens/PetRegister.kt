package com.example.findmypet.screens

import androidx.compose.foundation.Canvas
import com.example.findmypet.R
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.widget.Toast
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.autofill.AutofillType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import com.example.findmypet.dataClasses.CatSex
import com.example.findmypet.dataClasses.IpData
import com.example.findmypet.network.NetworkUtils.httpClient
import com.example.findmypet.network.models.ApiResponse
import com.example.findmypet.network.models.ApiResponseNewUser
import com.example.findmypet.network.models.ApiResponsePetRace
import com.example.findmypet.network.models.ApiResposePetType
import com.example.findmypet.network.models.PetRace
import com.example.findmypet.network.models.PetType
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetRegisterScreen(navController: NavController, nameOwner: String, firstLastnameOwner: String, secondLastnameOwner: String, emailOwner: String, addressOwner: String, phoneOwner: String, passwordOwner: String) {
    var petName by remember { mutableStateOf("") }
    var petAge by remember { mutableStateOf("") }
    var petColor by remember { mutableStateOf("") }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    val coroutineScope = rememberCoroutineScope()

    val sexOptions = listOf(
        CatSex(1, "Macho"),
        CatSex(2, "Hembra")
    )
    var petSex by remember { mutableStateOf(sexOptions[0]) }

    var disabledPetRace by remember { mutableStateOf(false) }
    var optionsPetRace by remember { mutableStateOf<List<PetRace>>(emptyList()) }

    var disabledPetType by remember { mutableStateOf(false) }
    var optionsPetType by remember { mutableStateOf<List<PetType>>(emptyList()) }
    getPetType() {
        optionsPetType = it
        disabledPetType = true
    }
    var expandedPetType by remember { mutableStateOf(false) }
    var selectedOptionType by remember { mutableStateOf<PetType?>(null) }
    var expandedPetRace by remember { mutableStateOf(false) }
    var selectedOptionRace by remember { mutableStateOf<PetRace?>(null) }
    var idRace by remember { mutableStateOf(0) }

    var isIncorrectNamePet by rememberSaveable { mutableStateOf(false) }
    var isIncorrectAge by rememberSaveable { mutableStateOf(false) }
    var isIncorrectType by rememberSaveable { mutableStateOf(false) }
    var isIncorrectRace by rememberSaveable { mutableStateOf(false) }
    val context = LocalContext.current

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
                .padding(horizontal = 16.dp, vertical = 16.dp)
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
                fontSize = 68.sp,
                lineHeight = 54.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = 10.dp, bottom = 16.dp)
                    .align(Alignment.Start)
            )
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(8.dp, shape = RoundedCornerShape(16.dp))
                    .background(Color.White, shape = RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                item {
                    Text(
                        text = "Nombre de la mascota",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    TextField(
                        value = petName,
                        onValueChange = { petName = it },
                        placeholder = { Text("Ej: Alastor") },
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
                    if (isIncorrectNamePet) {
                        Text(
                            text = "Ingrese el nombre de la mascota",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Text(
                        text = "Tipo de mascota",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    ExposedDropdownMenuBox(expanded = expandedPetType, onExpandedChange = {expandedPetType = !expandedPetType} ) {
                        TextField(
                            enabled = disabledPetType,
                            value = selectedOptionType?.tipo ?: "Selecciona una opción",
                            onValueChange = {},
                            label = { Text("Mascota", color = Color.LightGray) },
                            modifier = Modifier.menuAnchor().fillMaxWidth(),
                            readOnly = true,
                            colors = TextFieldDefaults.textFieldColors(
                                focusedTextColor = Color.Gray,
                                unfocusedTextColor = Color.Gray,
                                containerColor = Color(0xFFE9E8D6),
                                focusedIndicatorColor = Color(0xFFDCBA43),
                            ),
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPetType)
                            },
                        )
                        ExposedDropdownMenu(
                            expanded = expandedPetType,
                            onDismissRequest = { expandedPetType = false },
                        ) {
                            optionsPetType.forEachIndexed { index, option ->
                                DropdownMenuItem(
                                    text = { Text(text = option.tipo, color = Color.LightGray) },
                                    onClick = {
                                        selectedOptionType = option
                                        expandedPetType = false
                                        getPetRace(option.id) {
                                            optionsPetRace = it
                                        }
                                    },
                                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                                )
                            }
                        }
                    }
                    if (isIncorrectType) {
                        Text(
                            text = "Seleccione el tipo de mascota",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Text(
                        text = "Raza",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    ExposedDropdownMenuBox(expanded = expandedPetRace, onExpandedChange = {expandedPetRace = !expandedPetRace} ) {
                        TextField(
                            enabled = disabledPetRace,
                            value = selectedOptionRace?.tipo ?: "Selecciona una opción",
                            onValueChange = {},
                            label = { Text("Mascota", color = Color.LightGray) },
                            modifier = Modifier.menuAnchor().fillMaxWidth(),
                            readOnly = true,
                            colors = TextFieldDefaults.textFieldColors(
                                focusedTextColor = Color.Gray,
                                unfocusedTextColor = Color.Gray,
                                containerColor = Color(0xFFE9E8D6),
                                focusedIndicatorColor = Color(0xFFDCBA43),
                            ),
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPetRace)
                            },
                        )
                        ExposedDropdownMenu(
                            expanded = expandedPetRace,
                            onDismissRequest = { expandedPetRace = false },
                        ) {
                            optionsPetRace.forEachIndexed { index, option ->
                                DropdownMenuItem(
                                    text = { Text(text = option.tipo, color = Color.LightGray) },
                                    onClick = {
                                        selectedOptionRace = option
                                        expandedPetRace = false
                                        getPetRace(option.id) {

                                        }
                                    },
                                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                                )
                            }
                        }
                    }
                    if (isIncorrectRace) {
                        Text(
                            text = "Ingrese la raza de la mascota",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Text(
                        text = "Edad (meses)",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    TextField(
                        value = petAge,
                        onValueChange = { petAge = it },
                        placeholder = { Text("Ej: 24") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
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
                    if (isIncorrectAge) {
                        Text(
                            text = "Ingrese la edad de la mascota",
                            color = Color.Red,
                            fontSize = 16.sp,
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                    }
                    Text(
                        text = "Color",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    TextField(
                        value = petColor,
                        onValueChange = { petColor = it },
                        placeholder = { Text("Ej: Dorado") },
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
                                Text(text = sexo.sexo, color = Color.Gray)
                            }
                        }
                    }
                    Button(
                        onClick = {
                            isIncorrectNamePet = false
                            isIncorrectAge = false
                            isIncorrectType = false
                            isIncorrectRace = false
                            if (petName.isBlank()) {
                                isIncorrectNamePet = true
                            }
                            if (petAge.isBlank()) {
                                isIncorrectAge = true
                            }
                            if (selectedOptionType == null) {
                                isIncorrectType = true
                            }
                            if (selectedOptionRace == null) {
                                isIncorrectRace = true
                            }
                            if (!petName.isBlank() && !petAge.isBlank() && selectedOptionType != null && selectedOptionRace != null) {
                                coroutineScope.launch {
                                    selectedOptionRace?.let { race ->
                                        idRace = race.id
                                    }
                                    createUser(nameOwner, firstLastnameOwner, secondLastnameOwner, emailOwner, addressOwner, phoneOwner, passwordOwner, petName, idRace, petAge.toInt(), petColor, petSex.id) { success, message ->
                                        if (success) {
                                            Toast.makeText(context, "$message", Toast.LENGTH_SHORT).show()
                                            navController.navigate(route = AppScreens.Login.route)
                                            println(message)
                                        } else {
                                            Toast.makeText(context, "$message", Toast.LENGTH_SHORT).show()
                                            println(message)
                                        }
                                    }
                                }
                            }
                        },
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
}

@Preview(showSystemUi = true)
@Composable
fun PetRegisterScreenPreview() {
    val navController = rememberNavController()
    val nameOwner = ""
    val firstLastnameOwner = ""
    val secondLastnameOwner = ""
    val emailOwner = ""
    val addressOwner = ""
    val phoneOwner = ""
    val passwordOwner = ""
    PetRegisterScreen(navController, nameOwner, firstLastnameOwner, secondLastnameOwner, emailOwner, addressOwner, phoneOwner, passwordOwner)
}

suspend fun createUser(nameOwner: String, firstLastnameOwner: String, secondLastnameOwner: String, emailOwner: String, addressOwner: String, phoneOwner: String, passwordOwner: String, petName: String, petRace: Int, petAge: Int, petColor: String, petSex: Int, onSuccessResponse:(Boolean, String) -> Unit) {
    println("nameOwner: $nameOwner")
    println("firstLastnameOwner: $firstLastnameOwner")
    println("secondLastnameOwner: $secondLastnameOwner")
    println("emailOwner: $emailOwner")
    println("addressOwner: $addressOwner")
    println("phoneOwner: $phoneOwner")
    println("passwordOwner: $passwordOwner")
    println("petName: $petName")
    println("petRace: $petRace")
    println("petAge: $petAge")
    println("petColor: $petColor")
    println("petSex: $petSex")
    val ip = IpData().ip
    val url = "http://$ip/api/crear-usuario?nameOwner=$nameOwner&lastName=$firstLastnameOwner&secondLastName=$secondLastnameOwner&emailOwner=$emailOwner&addressOwner=$addressOwner&phoneOwner=$phoneOwner&passwordOwner=$passwordOwner&petName=$petName&petAge=$petAge&petColor=$petColor&petRace=$petRace&petSex=$petSex"
    println(url)
    CoroutineScope(Dispatchers.IO).launch {
        val response = httpClient.get(url).body<ApiResponseNewUser>()
        if (response.accion) {
            withContext(Dispatchers.Main) {
                onSuccessResponse(response.accion, "Se creó el usuario con éxito")
            }
        } else {
            withContext(Dispatchers.Main) {
                onSuccessResponse(response.accion, "No se ha podido crear el usuario, intente de nuevo")
            }
        }
    }
}

fun getPetType(onSuccessResponse:(List<PetType>) -> Unit) {
    val ip = IpData().ip
    val url = "http://$ip/api/obtener-tipo-mascotas"
    CoroutineScope(Dispatchers.IO).launch {
        val response = httpClient.get(url).body<ApiResposePetType>()
        println(response.results)
        onSuccessResponse(response.results)
    }
}

fun getPetRace(tipoMascota:Int, onSuccessResponse:(List<PetRace>) -> Unit) {
    val ip = IpData().ip
    val url = "http://$ip/api/obtener-razas?idTipo=$tipoMascota"
    CoroutineScope(Dispatchers.IO).launch {
        val response = httpClient.get(url).body<ApiResponsePetRace>()
        onSuccessResponse(response.results)
    }
}

/*
Text(
                        text = "Foto de la mascota",
                        color = Color.Gray,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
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
                            Text(
                                text = "Selecciona una imagen",
                                color = Color.LightGray,
                                fontSize = 14.sp,
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    }
 */