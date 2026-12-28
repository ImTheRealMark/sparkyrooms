package io.github.muserooms.ui

import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.os.Handler
import android.os.Looper
import android.service.dreams.DreamService
import android.view.Gravity
import android.widget.FrameLayout
import android.widget.TextView
import java.time.LocalTime
import java.time.format.DateTimeFormatter

/** SparkyRooms screensaver: idle start (charging or not), battery guard, OLED pixel shift. Tap opens app. */
class SparkyDreamService : DreamService() {
    private val handler = Handler(Looper.getMainLooper())
    private var label: TextView? = null
    private var shift = 0
    private val tick = object : Runnable {
        override fun run() {
            if (batteryPct() in 0..19 && !isCharging()) { finish(); return }
            shift = (shift + 1) % 4
            label?.apply {
                text = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")) + "\nSparkyRooms - tap to talk"
                translationX = ((shift % 2) * 8 - 4).toFloat()
                translationY = ((shift / 2) * 8 - 4).toFloat()
            }
            handler.postDelayed(this, 60_000L)
        }
    }
    private fun battery(): Intent? = registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
    private fun batteryPct(): Int { val b = battery() ?: return -1
        val l = b.getIntExtra(BatteryManager.EXTRA_LEVEL, -1); val s = b.getIntExtra(BatteryManager.EXTRA_SCALE, -1)
        return if (l >= 0 && s > 0) l * 100 / s else -1 }
    private fun isCharging(): Boolean { val st = battery()?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        return st == BatteryManager.BATTERY_STATUS_CHARGING || st == BatteryManager.BATTERY_STATUS_FULL }
    override fun onAttachedToWindow() {
        super.onAttachedToWindow(); isInteractive = true; isFullscreen = true
        val tv = TextView(this).apply { textSize = 42f; gravity = Gravity.CENTER; setTextColor(0xFFBFE3FF.toInt()) }
        label = tv
        val root = FrameLayout(this).apply { setBackgroundColor(0xFF05070F.toInt())
            addView(tv, FrameLayout.LayoutParams(-2, -2, Gravity.CENTER))
            setOnClickListener { startActivity(Intent(this@SparkyDreamService, MainActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)); finish() } }
        setContentView(root)
    }
    override fun onDreamingStarted() { super.onDreamingStarted(); handler.post(tick) }
    override fun onDreamingStopped() { handler.removeCallbacks(tick); super.onDreamingStopped() }
}
