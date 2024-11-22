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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.findmypet.R
import com.example.findmypet.navigation.AppScreens
import com.example.findmypet.network.models.User
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Composable
fun Profile(navController: NavController, user: User){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Image(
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
        )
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
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_user),
                    contentDescription = "user",
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Nombre del dueño",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "${user?.data_person?.nombre + ' ' + user?.data_person?.primerApellido + ' ' + user?.data_person?.segundoApellido}",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Email",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "${user?.data_person?.correo}",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Domicilio",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "${user?.data_person?.domicilio}",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Número de teléfono",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "${user?.data_person?.telefono}",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),
                        onClick = {
                            val usuarioJson = Json.encodeToString(user)
                            navController.navigate(route = AppScreens.PetScreen.route + "/${usuarioJson}")
                        }
                    ) {
                        Text("Mascota(s)", color = Color.White, modifier = Modifier.padding(6.dp))
                    }

                    Button(
                        colors = ButtonDefaults.buttonColors(Color(0xFF2D2772)),
                        onClick = { navController.navigate(route = AppScreens.EditProfile.route  + "/${user}") },
                    ) {
                        Text("Editar", color = Color.White, modifier = Modifier.padding(6.dp))
                    }
                }
            }
        }
    }
}