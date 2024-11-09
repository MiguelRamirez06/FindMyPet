package com.example.findmypet.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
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

@Composable
fun QR(navController: NavController) {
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
                .size(120.dp)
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
                text = "Escanea el código QR",
                color = Color.Black,
                fontSize = 50.sp,
                lineHeight = 54.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = 28.dp, bottom = 16.dp)
                    .align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(36.dp))
            LazyColumn(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(500.dp)
                    .shadow(8.dp, shape = RoundedCornerShape(16.dp))
                    .background(Color.White, shape = RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                item {
                    Image(
                        painter = painterResource(id = R.drawable.ic_qr),
                        contentDescription = "QR Code",
                        modifier = Modifier
                            .size(260.dp)
                            .padding(horizontal = 16.dp, vertical = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(56.dp))
                    Button(
                        onClick = {  },
                        colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),
                        modifier = Modifier
                            .fillMaxWidth()
                    ) {
                        Text("DESCARGAR QR", color = Color.White)
                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun QRPreview() {
    val navController = rememberNavController()
    QR(navController)
}
