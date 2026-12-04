package com.example.oop_lab

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.oop_lab.ui.components.Navbar
import com.example.oop_lab.ui.components.Table
import com.example.oop_lab.ui.theme.OOPTheme
import com.example.oop_lab.ui.viewmodel.MainViewModel

@Composable
fun App() {
    val viewModel = remember { MainViewModel() }
    val selectedTab by viewModel.selectedTab.collectAsState()
    val tab = Table(header = arrayOf("IMIĘ I NAZWISKO", "STANOWISKO", "WYMIAR ETATU", "PENSUM (H)", "AKCJE"))



    OOPTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background),
        ) {
            Navbar(
                selectedTab = selectedTab,
                onTabSelected = { newTab -> viewModel.onTabSelected(newTab) },
            )

            Spacer(Modifier.height(20.dp))

            tab.generateTable()
        }
    }
}