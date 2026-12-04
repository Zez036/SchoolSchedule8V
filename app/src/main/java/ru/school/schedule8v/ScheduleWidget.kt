package ru.school.schedule8v

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.util.Calendar

class ScheduleWidget : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        manager: AppWidgetManager,
        ids: IntArray
    ) {
        val dayIndex = when (Calendar.getInstance().get(Calendar.DAY_OF_WEEK)) {
            2 -> 0
            3 -> 1
            4 -> 2
            5 -> 3
            6 -> 4
            else -> 0
        }

        val day = Data.days[dayIndex]
        val text = day.lessons.take(5).joinToString("\n") {
            "• ${it.time}  ${it.subject}"
        } + if (day.lessons.size > 5) {
            "\n… ещё ${day.lessons.size - 5}"
        } else ""

        ids.forEach { id ->
            val views = RemoteViews(
                context.packageName,
                R.layout.widget_schedule
            )
            views.setTextViewText(R.id.day, day.name)
            views.setTextViewText(R.id.lessons, text)
            manager.updateAppWidget(id, views)
        }
    }
}
