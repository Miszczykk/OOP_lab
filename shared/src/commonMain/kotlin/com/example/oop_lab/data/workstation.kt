package com.example.oop_lab.data

enum class Workstation(val displayName: String) {
    ASYSTENT(displayName = "Asystent"),
    ADIUNKT(displayName = "Adiunkt"),
    PROFESOR_UCZELNI(displayName = "Profesor Uczelni")
}

data class Employee(
    val id: Int,
    val name: String,
    val workstation: Workstation,
    val wymiarEtatuPracy: Int,
    val pensumGodziny: Int
)