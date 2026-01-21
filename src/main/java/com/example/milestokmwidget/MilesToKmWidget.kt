package com.example.milestokmwidget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class MilesToKmWidget : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        for (widgetId in appWidgetIds) {

            val views = RemoteViews(
                context.packageName,
                R.layout.widget_miles_to_km
            )

            // Open input activity when widget is tapped
            val intent = Intent(context, MilesInputActivity::class.java).apply {
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, widgetId)
                flags = Intent.FLAG_ACTIVITY_NEW_TASK
            }

            val pendingIntent = PendingIntent.getActivity(
                context,
                widgetId,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            // Attach click to the TEXT VIEW (entire widget area)
            views.setOnClickPendingIntent(
                R.id.widgetValue,
                pendingIntent
            )

            appWidgetManager.updateAppWidget(widgetId, views)
        }
    }
}
