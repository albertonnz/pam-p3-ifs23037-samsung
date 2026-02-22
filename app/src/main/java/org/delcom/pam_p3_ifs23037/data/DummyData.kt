package org.delcom.pam_p3_ifs23037.data

import org.delcom.pam_p3_ifs23037.R

object DummyData {

    fun getPhonesData(): List<PhoneData> {
        return listOf(

            PhoneData(
                nama = "Samsung Galaxy S24 Ultra",
                gambar = R.drawable.img_24ultra,
                deskripsi = "Flagship terbaru Samsung dengan desain premium dan performa tinggi.",
                spesifikasi = "Snapdragon 8 Gen 3 | 12GB RAM | 256GB | Kamera 200MP",
                harga = "Rp 21.999.000"
            ),

            PhoneData(
                nama = "Samsung Galaxy S24",
                gambar = R.drawable.img_24,
                deskripsi = "Versi standar dari seri S24 dengan performa flagship.",
                spesifikasi = "Exynos 2400 | 8GB RAM | 256GB | Kamera 50MP",
                harga = "Rp 13.999.000"
            ),

            PhoneData(
                nama = "Samsung Galaxy S24 FE",
                gambar = R.drawable.img_24fe,
                deskripsi = "Fan Edition dengan harga lebih terjangkau namun tetap bertenaga.",
                spesifikasi = "Exynos 2200 | 8GB RAM | 256GB | Kamera 50MP",
                harga = "Rp 9.999.000"
            ),

            PhoneData(
                nama = "Samsung Galaxy Z Fold5",
                gambar = R.drawable.img_fold7,
                deskripsi = "Smartphone lipat premium dengan layar besar seperti tablet.",
                spesifikasi = "Snapdragon 8 Gen 2 | 12GB RAM | 512GB | Foldable AMOLED",
                harga = "Rp 24.999.000"
            ),

            PhoneData(
                nama = "Samsung Galaxy Z Flip5",
                gambar = R.drawable.img_flip7,
                deskripsi = "HP lipat stylish dengan desain compact.",
                spesifikasi = "Snapdragon 8 Gen 2 | 8GB RAM | 256GB",
                harga = "Rp 15.999.000"
            ),

            PhoneData(
                nama = "Samsung Galaxy A55",
                gambar = R.drawable.img_a55,
                deskripsi = "HP kelas menengah dengan desain premium dan performa stabil.",
                spesifikasi = "Exynos 1480 | 8GB RAM | 256GB",
                harga = "Rp 6.499.000"
            ),

            PhoneData(
                nama = "Samsung Galaxy A35",
                gambar = R.drawable.img_a35,
                deskripsi = "Mid-range dengan harga terjangkau dan fitur lengkap.",
                spesifikasi = "Exynos 1380 | 8GB RAM | 128GB",
                harga = "Rp 4.999.000"
            ),

            PhoneData(
                nama = "Samsung Galaxy A15",
                gambar = R.drawable.img_a15,
                deskripsi = "HP entry-level dengan harga ekonomis.",
                spesifikasi = "Helio G99 | 4GB RAM | 128GB",
                harga = "Rp 2.199.000"
            )
        )
    }
}