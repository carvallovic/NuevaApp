package com.example.nuevaapp

import com.example.nuevaapp.model.Usuario
import com.example.nuevaapp.model.UsuarioDao
import com.example.nuevaapp.repository.AuthRepository
import com.example.nuevaapp.viewmodel.AuthState
import com.example.nuevaapp.viewmodel.AuthViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class FakeUsuarioDao : UsuarioDao {
    override suspend fun obtenerUsuarioPorCredenciales(correo: String, contrasena: String): Usuario? = null
    override fun obtenerTodosLosUsuarios() = flowOf(emptyList<Usuario>())
    override fun obtenerUsuariosCliente() = flowOf(emptyList<Usuario>())
    override suspend fun insertarUsuario(usuario: Usuario) {}
    override suspend fun actualizarUsuario(usuario: Usuario) {}
    override suspend fun eliminarUsuario(usuario: Usuario) {}
}

@OptIn(ExperimentalCoroutinesApi::class)
class AuthViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var authRepository: AuthRepository
    private lateinit var authViewModel: AuthViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        val fakeDao = FakeUsuarioDao()
        authRepository = AuthRepository(fakeDao)
        authViewModel = AuthViewModel(authRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun iniciarSesion_conCamposVacios_retornaError() = runTest {
        authViewModel.iniciarSesion("", "")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = authViewModel.authState.value
        assert(state is AuthState.Error)
        assertEquals("Los campos no pueden estar vacíos", (state as AuthState.Error).message)
    }

    @Test
    fun iniciarSesion_conCorreoInvalido_retornaError() = runTest {
        authViewModel.iniciarSesion("correo-invalido", "123456")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = authViewModel.authState.value
        assert(state is AuthState.Error)
        assertEquals("Ingresa un correo válido", (state as AuthState.Error).message)
    }

    @Test
    fun iniciarSesion_conPasswordCorto_retornaError() = runTest {
        authViewModel.iniciarSesion("admin@induztek.cl", "123")
        testDispatcher.scheduler.advanceUntilIdle()

        val state = authViewModel.authState.value
        assert(state is AuthState.Error)
        assertEquals("La contraseña debe tener al menos 6 caracteres", (state as AuthState.Error).message)
    }
}
