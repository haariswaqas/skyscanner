package com.example.flightscry

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.flightscry.ui.theme.FlightscryTheme
import net.skyscanner.backpack.compose.card.BpkCard
import net.skyscanner.backpack.compose.card.BpkCardElevation
import net.skyscanner.backpack.compose.text.BpkText
import net.skyscanner.backpack.compose.theme.BpkTheme
import net.skyscanner.backpack.compose.tokens.BpkSpacing

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FlightscryTheme {
                BpkTheme {
                    FlightInformationScreen()
                }
            }
        }
    }
}

@Composable
fun FlightInformationScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(BpkSpacing.Base),
        verticalArrangement = Arrangement.spacedBy(BpkSpacing.Base, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Flight Information Card
        FlightInfoCard(
            flightNumber = "SK123"
        )

        // Departure Card
        DepartureCard(
            airportCode = "EDI",
            departureTime = "10:30 AM"
        )

        // Arrival Card
        ArrivalCard(
            airportCode = "LHR",
            arrivalTime = "12:15 PM"
        )
    }
}

@Composable
fun FlightInfoCard(flightNumber: String, modifier: Modifier = Modifier) {
    BpkCard(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = BpkSpacing.Base),
        elevation = BpkCardElevation.Focus
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BpkSpacing.Base),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            BpkText(
                text = "Flight Information",
                style = BpkTheme.typography.heading3,
                color = BpkTheme.colors.textPrimary
            )
            Spacer(modifier = Modifier.height(BpkSpacing.Md))
            BpkText(
                text = "Flight Number: $flightNumber",
                style = BpkTheme.typography.heading4,
                color = BpkTheme.colors.textSecondary
            )
        }
    }
}

@Composable
fun DepartureCard(airportCode: String, departureTime: String, modifier: Modifier = Modifier) {
    BpkCard(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = BpkSpacing.Base),
        elevation = BpkCardElevation.Default
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BpkSpacing.Base)
        ) {
            BpkText(
                text = "Departure",
                style = BpkTheme.typography.heading1,
                color = BpkTheme.colors.textPrimary
            )
            Spacer(modifier = Modifier.height(BpkSpacing.Md))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BpkText(
                    text = airportCode,
                    style = BpkTheme.typography.heading2,
                    color = BpkTheme.colors.coreAccent
                )
                BpkText(
                    text = departureTime,
                    style = BpkTheme.typography.heading4,
                    color = BpkTheme.colors.textSecondary
                )
            }
        }
    }
}

@Composable
fun ArrivalCard(airportCode: String, arrivalTime: String, modifier: Modifier = Modifier) {
    BpkCard(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = BpkSpacing.Base),
        elevation = BpkCardElevation.Default
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(BpkSpacing.Base)
        ) {
            BpkText(
                text = "Arrival",
                style = BpkTheme.typography.heading1,
                color = BpkTheme.colors.textPrimary
            )
            Spacer(modifier = Modifier.height(BpkSpacing.Md))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                BpkText(
                    text = airportCode,
                    style = BpkTheme.typography.heading2,
                    color = BpkTheme.colors.coreAccent
                )
                BpkText(
                    text = arrivalTime,
                    style = BpkTheme.typography.heading4,
                    color = BpkTheme.colors.textSecondary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FlightInformationPreview() {
    FlightscryTheme {
        BpkTheme {
            FlightInformationScreen()
        }
    }
}