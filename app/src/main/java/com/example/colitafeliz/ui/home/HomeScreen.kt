package com.example.colitafeliz.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.colitafeliz.R
import com.example.colitafeliz.util.Routes

@Composable
fun HomeScreen(nav: NavController) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(id = R.drawable.banner_inicio),
            contentDescription = "Banner de Colita Feliz",
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter // Alineado arriba
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(24.dp)) // Espacio para que no quede pegado
                Button(onClick = { nav.navigate(Routes.DogList) }, modifier = Modifier.fillMaxWidth()) {
                    Text("Ver Lista de Perros")
                }
                Button(onClick = { nav.navigate(Routes.RegisterDog) }, modifier = Modifier.fillMaxWidth()) {
                    Text("Registrar Nuevo Perro")
                }
                OutlinedButton(onClick = {
                    nav.navigate(Routes.Login) {
                        popUpTo(Routes.Home) { inclusive = true }
                    }
                }, modifier = Modifier.fillMaxWidth()) {
                    Text("Cerrar Sesión")
                }
            }
        }
    }
}