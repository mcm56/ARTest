package com.example.ar.model

import android.content.Context
import android.net.Uri

/**
 * 模型加载器
 */
class ModelLoader(private val context: Context) {

    /**
     * 从Assets加载模型
     */
    suspend fun loadModelFromAssets(modelPath: String): String {
        // 这里只需要返回模型路径，SceneView会自动加载
        return modelPath
    }

    /**
     * 从Uri加载模型
     */
    suspend fun loadModelFromUri(uri: Uri): String {
        // 返回URI字符串
        return uri.toString()
    }
}