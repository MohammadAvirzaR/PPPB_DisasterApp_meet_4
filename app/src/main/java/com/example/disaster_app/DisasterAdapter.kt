package com.example.disaster_app

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.disaster_app.databinding.ItemDisasterBinding

//class untuk mengatur tampilan data dari activity ke UI

typealias OnClickDisaster = (Disaster) -> Unit
class DisasterAdapter(private val listDisaster: List<Disaster>,private val onClickDisaster:OnClickDisaster) : RecyclerView.Adapter<DisasterAdapter.ItemDisasterViewHolder>() {
    inner class ItemDisasterViewHolder(private val binding: ItemDisasterBinding):
            RecyclerView.ViewHolder(binding.root){

        fun bind(data: Disaster){
            with(binding){
                txtDisasterApp.setText(data.name)
                txtDisasterType.setText(data.type)
                txtLocation.setText(data.location)
                itemView.setOnClickListener {
                    onClickDisaster(data)
                }
            }

        }

            }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemDisasterViewHolder {
        val binding = ItemDisasterBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return ItemDisasterViewHolder(binding)

    }

    override fun onBindViewHolder(holder: ItemDisasterViewHolder, position: Int) {
        holder.bind(listDisaster[position])
    }

    override fun getItemCount(): Int {
        return listDisaster.count()
    }
}