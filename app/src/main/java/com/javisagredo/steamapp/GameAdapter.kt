package com.javisagredo.steamapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.javisagredo.steamapp.R
import com.javisagredo.steamapp.model.Game

class GameAdapter(private var games: List<Game>) :
    RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    class GameViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val gameName: TextView = itemView.findViewById(R.id.tvGameName)
        val playtime: TextView = itemView.findViewById(R.id.tvPlaytime)
        val gameImage: ImageView = itemView.findViewById(R.id.ivGameImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game, parent, false)
        return GameViewHolder(view)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val game = games[position]

        holder.gameName.text = game.name

        // 🕐 CONVERSIÓN INTELIGENTE MINUTOS → HORAS
        val minutosTotales = game.playtime_forever

        holder.playtime.text = when {
            minutosTotales < 60 -> "$minutosTotales minutos"
            minutosTotales % 60 == 0 -> "${minutosTotales / 60} horas"
            else -> "%.1f horas".format(minutosTotales / 60.0)
        }

        // Cargar imagen del juego
        val imageUrl = "https://cdn.cloudflare.steamstatic.com/steam/apps/${game.appid}/header.jpg"

        Glide.with(holder.itemView.context)
            .load(imageUrl)
            .into(holder.gameImage)
    }

    override fun getItemCount(): Int = games.size

    fun updateData(newGames: List<Game>) {
        this.games = newGames
        notifyDataSetChanged()
    }
}
