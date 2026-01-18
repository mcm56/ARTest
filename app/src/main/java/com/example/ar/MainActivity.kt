package com.example.ar

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.ar.core.ArCoreApk

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ARHomeScreen()
            }
        }
    }
}

@Composable
fun ARHomeScreen() {
    val context = LocalContext.current
    val arSupported = remember { checkARSupport(context) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "AR知识空间",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = if (arSupported) {
                    "设备支持AR功能，可以体验3D模型"
                } else {
                    "设备可能不支持AR，部分功能受限"
                },
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.secondary
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = {
                    // 启动AR Activity
                    context.startActivity(Intent(context, ARActivity::class.java))
                },
                enabled = arSupported,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = if (arSupported) "启动AR相机" else "设备不支持AR")
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = {
                    // TODO: 打开模型库或展示3D模型查看器
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "浏览3D模型库")
            }

            if (!arSupported) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "提示：如需使用AR功能，请确保设备支持ARCore",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

fun checkARSupport(context: Context): Boolean {
    return try {
        val availability = ArCoreApk.getInstance().checkAvailability(context)
        // 直接使用 availability 的 isSupported 属性
        availability.isSupported
    } catch (e: Exception) {
        false
    }
}