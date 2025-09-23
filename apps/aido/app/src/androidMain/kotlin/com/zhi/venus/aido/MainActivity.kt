package com.zhi.venus.aido

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.zhi.venus.log.logger

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val logger2 = logger("MainActivity")
        Log.e("MainActivity", "HELLO native")
        logger2.error { "HELLO loggger2 error" }
        logger2.info { "HELLO logger2 info ${123}" }
        logger.info { "HELLO logger ${234}" }

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}
