package com.example.milestokmwidget

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.Context
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.WindowManager
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.RemoteViews

class MilesInputActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Allow keyboard to show immediately
        window.setSoftInputMode(
            WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE
        )

        setContentView(R.layout.activity_input)

        val widgetId = intent.getIntExtra(
            AppWidgetManager.EXTRA_APPWIDGET_ID,
            AppWidgetManager.INVALID_APPWIDGET_ID
        )

        val milesInput = findViewById<EditText>(R.id.inputMiles)

        // Auto-focus + open number pad
        milesInput.requestFocus()
        milesInput.postDelayed({
            val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            imm.showSoftInput(milesInput, InputMethodManager.SHOW_FORCED)
        }, 100)

        // Live conversion while typing
        milesInput.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence,
                start: Int,
                count: Int,
                after: Int
            ) {
                // no-op
            }

            override fun onTextChanged(
                s: CharSequence,
                start: Int,
                before: Int,
                count: Int
            ) {
                // no-op
            }

            override fun afterTextChanged(s: Editable) {
                val text = s.toString()
                val miles = text.toDoubleOrNull()

                val displayText = if (miles != null) {
                    val km = miles * 1.60934
                    val formattedKm = String.format("%.3f", km)
                    "$formattedKm km"
                } else {
                    "Tap to enter\n= km"
                }

                val views = RemoteViews(packageName, R.layout.widget_miles_to_km)
                views.setTextViewText(R.id.widgetValue, displayText)

                AppWidgetManager.getInstance(this@MilesInputActivity)
                    .updateAppWidget(widgetId, views)
            }
        })

        // Close popup when user presses DONE on numpad
        milesInput.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                finish()
                true
            } else {
                false
            }
        }
    }
}
