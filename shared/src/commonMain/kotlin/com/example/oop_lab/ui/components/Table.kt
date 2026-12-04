package com.example.oop_lab.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.oop_lab.data.Employee
import com.example.oop_lab.data.Workstation

class Table(var header: Array<String>) {
    val WorkersList = listOf(
        Employee(1, "dr hab. Jan Kowalski", Workstation.PROFESOR_UCZELNI, 100, 240),
        Employee(2, "mgr Anna Nowak", Workstation.ASYSTENT, 100, 240),
        Employee(3, "dr inż. Piotr Wiśniewski", Workstation.ADIUNKT, 50, 120),
    )
    private fun generateHeader(): @Composable () -> Unit {
        return {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.surface),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                header.forEach { text ->
                    generateRow(headerName = text)
                }
            }
        }
    }
    @Composable
    private fun generateRow(headerName: String ?= null, textColor: ) {
        if(headerName != null) {
            Text(
                text = headerName,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(all = 16.dp)
            )
        }
    }

    @Composable
    fun generateTable() {
        generateHeader()()
    }
}