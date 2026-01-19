package com.vaultkit.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.vaultkit.R

@Composable
fun PinPad(
    onDigit: (Int) -> Unit,
    onBackspace: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        val rows = listOf(
            listOf(1, 2, 3),
            listOf(4, 5, 6),
            listOf(7, 8, 9),
            listOf(-1, 0, -2)
        )
        rows.forEach { row ->
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                row.forEach { value ->
                    when (value) {
                        -1 -> Spacer(modifier = Modifier.size(56.dp))
                        -2 -> IconButton(onClick = onBackspace) {
                            Icon(
                                imageVector = ImageVector.vectorResource(id = R.drawable.ic_backspace),
                                contentDescription = "Backspace"
                            )
                        }
                        else -> KeyButton(label = value.toString()) { onDigit(value) }
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun KeyButton(label: String, onClick: () -> Unit) {
    androidx.compose.material3.Button(
        onClick = onClick,
        modifier = Modifier.size(56.dp),
        shape = CircleShape
    ) {
        Text(text = label, style = MaterialTheme.typography.titleLarge)
    }
}
