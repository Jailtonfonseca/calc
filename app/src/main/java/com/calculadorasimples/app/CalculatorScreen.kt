package com.calculadorasimples.app

import android.os.Bundle
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.calculadorasimples.app.ui.theme.ButtonFunctionBackground
import com.calculadorasimples.app.ui.theme.ButtonNumberBackground
import com.calculadorasimples.app.ui.theme.ButtonOperationBackground
import com.calculadorasimples.app.ui.theme.CalculatorBackground
import com.calculadorasimples.app.ui.theme.TextGray
import com.calculadorasimples.app.ui.theme.TextWhite
import com.google.firebase.analytics.FirebaseAnalytics

@Composable
fun CalculatorScreen(
    state: CalculatorState,
    onAction: (CalculatorAction) -> Unit,
    analytics: FirebaseAnalytics? // Pass analytics to log events
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CalculatorBackground)
            .padding(16.dp)
    ) {
        // Display Area (Weight 1)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = state.ongoingExpression,
                style = MaterialTheme.typography.displayMedium,
                color = TextGray,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = state.result,
                style = MaterialTheme.typography.displayLarge,
                color = TextWhite,
                textAlign = TextAlign.End,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Keyboard Area (Weight 2)
        Column(
            modifier = Modifier
                .weight(2f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Row 1
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    symbol = "AC",
                    modifier = Modifier
                        .aspectRatio(2f)
                        .weight(2f),
                    color = ButtonFunctionBackground,
                    onClick = {
                        onAction(CalculatorAction.Clear)
                        logEvent(analytics, "clear_click", null)
                    }
                )
                CalculatorButton(
                    symbol = "DEL",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonFunctionBackground,
                    onClick = {
                        onAction(CalculatorAction.Delete)
                        logEvent(analytics, "delete_click", null)
                    }
                )
                CalculatorButton(
                    symbol = "/",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonOperationBackground,
                    onClick = {
                        onAction(CalculatorAction.Operation(CalculatorOperation.DIVIDE))
                        logEvent(analytics, "operation_click", "divide")
                    }
                )
            }

            // Row 2
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    symbol = "7",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Number(7))
                        logEvent(analytics, "number_click", "7")
                    }
                )
                CalculatorButton(
                    symbol = "8",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Number(8))
                        logEvent(analytics, "number_click", "8")
                    }
                )
                CalculatorButton(
                    symbol = "9",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Number(9))
                        logEvent(analytics, "number_click", "9")
                    }
                )
                CalculatorButton(
                    symbol = "*",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonOperationBackground,
                    onClick = {
                        onAction(CalculatorAction.Operation(CalculatorOperation.MULTIPLY))
                        logEvent(analytics, "operation_click", "multiply")
                    }
                )
            }

            // Row 3
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    symbol = "4",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Number(4))
                        logEvent(analytics, "number_click", "4")
                    }
                )
                CalculatorButton(
                    symbol = "5",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Number(5))
                        logEvent(analytics, "number_click", "5")
                    }
                )
                CalculatorButton(
                    symbol = "6",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Number(6))
                        logEvent(analytics, "number_click", "6")
                    }
                )
                CalculatorButton(
                    symbol = "-",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonOperationBackground,
                    onClick = {
                        onAction(CalculatorAction.Operation(CalculatorOperation.SUBTRACT))
                        logEvent(analytics, "operation_click", "subtract")
                    }
                )
            }

            // Row 4
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    symbol = "1",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Number(1))
                        logEvent(analytics, "number_click", "1")
                    }
                )
                CalculatorButton(
                    symbol = "2",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Number(2))
                        logEvent(analytics, "number_click", "2")
                    }
                )
                CalculatorButton(
                    symbol = "3",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Number(3))
                        logEvent(analytics, "number_click", "3")
                    }
                )
                CalculatorButton(
                    symbol = "+",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonOperationBackground,
                    onClick = {
                        onAction(CalculatorAction.Operation(CalculatorOperation.ADD))
                        logEvent(analytics, "operation_click", "add")
                    }
                )
            }

            // Row 5
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CalculatorButton(
                    symbol = "0",
                    modifier = Modifier
                        .aspectRatio(2f)
                        .weight(2f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Number(0))
                        logEvent(analytics, "number_click", "0")
                    }
                )
                CalculatorButton(
                    symbol = ".",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonNumberBackground,
                    onClick = {
                        onAction(CalculatorAction.Decimal)
                        logEvent(analytics, "number_click", "decimal")
                    }
                )
                CalculatorButton(
                    symbol = "=",
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    color = ButtonOperationBackground,
                    onClick = {
                        onAction(CalculatorAction.Calculate)
                        logEvent(analytics, "calculate_click", null)
                    }
                )
            }
        }
    }
}

@Composable
fun CalculatorButton(
    symbol: String,
    modifier: Modifier = Modifier,
    color: Color,
    onClick: () -> Unit
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .clip(CircleShape)
            .background(color)
            .clickable { onClick() }
    ) {
        Text(
            text = symbol,
            fontSize = 36.sp,
            color = TextWhite
        )
    }
}

// Analytics Helper
fun logEvent(analytics: FirebaseAnalytics?, eventName: String, paramValue: String?) {
    val bundle = Bundle()
    if (paramValue != null) {
        bundle.putString(FirebaseAnalytics.Param.ITEM_ID, paramValue)
    }
    analytics?.logEvent(eventName, bundle)
}
