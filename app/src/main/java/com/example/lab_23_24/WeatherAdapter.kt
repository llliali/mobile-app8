package com.example.lab_23_24

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class WeatherAdapter(private val context: Context) : 
    ListAdapter<ForecastItem, RecyclerView.ViewHolder>(WeatherDiffCallback()) {

    companion object {
        private const val TYPE_HOT = 1
        private const val TYPE_COLD = 2
    }

    override fun getItemViewType(position: Int): Int {
        val item = getItem(position)
        return if (item.main.temp >= 0) TYPE_HOT else TYPE_COLD
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_HOT) {
            val view = LayoutInflater.from(context).inflate(R.layout.item_hot, parent, false)
            ViewHolderHot(view)
        } else {
            val view = LayoutInflater.from(context).inflate(R.layout.item_cold, parent, false)
            ViewHolderCold(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        val tempString = "${item.main.temp.toInt()}°C"
        val iconUrl = "https://openweathermap.org/img/wn/${item.weather[0].icon}@2x.png"

        if (holder is ViewHolderHot) {
            holder.tvTemp.text = tempString
            holder.tvDate.text = item.dtTxt
            holder.tvDesc.text = item.weather[0].description
            Glide.with(context).load(iconUrl).into(holder.ivIcon)
        } else if (holder is ViewHolderCold) {
            holder.tvTemp.text = tempString
            holder.tvDate.text = item.dtTxt
            holder.tvDesc.text = item.weather[0].description
            Glide.with(context).load(iconUrl).into(holder.ivIcon)
        }
    }

    class ViewHolderHot(view: View) : RecyclerView.ViewHolder(view) {
        val tvTemp: TextView = view.findViewById(R.id.tv_temp)
        val tvDate: TextView = view.findViewById(R.id.tv_date)
        val tvDesc: TextView = view.findViewById(R.id.tv_desc)
        val ivIcon: ImageView = view.findViewById(R.id.iv_weather_icon)
    }

    class ViewHolderCold(view: View) : RecyclerView.ViewHolder(view) {
        val tvTemp: TextView = view.findViewById(R.id.tv_temp)
        val tvDate: TextView = view.findViewById(R.id.tv_date)
        val tvDesc: TextView = view.findViewById(R.id.tv_desc)
        val ivIcon: ImageView = view.findViewById(R.id.iv_weather_icon)
    }

    class WeatherDiffCallback : DiffUtil.ItemCallback<ForecastItem>() {
        override fun areItemsTheSame(oldItem: ForecastItem, newItem: ForecastItem): Boolean {
            return oldItem.dt == newItem.dt
        }
        override fun areContentsTheSame(oldItem: ForecastItem, newItem: ForecastItem): Boolean {
            return oldItem == newItem
        }
    }
}

