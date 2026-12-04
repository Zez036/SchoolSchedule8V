package ru.school.schedule8v

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    var selected = 0
    lateinit var body: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = 1
            setPadding(16, 20, 16, 16)
            setBackgroundColor(Color.rgb(16, 17, 22))
        }

        root.addView(TextView(this).apply {
            text = "📚 Моё расписание"
            textSize = 24f
            setTextColor(Color.WHITE)
        })

        root.addView(TextView(this).apply {
            text = "8В · каждую неделю"
            textSize = 14f
            setTextColor(Color.LTGRAY)
        })

        val tabs = LinearLayout(this).apply {
            gravity = Gravity.CENTER
        }

        listOf("Пн", "Вт", "Ср", "Чт", "Пт").forEachIndexed { i, s ->
            tabs.addView(Button(this).apply {
                text = s
                textSize = 11f
                setOnClickListener {
                    selected = i
                    render()
                }
            }, LinearLayout.LayoutParams(0, -2, 1f))
        }

        root.addView(tabs)

        body = LinearLayout(this).apply {
            orientation = 1
        }

        root.addView(
            ScrollView(this).apply {
                addView(body)
            },
            LinearLayout.LayoutParams(-1, 0, 1f)
        )

        setContentView(root)
        render()
    }

    fun render() {
        body.removeAllViews()
        val d = Data.days[selected]

        body.addView(TextView(this).apply {
            text = d.name
            textSize = 20f
            setTextColor(0xFF78AAFF.toInt())
        })

        d.lessons.forEachIndexed { i, l ->
            body.addView(TextView(this).apply {
                text = "${i + 1}. ${l.subject}\n${l.time}"
                textSize = 16f
                setTextColor(Color.WHITE)
                setPadding(12, 14, 12, 14)
                setBackgroundColor(0xFF1B1D24.toInt())
            }, LinearLayout.LayoutParams(-1, -2).apply {
                bottomMargin = 8
            })
        }
    }
}
