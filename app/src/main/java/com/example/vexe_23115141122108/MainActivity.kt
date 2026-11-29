package com.example.vexe_23115141122108

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

data class Vexe_2108(
    val ma_2108: String,
    val ten_2108: String,
    val soLuong_2108: Int,
    val donGia_2108: Double,
    val tongTien_2108: Double
)

fun String.chuanHoaTen_2108(): String = this.trim()
    .split("\\s+".toRegex())
    .joinToString(" ") { it.lowercase().replaceFirstChar(Char::uppercase) }

object Logic_2108 {
    private var stt2108 = 1

    fun sinhMa(tienTo: String = "VE"): String = "${tienTo}%02d2108".format(stt2108++)

    fun kiemTraTen_2108(text: String, min: Int = 2, max: Int = 30): String? {
        val trimmed = text.trim()
        return if (trimmed.length !in min..max) null else trimmed
    }

    fun docSoLuong_2108(text: String, min: Int = 1, max: Int = 10): Int? {
        val so = text.trim().toIntOrNull() ?: return null
        return if (so !in min..max) null else so
    }

    fun docDonGia_2108(text: String, min: Double = 1.0, max: Double = 100_000_000.0): Double? {
        val so = text.trim().toDoubleOrNull() ?: return null
        return if (so !in min..max) null else so
    }

    fun tinhTongTien_2108(soLuong: Int, donGia: Double): Double {
        val tongtien = soLuong * donGia
        return tongtien
    }

    fun dinhDangTien_2108(ma: String, ten: String, soLuong: Int, donGia: Double, tong: Double): String {
        return "Thành công: $ma | $ten | $soLuong lượt | Tổng: %,.0f đ".format(tong)
    }
}

