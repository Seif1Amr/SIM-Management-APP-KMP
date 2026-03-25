package org.example.project

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.models.Offer
import org.example.project.models.SimInfo
import org.example.project.models.Usage

val PrimaryRed = Color(0xFFD32F2F)
val LightGray = Color(0xFFF5F5F5)

@Composable
fun App() {
    val viewModel = remember { SimViewModel() }
    val uiState by viewModel.uiState.collectAsState()

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = PrimaryRed,
            background = Color.White,
            surface = Color.White
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Text(
                    text = "SIM Dashboard",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryRed,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                uiState.simInfo?.let { SimInfoCard(it) }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                uiState.usage?.let { UsageSection(it) }

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "Special Offers",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                OffersList(uiState.offers)
            }
        }
    }
}

@Composable
fun SimInfoCard(simInfo: SimInfo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryRed)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = simInfo.carrierName,
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = simInfo.phoneNumber,
                color = Color.White.copy(alpha = 0.8f),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun UsageSection(usage: Usage) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        UsageIndicator(
            label = "Remaining Minutes",
            value = "${usage.remainingMinutes} / ${usage.totalMinutes} min",
            progress = usage.minutesProgress
        )
        UsageIndicator(
            label = "Mobile Data",
            value = "${usage.remainingDataGb} / ${usage.totalDataGb} GB",
            progress = usage.dataProgress
        )
    }
}

@Composable
fun UsageIndicator(label: String, value: String, progress: Float) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = label, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            Text(text = value, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = PrimaryRed,
            trackColor = LightGray,
            strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
        )
    }
}

@Composable
fun OffersList(offers: List<Offer>) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(offers) { offer ->
            OfferCard(offer)
        }
    }
}

@Composable
fun OfferCard(offer: Offer) {
    Card(
        modifier = Modifier.width(200.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = LightGray)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = offer.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = offer.description,
                style = MaterialTheme.typography.bodySmall,
                color = Color.DarkGray,
                minLines = 2,
                maxLines = 2
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = offer.price,
                style = MaterialTheme.typography.titleLarge,
                color = PrimaryRed,
                fontWeight = FontWeight.ExtraBold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text("Activate", fontSize = 12.sp)
            }
        }
    }
}
