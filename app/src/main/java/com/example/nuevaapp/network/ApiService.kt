package com.example.nuevaapp.network

import com.example.nuevaapp.model.Equipo
import com.example.nuevaapp.model.Medicion
import com.example.nuevaapp.model.Usuario
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // --- EQUIPOS ---
    @GET("api/equipos")
    suspend fun obtenerEquipos(): List<Equipo>

    @GET("api/equipos/{id}")
    suspend fun obtenerEquipoPorId(@Path("id") id: Int): Equipo

    @POST("api/equipos")
    suspend fun crearEquipo(@Body equipo: Equipo): Equipo

    @PUT("api/equipos/{id}")
    suspend fun actualizarEquipo(@Path("id") id: Int, @Body equipo: Equipo): Equipo

    @DELETE("api/equipos/{id}")
    suspend fun eliminarEquipo(@Path("id") id: Int): Response<Unit>


    // --- MEDICIONES ---
    @GET("api/mediciones")
    suspend fun obtenerMediciones(): List<Medicion>

    @GET("api/mediciones/equipo/{equipoId}")
    suspend fun obtenerMedicionesPorEquipo(@Path("equipoId") equipoId: Int): List<Medicion>

    @GET("api/mediciones/{id}")
    suspend fun obtenerMedicionPorId(@Path("id") id: Int): Medicion

    @POST("api/mediciones")
    suspend fun crearMedicion(@Body medicion: Medicion): Medicion

    @PUT("api/mediciones/{id}")
    suspend fun actualizarMedicion(@Path("id") id: Int, @Body medicion: Medicion): Medicion

    @DELETE("api/mediciones/{id}")
    suspend fun eliminarMedicion(@Path("id") id: Int): Response<Unit>


    // --- USUARIOS ---
    @GET("api/usuarios")
    suspend fun obtenerUsuarios(): List<Usuario>

    @GET("api/usuarios/{id}")
    suspend fun obtenerUsuarioPorId(@Path("id") id: Int): Usuario

    @POST("api/usuarios")
    suspend fun crearUsuario(@Body usuario: Usuario): Usuario

    @PUT("api/usuarios/{id}")
    suspend fun actualizarUsuario(@Path("id") id: Int, @Body usuario: Usuario): Usuario

    @DELETE("api/usuarios/{id}")
    suspend fun eliminarUsuario(@Path("id") id: Int): Response<Unit>

    @POST("api/usuarios/login")
    suspend fun login(@Body request: LoginRequestDto): Usuario
}
