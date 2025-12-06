package com.example.colitafeliz

import com.example.colitafeliz.viewmodel.LoginViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.test.advanceUntilIdle
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        // Reemplazamos el dispatcher Main por uno de pruebas
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        // Dejamos el dispatcher Main como estaba
        Dispatchers.resetMain()
    }

    @Test
    fun estadoInicial_esCorrecto() = runTest(testDispatcher) {
        val vm = LoginViewModel()

        val state = vm.ui.value

        assertEquals("", state.email)
        assertEquals("", state.password)
        assertFalse(state.isLoading)
        assertFalse(state.success)
        assertNull(state.error)
    }

    @Test
    fun submit_conEmailVacioOPasswordCorto_dejaErrorYNoMarcaSuccess() = runTest(testDispatcher) {
        val vm = LoginViewModel()

        vm.onEmailChange("")
        vm.onPasswordChange("123") // menos de 6 caracteres

        vm.submit()

        val state = vm.ui.value
        assertEquals("Email o contraseña inválidos (min 6).", state.error)
        assertFalse(state.success)
        assertFalse(state.isLoading)
    }

    @Test
    fun submit_conPasswordDemasiadoCorto_marcaErrorDeValidacion() = runTest(testDispatcher) {
        val vm = LoginViewModel()

        vm.onEmailChange("demo@colita.cl")
        vm.onPasswordChange("123") // muy corta

        vm.submit()

        val state = vm.ui.value
        assertEquals("Email o contraseña inválidos (min 6).", state.error)
        assertFalse(state.success)
    }

    @Test
    fun submit_conCredencialesValidas_marcaSuccessTrueYSinError() = runTest(testDispatcher) {
        val vm = LoginViewModel()

        vm.onEmailChange("demo@colita.cl")
        vm.onPasswordChange("123456") // credenciales válidas según UserRepository

        vm.submit()

        // Avanzamos la corrutina lanzada en viewModelScope
        advanceUntilIdle()

        val state = vm.ui.value
        assertTrue("Debe marcar éxito con credenciales correctas", state.success)
        assertFalse("No debe quedar cargando al terminar", state.isLoading)
        assertNull("No debe haber error en login exitoso", state.error)
    }

    @Test
    fun submit_conCredencialesInvalidas_dejaErrorYSuccessFalse() = runTest(testDispatcher) {
        val vm = LoginViewModel()

        vm.onEmailChange("otro@correo.com")
        vm.onPasswordChange("123456") // formato válido pero usuario incorrecto

        vm.submit()

        // Avanzamos la corrutina lanzada en viewModelScope
        advanceUntilIdle()

        val state = vm.ui.value
        assertFalse("No debe marcar éxito con credenciales incorrectas", state.success)
        assertEquals("Credenciales inválidas", state.error)
    }
}