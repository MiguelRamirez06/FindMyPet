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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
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
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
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
import com.example.findmypet.network.models.User
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(modifier: Modifier, navController: NavController, user: User) {
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()
    var selectedScreen: @Composable () -> Unit by remember { mutableStateOf({ ScreenContent(Modifier.fillMaxSize(), navController, user) }) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(navController,
                    user,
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
                TopBar(navController,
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
fun DrawerContent(navController: NavController, user: User, onScreenSelected: (@Composable () -> Unit) -> Unit) {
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
                onScreenSelected { ScreenContent(Modifier.fillMaxSize(), navController, user) }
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
                onScreenSelected { Profile(navController, user) }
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
                onScreenSelected { MyPostsScreen(navController) }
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
                //onScreenSelected { navController.navigate(route = AppScreens.InfoScreen.route) }
                onScreenSelected { InfoScreen(navController) }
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(navController: NavController,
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
                    .padding(bottom = 16.dp)
                    .clickable { 
                        navController.popBackStack()
                        navController.navigate(route = AppScreens.AddPetScreen.route) 
                    }
            )
        }
    )
}

////////////////// SCREENS //////////////////

@Composable
fun ScreenContent(modifier: Modifier = Modifier, navController: NavController, user: User) {
    PostsScreen(navController = navController, user = user)
}

@Composable
fun EditProfileScreen(navController: NavController, user: User){
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()
    var selectedScreen: @Composable () -> Unit by remember { mutableStateOf({ EditProfile(navController, user) }) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(navController,
                    user,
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
                TopBar(navController,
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
fun PetScreen(navController: NavController, user: User){
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()
    var selectedScreen: @Composable () -> Unit by remember { mutableStateOf({ Pet(navController, user) }) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(navController,
                    user,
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
                TopBar(navController,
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
fun EditPetScreen(navController: NavController, user: User){
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()
    var selectedScreen: @Composable () -> Unit by remember { mutableStateOf({ EditPet(navController) }) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(navController,
                    user,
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
                TopBar(navController,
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
fun AddPetScreen(navController: NavController, user: User){
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()
    var selectedScreen: @Composable () -> Unit by remember { mutableStateOf({ AddPet(navController) }) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(navController,
                    user,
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
                TopBar(navController,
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
fun QRScreen(navController: NavController, user: User, idCrypt: String, petName: String){
    val drawerState = rememberDrawerState(
        initialValue = DrawerValue.Closed
    )
    val scope = rememberCoroutineScope()
    var selectedScreen: @Composable () -> Unit by remember { mutableStateOf({ QR(navController, idCrypt, petName) }) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(navController,
                    user,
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
                TopBar(navController,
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

/*
@Preview(showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    val navController = rememberNavController()
    val user = User
    HomeScreen(modifier = Modifier.fillMaxSize(), navController = navController, user)
}

@Preview(showSystemUi = true)
@Composable
fun DrawerContentPreview() {
    val navController = rememberNavController()
    val user = User
    DrawerContent(navController, user ,{ })
}
*/