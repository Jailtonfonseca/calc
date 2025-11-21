package com.calculadorasimples.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.calculadorasimples.app.ui.theme.CalculadoraSimplesTheme
import com.google.firebase.analytics.FirebaseAnalytics

class MainActivity : ComponentActivity() {

    private var firebaseAnalytics: FirebaseAnalytics? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize Firebase Analytics
        // Note: This will only work fully once google-services.json is added
        try {
            firebaseAnalytics = FirebaseAnalytics.getInstance(this)
        } catch (e: Exception) {
            // Log or handle exception if Firebase is not initialized (e.g. missing json)
            // For now, we proceed without crashing.
        }

        setContent {
            CalculadoraSimplesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    val viewModel = viewModel<CalculatorViewModel>()
                    val state by viewModel.state.collectAsState()

                    CalculatorScreen(
                        state = state,
                        onAction = viewModel::onAction,
                        analytics = firebaseAnalytics
                    )
                }
            }
        }
    }
}
