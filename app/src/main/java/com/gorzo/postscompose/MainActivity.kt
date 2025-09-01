package com.gorzo.postscompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.gorzo.postscompose.screen.PostsScreen
import com.gorzo.postscompose.ui.theme.PostsComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) { // Line 14
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PostsComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PostsScreen(innerPadding)
                }
            }
        }
    }
}

