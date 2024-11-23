package com.example.findmypet.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.findmypet.R
import com.example.findmypet.dataClasses.IpData
import com.example.findmypet.dataClasses.MyPetData
import com.example.findmypet.navigation.AppScreens
import com.example.findmypet.network.NetworkUtils.httpClient
import com.example.findmypet.network.models.ApiResponseMyPets
import com.example.findmypet.network.models.ApiResposePetType
import com.example.findmypet.network.models.MyPets
import com.example.findmypet.network.models.PetType
import com.example.findmypet.network.models.User
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Composable
fun Pet(navController: NavController, user: User) {
    var showDialogEditPet by remember { mutableStateOf(false) }
    /*
    val petList = remember {
        listOf(
            MyPetData(R.drawable.ic_pet ,"Alastor", "Dorado", "Macho", "25", "Golden Retriever", "Perro"),
            MyPetData(R.drawable.ic_pet ,"Bella", "Negro", "Hembra", "18", "Labrador", "Perro"),
            MyPetData(R.drawable.ic_pet ,"Max", "Blanco", "Macho", "36", "Bulldog", "Perro"),
        )
    }
    */

    var petList by remember { mutableStateOf<List<MyPets>>(emptyList()) }

    getPets(user.id) {
        petList = it
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(petList.size) { index ->
                PetCard(petList[index], navController, user)
            }
        }
    }
}

@Composable
fun PetCard(petInfo: MyPets, navController: NavController, user: User) {
    Card(
        modifier = Modifier
            .fillMaxHeight()
            .padding(8.dp)
            .width(350.dp)
            .shadow(4.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .background(Color.White)
                //.padding(16.dp)
                .fillMaxSize()
                .background(Color(0xFF2D2772))
        ) {
            Image(
                painter = painterResource(R.drawable.ic_pet),
                contentDescription = "Pet Icon",
                modifier = Modifier.size(160.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Nombre", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = petInfo.nombre, fontSize = 18.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(14.dp))
            Text(text = "Color", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = petInfo.color, fontSize = 18.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(14.dp))
            Text(text = "Sexo", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = petInfo.sex.sexo, fontSize = 18.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(14.dp))
            Text(text = "Edad (meses)", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = petInfo.edad.toString(), fontSize = 18.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(14.dp))
            Text(text = "Raza", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = petInfo.race.tipo, fontSize = 18.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(14.dp))
            Text(text = "Tipo", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
            Text(text = petInfo.race.pet_type.tipo, fontSize = 18.sp, color = Color.Gray)

            Spacer(modifier = Modifier.height(18.dp))
            Row(modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 50.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_qr),
                    contentDescription = "QR Code",
                    modifier = Modifier
                        .size(70.dp)
                        .padding(bottom = 16.dp)
                        .clickable {
                            user?.let {
                                val userJson = Json.encodeToString(it)
                                navController.navigate(route = AppScreens.QRScreen.route + "/$userJson/${petInfo.idCrypt}/${petInfo.nombre}")
                            }
                        },
                )
                Button(
                    colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),
                    onClick = { navController.navigate(route = AppScreens.EditPetScreen.route) }
                ) {
                    Text("EDITAR", color = Color.White, modifier = Modifier.padding(6.dp))
                }
            }
        }
    }
}

fun getPets(idUser: Int, onSuccessResponse:(List<MyPets>) -> Unit) {
    val ip = IpData().ip
    val url = "http://$ip/api/obtener-mis-mascotas?idUser=$idUser"
    CoroutineScope(Dispatchers.IO).launch {
        val response = httpClient.get(url).body<ApiResponseMyPets>()
        println(response.results)
        onSuccessResponse(response.results)
    }
}

/*
@Preview(showSystemUi = true)
@Composable
fun PetPreview() {
    val navController = rememberNavController()
    Pet(navController = navController)
}

 */