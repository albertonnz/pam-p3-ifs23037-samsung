package org.delcom.pam_p3_ifs23037

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.delcom.pam_p3_ifs23037.ui.UIApp
import org.delcom.pam_p3_ifs23037.ui.theme.SamsungTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            SamsungTheme(
                darkTheme = false,      // Default light (bisa true kalau mau)
                dynamicColor = false    // Supaya tetap pakai brand Samsung Blue
            ) {
                UIApp()
            }
        }
    }
}