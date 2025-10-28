package com.example.gestion_de_stock_pour_une_ibrairie


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

import com.example.gestion_de_stock_pour_une_librairie.R


class AdapterLivres(
    private val livres: MutableList<Livre>,
    private val onItemClick: (Livre) -> Unit
) : RecyclerView.Adapter<AdapterLivres.LivreViewHolder>() {

    inner class LivreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivLivre: ImageView = itemView.findViewById(R.id.ivLivre)
        val tvTitre: TextView = itemView.findViewById(R.id.tvTitre)
        val tvPrix: TextView = itemView.findViewById(R.id.tvPrix)
        val cbDisponible: CheckBox = itemView.findViewById(R.id.cbDisponible)

        fun bind(livre: Livre) {
            tvTitre.text = livre.titre
            tvPrix.text = "${livre.prix} DH"
            cbDisponible.isChecked = livre.disponible


            // Gérer le clic sur l'élément
            itemView.setOnClickListener {
                onItemClick(livre)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LivreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.livre_item, parent, false)
        return LivreViewHolder(view)
    }

    override fun onBindViewHolder(holder: LivreViewHolder, position: Int) {
        holder.bind(livres[position])
    }

    override fun getItemCount(): Int = livres.size

    fun ajouterLivre(livre: Livre) {
        livres.add(livre)
        notifyItemInserted(livres.size - 1)
    }
}