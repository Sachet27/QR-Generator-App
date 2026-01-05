package com.example.qrgeneratorscanner

import android.graphics.Bitmap
import android.graphics.BitmapShader
import com.google.zxing.BarcodeFormat
import com.google.zxing.EncodeHintType
import com.google.zxing.qrcode.QRCodeWriter
import androidx.core.graphics.createBitmap
import androidx.core.graphics.set

class QRGenerator{
    fun generateQR(text: String, size:Int= 512): Bitmap{
        val hints= mapOf(
            EncodeHintType.MARGIN to 1
        )

        val writer= QRCodeWriter()
        val bitMatrix= writer.encode(text, BarcodeFormat.QR_CODE, size, size, hints)

        val bitmap= createBitmap(size, size, Bitmap.Config.ARGB_8888)

        for(x in 0 until size){
            for(y in 0 until size){
                bitmap[x, y] = if (bitMatrix[x, y]) android.graphics.Color.BLACK
                else android.graphics.Color.WHITE
            }
        }
        return bitmap
    }
}