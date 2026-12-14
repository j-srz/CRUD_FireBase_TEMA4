package com.example.crud_firebase

import com.example.crud_firebase.models.Persona

data class MainActivityUiState(
    val id: String = "",
    val nombre: String = "",
    val apellido: String = "",
    val correo: String = "",
    val password: String = "",
    val personas: List<Persona> = emptyList()
)
