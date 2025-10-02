package com.sbz.jetpackcomposebasics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.sbz.jetpackcomposebasics._2_fundamental_concepts.AccessCustomColorResource
import com.sbz.jetpackcomposebasics._2_fundamental_concepts.AccessImageResources
import com.sbz.jetpackcomposebasics._2_fundamental_concepts.AccessStringResource
import com.sbz.jetpackcomposebasics._2_fundamental_concepts.HelloJetpackCompose
import com.sbz.jetpackcomposebasics.ui.theme.JetpackComposeBasicsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeBasicsTheme {
//                HelloJetpackCompose()
//                AccessStringResource()
//                AccessCustomColorResource()
                AccessImageResources()
            }
        }
    }
}
