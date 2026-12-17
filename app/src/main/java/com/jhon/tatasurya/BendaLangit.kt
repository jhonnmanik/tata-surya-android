package com.jhon.tatasurya

import android.os.Parcel
import android.os.Parcelable

/** Satu item pada list. Parcelable membuat objek ini bisa dikirim lewat Intent. */
data class BendaLangit(
    val nama: String,
    val jenis: String,
    val ringkasan: String,
    val deskripsi: String,
    val diameter: String,
    val jarak: String,
    val revolusi: String,
    val gambar: Int
) : Parcelable {

    // Membaca data. Urutannya harus sama dengan writeToParcel
    private constructor(parcel: Parcel) : this(
        parcel.readString().orEmpty(),
        parcel.readString().orEmpty(),
        parcel.readString().orEmpty(),
        parcel.readString().orEmpty(),
        parcel.readString().orEmpty(),
        parcel.readString().orEmpty(),
        parcel.readString().orEmpty(),
        parcel.readInt()
    )

    // Menulis data sebelum dikirim
    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeString(nama)
        dest.writeString(jenis)
        dest.writeString(ringkasan)
        dest.writeString(deskripsi)
        dest.writeString(diameter)
        dest.writeString(jarak)
        dest.writeString(revolusi)
        dest.writeInt(gambar)
    }

    override fun describeContents(): Int = 0

    companion object {
        @JvmField
        val CREATOR: Parcelable.Creator<BendaLangit> =
            object : Parcelable.Creator<BendaLangit> {
                override fun createFromParcel(source: Parcel): BendaLangit = BendaLangit(source)
                override fun newArray(size: Int): Array<BendaLangit?> = arrayOfNulls(size)
            }
    }
}