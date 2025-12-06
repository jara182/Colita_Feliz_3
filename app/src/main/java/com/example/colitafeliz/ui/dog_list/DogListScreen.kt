package com.example.colitafeliz.ui.dog_list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.colitafeliz.model.Dog
import com.example.colitafeliz.util.Routes
import com.example.colitafeliz.viewmodel.DogListViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogListScreen(nav: NavController, vm: DogListViewModel = viewModel()) {
    val ui = vm.ui.collectAsState().value
    var selectedDog by remember { mutableStateOf<Dog?>(null) }
    var showConfirmDialog by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) { vm.load() }

    Scaffold(
        containerColor = Color.Transparent,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "Perros Registrados",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 16.dp)
            )
            if (ui.isLoading) {
                CircularProgressIndicator()
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(ui.dogs) { dog ->
                        ElevatedCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedDog = dog }
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text(dog.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text("${dog.breed} • ${dog.ageYears} años • Propietario: ${dog.ownerName}")
                            }
                        }
                    }
                }
            }
            if (ui.error != null) Text(ui.error, color = MaterialTheme.colorScheme.error)
        }
    }

    // Action dialog
    if (selectedDog != null) {
        AlertDialog(
            onDismissRequest = { selectedDog = null },
            title = { Text(selectedDog!!.name, style = MaterialTheme.typography.headlineSmall) },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("¿Qué deseas hacer?")
                    Spacer(modifier = Modifier.height(16.dp))

                    if (selectedDog!!.avatarUrl != null) {
                        Button(
                            onClick = {
                                nav.navigate(Routes.dogDetails(selectedDog!!.id))
                                selectedDog = null
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Ver Foto") }
                    }
                    Button(
                        onClick = {
                            showConfirmDialog = true
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Eliminar Mascota") }
                    OutlinedButton(
                        onClick = { selectedDog = null },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Cancelar") }
                }
            },
            confirmButton = {},
            dismissButton = {}
        )
    }

    // Confirm delete dialog
    if (showConfirmDialog) {
        AlertDialog(
            onDismissRequest = { showConfirmDialog = false; selectedDog = null },
            title = { Text("Confirmar eliminación") },
            text = { Text("¿Estás seguro de que quieres eliminar a ${selectedDog?.name}? Esta acción no se puede deshacer.") },
            confirmButton = {
                TextButton(onClick = {
                    vm.delete(selectedDog!!.id)
                    scope.launch { snackbarHostState.showSnackbar("Mascota eliminada") }
                    showConfirmDialog = false
                    selectedDog = null
                }) { Text("SÍ, ELIMINAR") }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmDialog = false; selectedDog = null }) { Text("NO") }
            }
        )
    }
}