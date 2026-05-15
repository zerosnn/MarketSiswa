package com.example.marketsiswa.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun OrderSuccessScreen(
    onContinueShopping: () -> Unit,
    onViewFailureState: () -> Unit,
    modifier: Modifier = Modifier
) {
    ResultScreenShell(
        modifier = modifier,
        accentColor = MaterialTheme.colorScheme.primaryContainer,
        title = "Berhasil!",
        message = "Pesananmu sudah dibuat dan akan segera diproses.",
        primaryButtonText = "Lanjut belanja",
        secondaryButtonText = "Lihat kondisi gagal",
        onPrimaryAction = onContinueShopping,
        onSecondaryAction = onViewFailureState
    )
}

@Composable
fun OrderFailedScreen(
    onRetryCheckout: () -> Unit,
    onBackHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    ResultScreenShell(
        modifier = modifier,
        accentColor = MaterialTheme.colorScheme.errorContainer,
        title = "Pesanan gagal",
        message = "Pembayaran belum bisa diproses. Silakan coba lagi.",
        primaryButtonText = "Ulangi checkout",
        secondaryButtonText = "Kembali ke beranda",
        onPrimaryAction = onRetryCheckout,
        onSecondaryAction = onBackHome
    )
}

@Composable
private fun ResultScreenShell(
    accentColor: androidx.compose.ui.graphics.Color,
    title: String,
    message: String,
    primaryButtonText: String,
    secondaryButtonText: String,
    onPrimaryAction: () -> Unit,
    onSecondaryAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .height(120.dp)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .height(96.dp)
                        .fillMaxWidth(0.4f)
                        .background(accentColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (title.contains("Berhasil")) Icons.Filled.CheckCircle else Icons.Filled.Warning,
                        contentDescription = if (title.contains("Berhasil")) "Success" else "Error",
                        modifier = Modifier.fillMaxWidth(0.6f),
                        tint = if (title.contains("Berhasil")) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                    Text(text = message, style = MaterialTheme.typography.bodyMedium)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Button(
                onClick = onPrimaryAction,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(primaryButtonText)
            }
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedButton(
                onClick = onSecondaryAction,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(secondaryButtonText)
            }
        }
    }
}