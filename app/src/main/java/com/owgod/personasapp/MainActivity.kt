package com.owgod.personasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.owgod.personasapp.ui.PersonasApp
import com.owgod.personasapp.ui.theme.PersonasAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PersonasAppTheme {
                PersonasApp()
            }
        }
    }
}
