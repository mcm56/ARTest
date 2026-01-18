package com.example.ar

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.ar.core.ArCoreApk
import io.github.sceneview.ar.ARSceneView

class ARActivity : AppCompatActivity() {

    private lateinit var arSceneView: ARSceneView
    private val viewModel: ARViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ar)

        findViewById<android.widget.Button>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<android.widget.Button>(R.id.btnSelectModel).setOnClickListener {
            showModelSelectionDialog()
        }

        if (!checkAndSetupAR()) {
            return
        }

        arSceneView = findViewById(R.id.arSceneView)

        setupARScene()
    }

    private fun checkAndSetupAR(): Boolean {
        return try {
            val availability = ArCoreApk.getInstance().checkAvailability(this)

            when {
                availability.isSupported -> true
                availability.isTransient -> {
                    Toast.makeText(this, "正在检查AR可用性...", Toast.LENGTH_SHORT).show()
                    false
                }
                else -> {
                    showNotSupportedDialog()
                    false
                }
            }
        } catch (e: Exception) {
            showNotSupportedDialog()
            false
        }
    }

    private fun setupARScene() {
        arSceneView.apply {
            onSessionCreated = { session ->
                runOnUiThread {
                    Toast.makeText(
                        this@ARActivity,
                        "AR会话已创建，请移动设备扫描平面",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private fun showModelSelectionDialog() {
        val models = ARConfig.getDefaultModels()

        val modelNames = models.map { it.name }.toTypedArray()

        AlertDialog.Builder(this)
            .setTitle("选择模型")
            .setItems(modelNames) { dialog, which ->
                val selectedModel = models[which]
                viewModel.selectModel(selectedModel)
                Toast.makeText(this, "已选择: ${selectedModel.name}", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("取消", null)
            .show()
    }

    private fun showNotSupportedDialog() {
        AlertDialog.Builder(this)
            .setTitle("设备不支持")
            .setMessage("您的设备不支持AR功能")
            .setPositiveButton("确定") { dialog, which ->
                finish()
            }
            .setCancelable(false)
            .show()
    }

    // 简单化处理，只保留 Activity 生命周期的基本调用
    override fun onResume() {
        super.onResume()
        // SceneView 可能已经处理了 resume
    }

    override fun onPause() {
        super.onPause()
        // SceneView 可能已经处理了 pause
    }

    override fun onDestroy() {
        super.onDestroy()
        // SceneView 可能已经处理了 destroy
    }
}