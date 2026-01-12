package com.example.ceng443_final

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ceng443_final.data.entity.ParticipantEntity
import com.example.ceng443_final.databinding.ItemParticipantBinding

class ParticipantAdapter(
    private val list: List<ParticipantEntity>
) : RecyclerView.Adapter<ParticipantAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemParticipantBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemParticipantBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.binding.tvName.text = item.fullName
        holder.binding.tvTitle.text = item.title
        holder.binding.tvId.text = "ID: ${item.userId}"
    }

    override fun getItemCount(): Int = list.size
}
