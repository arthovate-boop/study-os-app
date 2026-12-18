package com.example.studyos

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews

class StudyWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        val goal = StudyStore.getGoal(context)
        val streak = StudyStore.getStreak(context)
        val streakLabel = if (streak == 1) "STREAK: 1 DAY" else "STREAK: $streak DAYS"

        for (appWidgetId in appWidgetIds) {
            val openAppIntent = Intent(context, MainActivity::class.java)
            val pendingIntent = PendingIntent.getActivity(
                context,
                appWidgetId,
                openAppIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val views = RemoteViews(context.packageName, R.layout.study_widget).apply {
                setTextViewText(R.id.widget_streak, streakLabel)
                setTextViewText(R.id.widget_goal, goal)
                setOnClickPendingIntent(R.id.widget_streak, pendingIntent)
                setOnClickPendingIntent(R.id.widget_goal, pendingIntent)
            }

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
