package com.example.findmypet.screens

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.example.findmypet.R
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.rememberAsyncImagePainter
import com.example.findmypet.navigation.AppScreens
import kotlinx.coroutines.launch

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(modifier: Modifier, navController: NavController) {
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()
    var selectedScreen: @Composable () -> Unit by remember { mutableStateOf({ ScreenContent() }) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(navController,
                    onScreenSelected = {
                            screen ->
                        selectedScreen = screen
                        scope.launch { drawerState.close() }
                    }
                )
            }
        },
        gesturesEnabled = true
    ) {
        Scaffold(
            topBar = {
                TopBar(
                    onOpenDrawerer = {
                        scope.launch {
                            drawerState.open()
                        }
                    }
                )
            }
        ) { paddingValues ->
            Box(modifier = Modifier.padding(paddingValues)) {
                selectedScreen()
            }
        }
    }
}

@Composable
fun DrawerContent(navController: NavController, onScreenSelected: (@Composable () -> Unit) -> Unit) {
    Column(modifier = Modifier
        .width(250.dp)
        .fillMaxHeight()
        .background(Color(0xFFA59EF8))
        .padding(horizontal = 10.dp)
    ){
        Text(
            text = "MENÚ",
            color = Color.White,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
        HorizontalDivider(color = Color.White, thickness = 1.dp)
        Spacer(modifier = Modifier.height(25.dp))
        NavigationDrawerItem(
            icon = {
                Icon(
                    imageVector = Icons.Filled.Home,
                    contentDescription = "Home",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(
                    text = "Inicio",
                    fontSize = 24.sp,
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )
            },
            selected = false,
            colors = NavigationDrawerItemDefaults.colors(
                selectedContainerColor = Color(0xFF6200EA),
                unselectedContainerColor = Color(0xFFA59EF8)
            ),
            onClick = {
                onScreenSelected { MenuScreen(navController = rememberNavController()) }
            }
        )
        Spacer(modifier = Modifier.height(8.dp))
        NavigationDrawerItem(
            icon = {
                Icon(
                    imageVector = Icons.Filled.AccountBox,
                    contentDescription = "Profile",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(
                    text = "Perfil",
                    fontSize = 24.sp,
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )
            },
            selected = false,
            colors = NavigationDrawerItemDefaults.colors(
                selectedContainerColor = Color(0xFF6200EA),
                unselectedContainerColor = Color(0xFFA59EF8)
            ),
            onClick = {
                onScreenSelected { Profile(navController) }
            }
        )
        Spacer(modifier = Modifier.height(8.dp))
        NavigationDrawerItem(
            icon = {
                Icon(
                    imageVector = Icons.Filled.DateRange,
                    contentDescription = "My Posts",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(
                    text = "Mis Posts",
                    fontSize = 24.sp,
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )
            },
            selected = false,
            colors = NavigationDrawerItemDefaults.colors(
                selectedContainerColor = Color(0xFF6200EA),
                unselectedContainerColor = Color(0xFFA59EF8)
            ),
            onClick = {
                onScreenSelected { MenuScreen(navController = rememberNavController()) }
            }
        )
        Spacer(modifier = Modifier.height(8.dp))
        NavigationDrawerItem(
            icon = {
                Icon(
                    imageVector = Icons.Filled.Info,
                    contentDescription = "About Us",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(
                    text = "Acerca de",
                    fontSize = 24.sp,
                    color = Color.White,
                    modifier = Modifier.padding(16.dp)
                )
            },
            selected = false,
            colors = NavigationDrawerItemDefaults.colors(
                selectedContainerColor = Color(0xFF6200EA),
                unselectedContainerColor = Color(0xFFA59EF8)
            ),
            onClick = {
                onScreenSelected { InfoScreen() }
            }
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = { navController.navigate(route = AppScreens.MainScreen.route) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2D2772)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(text = "Cerrar Sesión", color = Color.White)
        }
    }
}

@Composable
fun ScreenContent(modifier: Modifier = Modifier) {
    MenuScreen(navController = rememberNavController())
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(navController: NavController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.White)
            //.padding(16.dp)
    ) {
        item {
            Card(
                modifier = Modifier
                    .fillMaxSize(),
                    //.padding(16.dp),
                shape = RoundedCornerShape(0.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(90.dp)
                            .background(color = Color.White),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 16.dp, start = 16.dp, end = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                TextField(
                                    value = "",
                                    onValueChange = {  },
                                    placeholder = { Text("Escribe aquí...") },
                                    leadingIcon = { Icon(Icons.Default.AccountCircle, contentDescription = "User Icon") },
                                    trailingIcon = {
                                        IconButton(onClick = { /* Acción para la flecha */ }) {
                                            Icon(Icons.Default.Send, contentDescription = "Send")
                                        }
                                    },
                                    singleLine = true,
                                    colors = TextFieldDefaults.textFieldColors(
                                        focusedTextColor = Color.Gray,
                                        unfocusedTextColor = Color.Gray,
                                        containerColor = Color(0xFFE9E8D6),
                                        disabledPlaceholderColor = Color.Gray,
                                        focusedPlaceholderColor = Color.Gray,
                                        unfocusedPlaceholderColor = Color.Gray,
                                        focusedIndicatorColor = Color(0xFFDCBA43),
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 16.dp)
                                )
                            }
                        }
                    }
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 20.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 1"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                            Spacer(modifier = Modifier.width(20.dp))
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 2"
                            ) {
                                //navController.navigate(route = AppScreens.Factor2Screen.route)
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 3"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                            Spacer(modifier = Modifier.width(20.dp))
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 4"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 5"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                            Spacer(modifier = Modifier.width(20.dp))
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 6"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 7"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                            Spacer(modifier = Modifier.width(20.dp))
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 8"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 9"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                            Spacer(modifier = Modifier.width(20.dp))
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 10"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 11"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                            Spacer(modifier = Modifier.width(20.dp))
                            CardViewComponent(
                                iconRes = R.drawable.ic_launcher_foreground,
                                text = "FACTOR 12"
                            ) {
                                //navController.navigate(route = AppScreens.Factor1Screen.route)
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }
            }

            Spacer(modifier = Modifier
                .height(3.dp)
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 100.dp)
                .height(1.dp)
            )
        }
    }
}

@Composable
fun CardViewComponent(iconRes: Int, text: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .size(150.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2D2772)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = null,
                modifier = Modifier.size(80.dp)
            )
            Text(
                text = text,
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.04.sp,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .alpha(0.8f)
            )
        }
    }
}

@Composable
fun Profile(navController: NavController){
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
                    .clickable { navController.navigate(route = AppScreens.FeedScreen.route) }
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
                    text = "Miguel Ángel Ramírez Mejía",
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
                    text = "miguelramirezm61@gmail.com",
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
                    text = "Priv. Vasco de Quiroga #203",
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
                    text = "438 133 6513",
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
                        onClick = { /* Acción del botón izquierdo */ }
                    ) {
                        Text("Mascota(s)", color = Color.White, modifier = Modifier.padding(6.dp))
                    }

                    Button(
                        colors = ButtonDefaults.buttonColors(Color(0xFF2D2772)),
                        onClick = { navController.navigate(route = AppScreens.ProfileEdit.route) },
                    ) {
                        Text("Editar", color = Color.White, modifier = Modifier.padding(6.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileEditScreen(navController: NavController){
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()
    var selectedScreen: @Composable () -> Unit by remember { mutableStateOf({ ProfileEdit(navController) }) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(navController,
                    onScreenSelected = {
                            screen ->
                        selectedScreen = screen
                        scope.launch { drawerState.close() }
                    }
                )
            }
        },
        gesturesEnabled = true
    ) {
        Scaffold(
            topBar = {
                TopBar(
                    onOpenDrawerer = {
                        scope.launch {
                            drawerState.open()
                        }
                    }
                )
            }
        ) { paddingValues ->
            Box(modifier = Modifier.padding(paddingValues)) {
                selectedScreen()
            }
        }
    }
}

@Composable
fun PetScreen(navController: NavController){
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
                    .clickable { navController.navigate(route = AppScreens.FeedScreen.route) }
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_pet),
                    contentDescription = "Pet Icon",
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Nombre de la mascota",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Alastor",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Color",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Dorado",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Sexo",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Macho",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Edad (meses)",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "25",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Raza",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Golden Retriever",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Mascota",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Perro",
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
                        onClick = { /* Acción del botón izquierdo */ }
                    ) {
                        Text("Mascota(s)", color = Color.White, modifier = Modifier.padding(6.dp))
                    }

                    Button(
                        colors = ButtonDefaults.buttonColors(Color(0xFF2D2772)),
                        onClick = { navController.navigate(route = AppScreens.ProfileEdit.route) },
                    ) {
                        Text("Editar", color = Color.White, modifier = Modifier.padding(6.dp))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetEdit(navController: NavController) {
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
                    .clickable { navController.navigate(route = AppScreens.FeedScreen.route) }
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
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
                            modifier = Modifier.fillMaxSize().clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } ?: run {
                        Image(
                            painter = painterResource(R.drawable.ic_pet),
                            contentDescription = "Pet Icon",
                            modifier = Modifier.align(Alignment.Center).clip(CircleShape)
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileEdit(navController: NavController) {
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
                    .clickable { navController.navigate(route = AppScreens.FeedScreen.route) }
            )
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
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
                            modifier = Modifier.fillMaxSize().clip(CircleShape),
                            contentScale = ContentScale.Crop
                        )
                    } ?: run {
                        Image(
                            painter = painterResource(R.drawable.ic_user),
                            contentDescription = "user",
                            modifier = Modifier.align(Alignment.Center).clip(CircleShape)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Nombre del dueño",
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
                    text = "Email",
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
                    text = "Domicilio",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                TextField(
                    value = "",
                    onValueChange = {  },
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetEditScreen(navController: NavController) {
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
                    .clickable { /* Acción para cerrar */ }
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
                    text = "Email",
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
                    text = "Domicilio",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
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
                    text = "Número de teléfono",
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
                            .clickable { /* Acción para navegar */ }
                    )

                    Button(
                        colors = ButtonDefaults.buttonColors(Color(0xFFDCBA43)),
                        onClick = { /* Acción del botón derecho */ },
                    ) {
                        Text("Editar", color = Color.White, modifier = Modifier.padding(6.dp))
                    }
                }
            }
        }
    }
}

@Composable
fun InfoScreen() {
    LazyColumn(
        modifier = Modifier
            .background(Color.White)
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Text("Acerca de", fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(20.dp))
            Text("Misión", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Nuestra misión es proporcionar una plataforma que no solo permita a los dueños de mascotas almacenar información esencial, sino que también facilite el reencuentro con mascotas extraviadas. A través de un código QR único, cada mascota puede ser identificada rápidamente, lo que ayuda a asegurar su bienestar y regreso a casa",
                fontSize = 18.sp,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("Visión", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Creemos en un futuro donde cada mascota tenga la oportunidad de regresar a su hogar en caso de extravío. Nuestra visión es convertirnos en la herramienta más confiable para dueños de mascotas, integrando tecnología avanzada para mejorar la seguridad y el cuidado de nuestras mascotas",
                fontSize = 18.sp,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("Valores", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Compasión | Innovación | Comunidad",
                fontSize = 18.sp,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("¿Qué ofrecemos?", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Black)
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Perfil personalizado | Código QR único | Publicaciones de mascotas extraviadas | Interacción comunitaria",
                fontSize = 18.sp,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    onOpenDrawerer: () -> Unit = {}
) {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFFA59EF8),
        ),
        navigationIcon = {
            Icon(
                imageVector = Icons.Filled.Menu,
                contentDescription = "Menu",
                tint = Color.White,
                modifier = Modifier
                    .padding(start = 16.dp, end = 8.dp)
                    .size(28.dp)
                    .clickable {
                        onOpenDrawerer()
                    }
            )
        },
        title = {
            Text(text = "FIND MY PET", fontSize = 25.sp, color = Color.White, fontWeight = FontWeight.Bold)
        },
        actions = {
            Image(
                painter = painterResource(id = R.drawable.ic_logo),
                contentDescription = "Imagen inferior",
                colorFilter = ColorFilter.tint(Color.White),
                modifier = Modifier
                    .size(80.dp)
                    //.align(Alignment.BottomEnd)
                    .padding(bottom = 16.dp)
                    .clickable { /* Acción para navegar */ }
            )
        }
    )
}

@Preview(showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    val navController = rememberNavController()
    HomeScreen(modifier = Modifier.fillMaxSize(), navController = navController)
}

@Preview(showSystemUi = true)
@Composable
fun DrawerContentPreview() {
    val navController = rememberNavController()
    DrawerContent(navController ,{  })
}

@Preview(showSystemUi = true)
@Composable
fun ProfilePreview() {
    val navController = rememberNavController()
    Profile(navController)
}

@Preview(showSystemUi = true)
@Composable
fun ProfileEditPreview() {
    val navController = rememberNavController()
    ProfileEditScreen(navController)
}

@Preview(showSystemUi = true)
@Composable
fun PetEditPreview() {
    val navController = rememberNavController()
    PetEditScreen(navController)
}