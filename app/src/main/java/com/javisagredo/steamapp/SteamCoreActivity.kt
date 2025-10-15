package com.javisagredo.steamapp

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.javisagredo.steamapp.GameAdapter
import com.javisagredo.steamapp.model.Game
import com.javisagredo.steamapp.model.SteamResponse
import com.javisagredo.steamapp.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SteamCoreActivity : AppCompatActivity() {

    private lateinit var editSteamId: EditText
    private lateinit var btnCargarDatos: MaterialButton
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: GameAdapter

    // 🔹 TEMPORAL: API Key hardcodeada para testing
    // REEMPLAZA "TU_API_KEY_REAL_AQUÍ" CON TU API KEY REAL DE STEAM
    private val apiKey = "26D25D513B7E69DDA14052DD6F7599AB"
    // private val apiKey = BuildConfig.STEAM_API_KEY // ← Comentada temporalmente

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_steam_core)

        // Manejo de bordes (edge-to-edge layout)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 🧩 Vincular elementos del layout
        editSteamId = findViewById(R.id.ed_steamid)
        btnCargarDatos = findViewById(R.id.btn_cargar_datos)
        recyclerView = findViewById(R.id.rv_ver_juegos)

        // 🧩 Configurar RecyclerView
        adapter = GameAdapter(emptyList())
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // 🔹 DEBUG: Verificar API Key al iniciar
        println("🔑 API Key hardcodeada - Length: ${apiKey.length}")
        println("🔑 API Key: ${if (apiKey.isNotEmpty() && apiKey != "TU_API_KEY_REAL_AQUÍ") "***${apiKey.takeLast(4)}" else "NO CONFIGURADA"}")

        // 🧩 Evento del botón
        btnCargarDatos.setOnClickListener {
            val steamId = editSteamId.text.toString().trim()

            if (steamId.isEmpty()) {
                Toast.makeText(this, "Por favor ingresa un SteamID válido", Toast.LENGTH_SHORT).show()
            } else if (apiKey == "TU_API_KEY_REAL_AQUÍ") {
                Toast.makeText(this, "❌ ERROR: Configura tu API Key en el código", Toast.LENGTH_LONG).show()
            } else {
                obtenerJuegos(steamId)
            }
        }
    }

    // 🧩 Función que llama a la API de Steam y actualiza la lista
    private fun obtenerJuegos(steamId: String) {
        // 🔹 DEBUG: Verificar qué está pasando
        println("🔄 Iniciando obtenerJuegos...")
        println("🔑 API Key length: ${apiKey.length}")
        println("🔑 API Key: ***${apiKey.takeLast(4)}") // Solo muestra últimos 4 caracteres
        println("🎮 SteamID: $steamId")

        RetrofitClient.instance.getOwnedGames(apiKey, steamId)
            .enqueue(object : Callback<SteamResponse> {
                override fun onResponse(call: Call<SteamResponse>, response: Response<SteamResponse>) {
                    println("📡 Código de respuesta HTTP: ${response.code()}")
                    println("📡 ¿Es exitosa?: ${response.isSuccessful}")
                    println("📡 Mensaje: ${response.message()}")

                    if (response.isSuccessful) {
                        val games: List<Game> = response.body()?.response?.games ?: emptyList()
                        println("🎮 Juegos encontrados: ${games.size}")

                        if (games.isEmpty()) {
                            Toast.makeText(
                                this@SteamCoreActivity,
                                "No se encontraron juegos o el perfil es privado.",
                                Toast.LENGTH_LONG
                            ).show()
                        } else {
                            adapter.updateData(games)
                            Toast.makeText(
                                this@SteamCoreActivity,
                                "✅ ${games.size} juegos cargados!",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    } else {
                        when (response.code()) {
                            401 -> {
                                Toast.makeText(
                                    this@SteamCoreActivity,
                                    "ERROR 401: API Key inválida. Verifica que sea correcta",
                                    Toast.LENGTH_LONG
                                ).show()
                                println("❌ API Key rechazada por Steam")
                            }
                            403 -> Toast.makeText(
                                this@SteamCoreActivity,
                                "ERROR 403: Perfil privado o acceso denegado",
                                Toast.LENGTH_LONG
                            ).show()
                            500 -> Toast.makeText(
                                this@SteamCoreActivity,
                                "ERROR 500: Problema del servidor de Steam",
                                Toast.LENGTH_LONG
                            ).show()
                            else -> Toast.makeText(
                                this@SteamCoreActivity,
                                "Error del servidor: ${response.code()}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }

                override fun onFailure(call: Call<SteamResponse>, t: Throwable) {
                    println("❌ Error de conexión: ${t.message}")
                    Toast.makeText(
                        this@SteamCoreActivity,
                        "Error de conexión: ${t.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
    }
}