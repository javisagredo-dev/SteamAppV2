package com.javisagredo.steamapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SteamLoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_steam_login)

        val edUsername: EditText = findViewById(R.id.ed_username)
        val edPassword: EditText = findViewById(R.id.ed_password)
        val btnLogin: Button = findViewById(R.id.btn_inicio_sesion)

        var userMail = "user@gmail.com"
        var userPass = "steam123"

        btnLogin.setOnClickListener {

            if(edUsername.text.toString() == userMail &&
                edPassword.text.toString() == userPass) {
             val nuevaVentanaCore = Intent(this, SteamCoreActivity::class.java)
             startActivity(nuevaVentanaCore)
                Toast.makeText(this, "Login exitoso", Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(this, "Login fallido", Toast.LENGTH_SHORT).show();
            }
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}