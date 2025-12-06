package com.example.colitafeliz.ui.login

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.colitafeliz.R
import com.example.colitafeliz.util.Routes
import com.example.colitafeliz.viewmodel.LoginViewModel

@Composable
fun LoginScreen(nav: NavController, vm: LoginViewModel = viewModel()) {
    val ui = vm.ui.collectAsState().value
    val focusManager = LocalFocusManager.current

    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_colita_feliz),
                contentDescription = "Logo de Colita Feliz",
                modifier = Modifier.size(128.dp) // Puedes ajustar el tamaño aquí
            )
            Spacer(modifier = Modifier.height(24.dp))
            OutlinedTextField(
                value = ui.email, onValueChange = vm::onEmailChange,
                label = { Text("Email") }, isError = ui.error != null,
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) })
            )
            OutlinedTextField(
                value = ui.password, onValueChange = vm::onPasswordChange,
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                isError = ui.error != null,
                keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { vm.submit() })
            )
            if (ui.error != null) Text(ui.error, color = MaterialTheme.colorScheme.error)
            Button(
                onClick = vm::submit, 
                enabled = !ui.isLoading, 
                modifier = Modifier.fillMaxWidth().height(50.dp) // Fixed height
            ) {
                Text(if (ui.isLoading) "Ingresando..." else "Iniciar Sesión")
            }
        }
    }
    if (ui.success) {
        LaunchedEffect(Unit) {
            nav.navigate(Routes.Home) {
                popUpTo(Routes.Login) { inclusive = true }
            }
        }
    }
}
