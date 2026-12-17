package com.jhon.tatasurya

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.jhon.tatasurya.databinding.ItemBendaLangitBinding

/**
 * Penghubung antara data dan RecyclerView.
 * onItemClick adalah lambda yang dijalankan saat sebuah item ditekan.
 */
class ListBendaLangitAdapter(
    private val daftar: List<BendaLangit>,
    private val onItemClick: (BendaLangit) -> Unit
) : RecyclerView.Adapter<ListBendaLangitAdapter.ListViewHolder>() {

    // Menyimpan referensi view milik satu baris
    class ListViewHolder(val binding: ItemBendaLangitBinding) :
        RecyclerView.ViewHolder(binding.root)

    // Membuat tampilan baris baru dari item_benda_langit.xml
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return ListViewHolder(ItemBendaLangitBinding.inflate(inflater, parent, false))
    }

    // Mengisi baris dengan data sesuai posisinya
    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val benda = daftar[position]
        holder.binding.imgItemPhoto.setImageResource(benda.gambar)
        holder.binding.tvItemName.text = benda.nama
        holder.binding.tvItemType.text = benda.jenis
        holder.binding.tvItemSummary.text = benda.ringkasan
        holder.itemView.setOnClickListener { onItemClick(benda) }
    }

    override fun getItemCount(): Int = daftar.size
}
