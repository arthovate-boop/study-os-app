package com.example.studyos

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent

object StudyStore {
    private const val PREFS_NAME = "study_os_prefs"
    private const val KEY_GOAL = "goal"
    private const val KEY_STREAK = "streak"
    private const val DEFAULT_GOAL = "Revise 1 chapter"

    fun getGoal(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_GOAL, DEFAULT_GOAL) ?: DEFAULT_GOAL
    }

    fun getStreak(context: Context): Int {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getInt(KEY_STREAK, 1)
    }

    fun saveAndRefresh(context: Context, goal: String, markDone: Boolean): Int {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val currentStreak = prefs.getInt(KEY_STREAK, 1)
        val nextStreak = if (markDone) currentStreak + 1 else currentStreak
        val cleanGoal = goal.trim().ifEmpty { DEFAULT_GOAL }

        prefs.edit()
            .putString(KEY_GOAL, cleanGoal)
            .putInt(KEY_STREAK, nextStreak)
            .apply()

        refreshWidgets(context)
        return nextStreak
    }

    fun refreshWidgets(context: Context) {
        val manager = AppWidgetManager.getInstance(context)
        val component = ComponentName(context, StudyWidgetProvider::class.java)
        val ids = manager.getAppWidgetIds(component)
        if (ids.isEmpty()) return

        val intent = Intent(context, StudyWidgetProvider::class.java).apply {
            action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids)
        }
        context.sendBroadcast(intent)
    }
}
