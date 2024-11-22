package com.example.findmypet.screens

import android.content.Context
import android.widget.Toast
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.findmypet.R
import com.example.findmypet.dataClasses.IpData
import com.example.findmypet.dataClasses.LostPetData
import com.example.findmypet.network.NetworkUtils.httpClient
import com.example.findmypet.network.models.ApiResponseMyPets
import com.example.findmypet.network.models.ApiResponsePosts
import com.example.findmypet.network.models.ApiResposePetType
import com.example.findmypet.network.models.MyPets
import com.example.findmypet.network.models.PetType
import com.example.findmypet.network.models.Post
import com.example.findmypet.network.models.User
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostsScreen(navController: NavController, user: User) {
    var showDialogCreatePost by remember { mutableStateOf(false) }
    var mascota by remember { mutableStateOf("") }
    var ubicacion by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    val context = LocalContext.current

    // Lista de datos para las tarjetas
    /*
    val petCardDataList = listOf(
        LostPetData(iconRes =  R.drawable.ic_pet, name = "ALASTOR", ubication = "Calle 1 # 2-3", race = "Golden Retriever", sex = "Macho"),
        LostPetData(iconRes = R.drawable.ic_pet, name = "CHANNEL", ubication = "Calle 2 # 3-4", race = "French Poodle", sex = "Hembra"),
        LostPetData(iconRes = R.drawable.ic_pet, name = "CANELO", ubication = "Calle 3 # 4-5", race = "Meztizo", sex = "Macho"),
        LostPetData(iconRes = R.drawable.ic_pet, name = "SOLOVINO", ubication = "Calle 4 # 5-6", race = "Husky", sex = "Macho"),
        LostPetData(iconRes = R.drawable.ic_pet, name = "CONCHAS", ubication = "Calle 5 # 6-7", race = "Chiuahua", sex = "Macho"),
        //PetCardData(R.drawable.ic_pet, "PET 6", "Calle 6 # 7-8", "Race", "Macho")
    )
    */

    var petCardDataList by remember { mutableStateOf<List<Post>>(emptyList()) }
    getPosts(context) {
        petCardDataList = it
    }

    var optionsMyPets by remember { mutableStateOf<List<MyPets>>(emptyList()) }
    var selectedText by remember { mutableStateOf<MyPets?>(null) }

    getMyPets(user.id) {
        optionsMyPets = it
    }


    if (petCardDataList.size > 0) {
        val pets = petCardDataList.map { it.pet.nombre }
        var expanded by remember { mutableStateOf(false) }

        // Estado para manejar la visibilidad del modal y la mascota seleccionada
        var selectedPet by remember { mutableStateOf<Post?>(null) }

        // Agrupar la lista en pares
        val groupedDataList = petCardDataList.chunked(2)

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Color.White)
        ) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxSize(),
                    shape = RoundedCornerShape(0.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(90.dp)
                            .background(color = Color.White),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = { showDialogCreatePost = true },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFE9E8D6),
                                    contentColor = Color.Gray
                                ),
                                elevation = ButtonDefaults.buttonElevation(
                                    defaultElevation = 4.dp
                                )
                            ) {
                                Icon(
                                    Icons.Default.AccountCircle,
                                    contentDescription = "User Icon",
                                    tint = Color.Gray,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "Crear publicación...",
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }

                // Modal para ingresar los detalles de la publicación
                if (showDialogCreatePost) {
                    Dialog(onDismissRequest = { showDialogCreatePost = false }) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = Color.White,
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text("Nueva Publicación",
                                    color = Color.Black,
                                    fontSize = 40.sp,
                                    lineHeight = 54.sp,
                                    fontWeight = FontWeight.Bold,
                                )
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = {expanded = !expanded} ) {
                                        TextField(
                                            value = selectedText?.nombre ?: "Selecciona una mascota",
                                            onValueChange = {},
                                            label = { Text("Mascota", color = Color.LightGray) },
                                            modifier = Modifier.menuAnchor(),
                                            readOnly = true,
                                            colors = TextFieldDefaults.textFieldColors(
                                                focusedTextColor = Color.Gray,
                                                unfocusedTextColor = Color.Gray,
                                                containerColor = Color(0xFFE9E8D6),
                                                focusedIndicatorColor = Color(0xFFDCBA43),
                                            ),
                                            trailingIcon = {
                                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                                            },
                                        )
                                        ExposedDropdownMenu(
                                            expanded = expanded,
                                            onDismissRequest = { expanded = false },
                                        ) {
                                            optionsMyPets.forEachIndexed { index, option ->
                                                DropdownMenuItem(
                                                    text = { Text(text = option.nombre, color = Color.LightGray) },
                                                    onClick = {
                                                        selectedText = option
                                                        expanded = false
                                                    },
                                                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                                                )
                                            }
                                        }
                                    }
                                }
                                TextField(
                                    value = ubicacion,
                                    onValueChange = { ubicacion = it },
                                    label = { Text("Ubicación", color = Color.LightGray) },
                                    singleLine = true,
                                    colors = TextFieldDefaults.textFieldColors(
                                        focusedTextColor = Color.Gray,
                                        unfocusedTextColor = Color.Gray,
                                        containerColor = Color(0xFFE9E8D6),
                                        focusedIndicatorColor = Color(0xFFDCBA43),
                                    ),
                                )
                                TextField(
                                    value = descripcion,
                                    onValueChange = { descripcion = it },
                                    label = { Text("Descripción", color = Color.LightGray) },
                                    colors = TextFieldDefaults.textFieldColors(
                                        focusedTextColor = Color.Gray,
                                        unfocusedTextColor = Color.Gray,
                                        containerColor = Color(0xFFE9E8D6),
                                        focusedIndicatorColor = Color(0xFFDCBA43),
                                    ),
                                    modifier = Modifier.height(140.dp)
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    TextButton(
                                        onClick = { showDialogCreatePost = false }
                                    ) {
                                        Text("Cancelar", color = Color(0xFF2D2772))
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Button(
                                        colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),
                                        onClick = {
                                            showDialogCreatePost = false
                                            mascota = ""
                                            ubicacion = ""
                                            descripcion = ""
                                        }) {
                                        Text("Publicar", color = Color.White)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Mostrar las tarjetas en filas de dos
            items(groupedDataList) { pair ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 20.dp, end = 20.dp, top = 20.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    pair.forEach { petData ->
                        CardViewComponent(
                            iconRes = R.drawable.ic_pet,
                            name = petData.pet.nombre,
                            ubication = petData.ubicacion,
                            race = petData.pet.race.tipo,
                            sex = petData.pet.sex.sexo
                        ) {
                            selectedPet = petData
                        }
                        Spacer(modifier = Modifier.width(20.dp))
                    }
                    // Si el par tiene un solo elemento, agrega un espacio para balancear la fila
                    if (pair.size == 1) {
                        Spacer(modifier = Modifier.width(170.dp))
                    }
                }
            }
        }

        // Mostrar el modal si hay una mascota seleccionada
        selectedPet?.let { pet ->
            PetDetailsDialog2(pet = pet) {
                selectedPet = null
            }
        }
    }
}

@Composable
fun PetDetailsDialog2(pet: Post, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = { onDismiss() }) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                modifier = Modifier.background(Color(0xFF2D2772)),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(modifier = Modifier
                    .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = "¿Me has visto?", fontSize = 35.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(18.dp))
                    Image(
                        painter = painterResource(id = R.drawable.ic_pet),
                        contentDescription = null,
                        modifier = Modifier.size(150.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = pet.pet.nombre, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = "Última ubicación: ${pet.ubicacion}", color = Color.White)
                    Text(text = "Raza: ${pet.pet.race.tipo}", color = Color.White)
                    Text(text = "Sexo: ${pet.pet.sex.sexo}", color = Color.White)
                    Spacer(modifier = Modifier.height(18.dp))
                    Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),) {
                        Text("Cerrar", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun CardViewComponent(iconRes: Int, name: String, ubication: String, race: String, sex: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(170.dp)
            .height(240.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2D2772)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(80.dp)
            )
            Text(
                text = name,
                color = Color(0xFFDCBA43),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.04.sp,
                modifier = Modifier
                    .padding(top = 8.dp, bottom = 8.dp)
                    .alpha(0.8f)
            )
            Box(
                Modifier
                    .background(Color.LightGray, shape = RoundedCornerShape(16.dp))
                    .fillMaxSize()
            ){
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(4.dp),
                ) {
                    Text(text = "Última ubicación:",
                        color = Color(0xFF2D2772),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(text = ubication,
                        color = Color(0xFF2D2772),
                        fontSize = 12.sp,
                        modifier = Modifier
                            .padding(bottom =  4.dp)
                    )
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = "Raza:",
                            color = Color(0xFF2D2772),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(text = "Sexo:",
                            color = Color(0xFF2D2772),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                        )

                    }
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(
                            text = race,
                            color = Color(0xFF2D2772),
                            fontSize = 10.sp,
                            modifier = Modifier
                                .padding(end = 2.dp)
                        )
                        Text(text = sex,
                            color = Color(0xFF2D2772),
                            fontSize = 10.sp,
                            modifier = Modifier
                                .padding(start = 2.dp)
                        )
                    }
                }
            }
        }
    }
}
/*
@Preview(showSystemUi = true)
@Composable
fun PostsScreenPreview() {
    val navController = rememberNavController()
    PostsScreen(navController = navController)
}
*/

fun getPosts(context: Context, onSuccessResponse:(List<Post>) -> Unit) {
    val ip = IpData().ip
    val url = "http://$ip/api/obtener-publicaciones"
    CoroutineScope(Dispatchers.IO).launch {
        try {
            val response = httpClient.get(url).body<ApiResponsePosts>()
            onSuccessResponse(response.results)
        } catch (ex: Exception) {
            println("Ha fallado la conexión, intente de nuevo.:    ${ex.printStackTrace()}")
            //Toast.makeText(context, "Ha fallado la conexión, intente de nuevo.", Toast.LENGTH_SHORT).show()
        }
    }
}

fun getMyPets(idUser: Int, onSuccessResponse:(List<MyPets>) -> Unit) {
    val ip = IpData().ip
    val url = "http://$ip/api/obtener-mis-mascotas?idUser=$idUser"
    CoroutineScope(Dispatchers.IO).launch {
        val response = httpClient.get(url).body<ApiResponseMyPets>()
        onSuccessResponse(response.results)
    }
}