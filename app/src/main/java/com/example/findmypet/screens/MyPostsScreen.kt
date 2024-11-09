package com.example.findmypet.screens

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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.findmypet.R
import com.example.findmypet.dataClasses.LostPetData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyPostsScreen(navController: NavController) {
    // Lista de datos para las tarjetas
    val petCardDataList = listOf(
        LostPetData(R.drawable.ic_pet, "ALASTOR", "Calle 1 # 2-3", "Golden Retriever", "Macho"),
        LostPetData(R.drawable.ic_pet, "CHANNEL", "Calle 2 # 3-4", "French Poodle", "Hembra"),
        LostPetData(R.drawable.ic_pet, "CANELO", "Calle 3 # 4-5", "Meztizo", "Macho"),
        LostPetData(R.drawable.ic_pet, "SOLOVINO", "Calle 4 # 5-6", "Husky", "Macho"),
        LostPetData(R.drawable.ic_pet, "CONCHAS", "Calle 5 # 6-7", "Chiuahua", "Macho"),
        LostPetData(R.drawable.ic_pet, "BOMBON", "Calle 6 # 7-8", "Pastor Belga", "Hembra"),
        LostPetData(R.drawable.ic_pet, "ALASTOR", "Calle 1 # 2-3", "Golden Retriever", "Macho"),
        LostPetData(R.drawable.ic_pet, "CHANNEL", "Calle 2 # 3-4", "French Poodle", "Hembra"),
        LostPetData(R.drawable.ic_pet, "CANELO", "Calle 3 # 4-5", "Meztizo", "Macho"),
        LostPetData(R.drawable.ic_pet, "SOLOVINO", "Calle 4 # 5-6", "Husky", "Macho"),
        LostPetData(R.drawable.ic_pet, "CONCHAS", "Calle 5 # 6-7", "Chiuahua", "Macho"),
        LostPetData(R.drawable.ic_pet, "BOMBON", "Calle 6 # 7-8", "Pastor Belga", "Hembra")
    )

    // Estado para manejar la visibilidad del modal y la mascota seleccionada
    var selectedPet by remember { mutableStateOf<LostPetData?>(null) }

    // Agrupar la lista en pares
    val groupedDataList = petCardDataList.chunked(2)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
    ) {
        // Mostrar las tarjetas en filas de dos
        items(groupedDataList) { pair ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 20.dp, end = 20.dp, top = 20.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                pair.forEach { petData ->
                    CardViewComponentMyPosts(
                        iconRes = petData.iconRes,
                        name = petData.name,
                        ubication = petData.ubication,
                        race = petData.race,
                        sex = petData.sex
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
        PetDetailsDialog(pet = pet) {
            selectedPet = null
        }
    }
}

@Composable
fun PetDetailsDialog(pet: LostPetData, onDismiss: () -> Unit) {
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
                        painter = painterResource(id = pet.iconRes),
                        contentDescription = null,
                        modifier = Modifier.size(150.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = pet.name, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = "Última ubicación: ${pet.ubication}", color = Color.White)
                    Text(text = "Raza: ${pet.race}", color = Color.White)
                    Text(text = "Sexo: ${pet.sex}", color = Color.White)
                    Spacer(modifier = Modifier.height(18.dp))
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),) {
                            Text("Cerrar", color = Color.White)
                        }
                        Button(onClick = onDismiss, colors = ButtonDefaults.buttonColors(Color(0xFFA59EF8)),) {
                            Text("Comentarios", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CardViewComponentMyPosts(iconRes: Int, name: String, ubication: String, race: String, sex: String, onClick: () -> Unit) {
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

@Preview(showSystemUi = true)
@Composable
fun MyPostsScreenPreview() {
    val navController = rememberNavController()
    MyPostsScreen(navController = navController)
}

@Preview(showSystemUi = true)
@Composable
fun PetsDetailsDialogPreview() {
    val navController = rememberNavController()
    PetDetailsDialog(
        pet = LostPetData(R.drawable.ic_pet, "ALASTOR", "Calle 1 # 2-3", "Golden Retriever", "Macho"),
        onDismiss = { }
    )
}