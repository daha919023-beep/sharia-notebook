package com.sharia.notebook

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("sharia_notes", Context.MODE_PRIVATE)

        val scroll = ScrollView(this)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutDirection = View.LAYOUT_DIRECTION_RTL
            setPadding(40, 60, 40, 40)
        }

        val title = TextView(this).apply {
            text = "كشكول محاضرات الشريعة الإسلامية"
            textSize = 22f
            setPadding(0, 0, 0, 30)
        }

        val input = EditText(this).apply {
            hint = "اكتب ملاحظات المحاضرة هنا..."
            minLines = 6
            setText(prefs.getString("saved_note", ""))
        }

        val saveBtn = Button(this).apply {
            text = "حفظ على الهاتف"
            setOnClickListener {
                prefs.edit().putString("saved_note", input.text.toString()).apply()
                Toast.makeText(this@MainActivity, "تم الحفظ بدون إنترنت", Toast.LENGTH_SHORT).show()
            }
        }

        layout.addView(title)
        layout.addView(input)
        layout.addView(saveBtn)
        scroll.addView(layout)
        setContentView(scroll)
    }
}
