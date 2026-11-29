package com.example.vexe_23115141122108

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.vexe_23115141122108.databinding.ActivityMainBinding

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
        val trimmed = text.chuanHoaTen_2108()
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
class MainActivity : AppCompatActivity() {

    private lateinit var b: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        // 1. NÚT LƯU CHÍNH (btnLuu2108)
        b.btnLuu.setOnClickListener {
            b.edtTen.error = null
            b.edtSoLuong.error = null
            b.edtDonGia.error = null
            b.tvKetQua.text = ""

            var hopLe = true

            // Ô 1: Tên (ten)
            val ten = Logic_2108.kiemTraTen_2108(b.edtTen.text.toString(), min = 2, max = 30)
            if (ten == null) {
                b.edtTen.error = "Tên phải từ 2 đến 30 ký tự"
                if (hopLe) b.edtTen.requestFocus()
                hopLe = false
            }

            // Ô 2: Số lượng (soLuong)
            val soLuong = Logic_2108.docSoLuong_2108(b.edtSoLuong.text.toString(), min = 1, max = 10)
            if (soLuong == null) {
                b.edtSoLuong.error = "Số lượng phải từ 1 đến 10 vé"
                if (hopLe) b.edtSoLuong.requestFocus()
                hopLe = false
            }

            // Ô 3: Đơn giá (donGia)
            val donGia = Logic_2108.docDonGia_2108(b.edtDonGia.text.toString(), min = 1.0, max = 1_000_000.0)
            if (donGia == null) {
                b.edtDonGia.error = "Giá tiền phải lớn hơn 0"
                if (hopLe) b.edtDonGia.requestFocus()
                hopLe = false
            }
            // NẾU CÓ BẤT KỲ Ô NÀO LỖI HOẶC NULL THÌ DỪNG
            if (!hopLe || ten == null || soLuong == null || donGia == null) {
                return@setOnClickListener
            }

            // (Commit 4 c4save sẽ dán tiếp ngay tại đây)
            val ma = Logic_2108.sinhMa("VE")
            val tong = Logic_2108.tinhTongTien_2108(soLuong, donGia)
            b.tvKetQua.text = Logic_2108.dinhDangTien_2108(ma, ten, soLuong, donGia, tong)
            Toast.makeText(this, "Đã lưu $ma", Toast.LENGTH_SHORT).show()

        }
        // 3. NÚT XÓA FORM (btnXoa2108)
        b.btnXoa.setOnClickListener {
             b.edtTen.text?.clear()
             b.edtSoLuong.text?.clear()
             b.edtDonGia.text?.clear()
             b.edtTen.error = null
             b.edtSoLuong.error = null
             b.edtDonGia.error = null
             b.tvKetQua.text = ""
             b.edtTen.requestFocus()
             Toast.makeText(this, "Đã xóa sạch form!",Toast.LENGTH_SHORT).show()
        }
    }
}

