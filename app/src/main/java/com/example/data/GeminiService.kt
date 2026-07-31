package com.example.data

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object GeminiService {
    private const val TAG = "GeminiService"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent"

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    /**
     * Checks if the Gemini API Key is configured and valid.
     */
    fun isApiKeyAvailable(): Boolean {
        val key = BuildConfig.GEMINI_API_KEY
        return !key.isNullOrEmpty() && key != "MY_GEMINI_API_KEY" && key != "PLACEHOLDER"
    }

    /**
     * General text generation.
     */
    suspend fun generateText(prompt: String, systemInstruction: String? = null): String = withContext(Dispatchers.IO) {
        if (!isApiKeyAvailable()) {
            return@withContext "API_KEY_MISSING"
        }

        val apiKey = BuildConfig.GEMINI_API_KEY
        val url = "$BASE_URL?key=$apiKey"

        try {
            // Build requested payload using JSON library
            val requestJson = JSONObject()
            
            // Contents
            val contentsArray = JSONArray()
            val contentObj = JSONObject()
            val partsArray = JSONArray()
            val partObj = JSONObject()
            partObj.put("text", prompt)
            partsArray.put(partObj)
            contentObj.put("parts", partsArray)
            contentsArray.put(contentObj)
            requestJson.put("contents", contentsArray)

            // System Instruction if provided
            if (!systemInstruction.isNullOrEmpty()) {
                val systemInstructionObj = JSONObject()
                val systemPartsArray = JSONArray()
                val systemPartObj = JSONObject()
                systemPartObj.put("text", systemInstruction)
                systemPartsArray.put(systemPartObj)
                systemInstructionObj.put("parts", systemPartsArray)
                requestJson.put("systemInstruction", systemInstructionObj)
            }

            // Generation config
            val configObj = JSONObject()
            configObj.put("temperature", 0.7)
            requestJson.put("generationConfig", configObj)

            val requestBody = requestJson.toString().toRequestBody("application/json; charset=utf-8".toMediaType())
            val request = Request.Builder()
                .url(url)
                .post(requestBody)
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    val errorBody = response.body?.string() ?: ""
                    Log.e(TAG, "Request failed: ${response.code} - $errorBody")
                    return@withContext "ERROR: HTTP ${response.code}"
                }

                val responseBody = response.body?.string()
                if (responseBody.isNullOrEmpty()) {
                    return@withContext "ERROR: Empty response"
                }

                val responseJson = JSONObject(responseBody)
                val candidates = responseJson.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val firstCandidate = candidates.getJSONObject(0)
                    val content = firstCandidate.optJSONObject("content")
                    if (content != null) {
                        val parts = content.optJSONArray("parts")
                        if (parts != null && parts.length() > 0) {
                            return@withContext parts.getJSONObject(0).optString("text", "")
                        }
                    }
                }
                return@withContext "ERROR: No text found in candidates"
            }
        } catch (e: Exception) {
            Log.e(TAG, "Exception during generation", e)
            return@withContext "ERROR: ${e.localizedMessage}"
        }
    }

    /**
     * Generates a Bible chapter in structured JSON format: List of { "number": X, "text": "Y" }
     */
    suspend fun generateBibleChapterJson(book: String, chapter: Int): String? {
        val prompt = """
            Gere o texto completo do livro '$book', capítulo $chapter, na versão bíblica King James em Português.
            Retorne o resultado estritamente no formato JSON abaixo, sem formatação markdown (como ```json) ou qualquer outro texto explicativo:
            [
              {"number": 1, "text": "Texto do versículo 1..."},
              {"number": 2, "text": "Texto do versículo 2..."}
            ]
        """.trimIndent()

        val systemInstruction = "Você é um especialista teólogo e tradutor da Bíblia King James que retorna estritamente JSON sem blocos de código."
        
        val result = generateText(prompt, systemInstruction)
        if (result.startsWith("ERROR") || result == "API_KEY_MISSING") {
            return null
        }

        // Clean the markdown blocks if the model ignored system instructions
        var cleanResult = result.trim()
        if (cleanResult.startsWith("```")) {
            cleanResult = cleanResult.replace("```json", "").replace("```", "").trim()
        }
        return cleanResult
    }
}
