package com.example.offlinerecords.ui

import android.view.*
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.offlinerecords.R
import com.example.offlinerecords.data.local.RecordEntity
import android.graphics.Color
import java.text.SimpleDateFormat
import java.util.*


class RecordAdapter(private var list: List<RecordEntity>) :
    RecyclerView.Adapter<RecordAdapter.ViewHolder>() {

    fun updateData(newList: List<RecordEntity>) {
        list = newList
        notifyDataSetChanged()
    }

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.txtTitle)
        val body: TextView = view.findViewById(R.id.txtBody)
        val time: TextView = view.findViewById(R.id.txtTime)
        val status: TextView = view.findViewById(R.id.txtStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_record, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.title.text = item.title
        holder.body.text = item.body

        val dateFormat =
            SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
        holder.time.text = dateFormat.format(Date(item.timestamp))

        if (item.isSynced) {
            holder.status.text = "Synced"
            holder.status.setTextColor(Color.GREEN)
        } else {
            holder.status.text = "Not Synced"
            holder.status.setTextColor(Color.RED)
        }
    }

}
