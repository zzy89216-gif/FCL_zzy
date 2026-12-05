package com.tungsten.fcl.util

import android.app.Activity
import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.widget.Toast
import com.tungsten.fcl.R
import com.tungsten.fcllibrary.component.dialog.FCLAlertDialog
import java.util.Calendar
import java.util.Random

/**
 * 魔改彩蛋集中营（zzy 魔改版）。
 *
 * 原则：只动文案、提示音和对话框，绝不碰启动/下载/存档等真实逻辑；
 * 所有随机行为都包在 runCatching 里，就算炸了也只当无事发生。
 */
object CrazyEggs {

    private const val PREFS = "crazy_eggs"
    private val random = Random()

    private fun today(): Int {
        val c = Calendar.getInstance()
        return c.get(Calendar.YEAR) * 1000 + c.get(Calendar.DAY_OF_YEAR)
    }

    private fun oncePerDay(context: Context, key: String): Boolean {
        return try {
            val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            if (prefs.getInt(key, -1) == today()) false
            else {
                prefs.edit().putInt(key, today()).apply()
                true
            }
        } catch (e: Exception) {
            false
        }
    }

    /** 主页标题的每日随机外号（同一天保持一致，看起来像正式功能） */
    @JvmStatic
    fun dailyTitleSuffix(context: Context): String {
        return try {
            val list = context.resources.getStringArray(R.array.crazy_nicknames)
            list[Math.floorMod(today(), list.size)]
        } catch (e: Exception) {
            ""
        }
    }

    /** 打开启动器时：每天最多一次的随机毒鸡汤 Toast，35% 概率触发 */
    @JvmStatic
    fun bootGreeting(context: Context) {
        try {
            if (random.nextInt(100) >= 35) return
            if (!oncePerDay(context, "greeted_day")) return
            val list = context.resources.getStringArray(R.array.crazy_greetings)
            Toast.makeText(context, list[random.nextInt(list.size)], Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            // 彩蛋炸了不吭声
        }
    }

    /** 每天第一次进主界面播一声短促提示音（ToneGenerator，无需音频资源） */
    @JvmStatic
    fun bootChime(context: Context) {
        try {
            if (!oncePerDay(context, "chimed_day")) return
            val tone = ToneGenerator(AudioManager.STREAM_MUSIC, 70)
            tone.startTone(ToneGenerator.TONE_PROP_BEEP2, 180)
            android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({ tone.release() }, 400)
        } catch (e: Exception) {
            // 没声音就没声音吧
        }
    }

    /**
     * 启动游戏时 30% 概率把等待弹窗标题换成随机吐槽；
     * 返回 null 表示保持原样。
     */
    @JvmStatic
    fun launchTitle(context: Context): String? {
        return try {
            if (random.nextInt(100) >= 30) null
            else {
                val list = context.resources.getStringArray(R.array.crazy_launch_titles)
                list[random.nextInt(list.size)]
            }
        } catch (e: Exception) {
            null
        }
    }

    /** 点标题计数彩蛋：连点 7 次触发"玄学实验室" */
    private var titleTapCount = 0
    private var lastTitleTapAt = 0L

    @JvmStatic
    fun onTitleTap(activity: Activity) {
        try {
            val now = System.currentTimeMillis()
            if (now - lastTitleTapAt > 3000) titleTapCount = 0
            lastTitleTapAt = now
            titleTapCount++
            if (titleTapCount < 7) {
                if (titleTapCount >= 4) {
                    Toast.makeText(
                        activity,
                        activity.getString(R.string.crazy_egg_hint, (7 - titleTapCount)),
                        Toast.LENGTH_SHORT
                    ).show()
                }
                return
            }
            titleTapCount = 0
            chime()
            showZenLab(activity)
        } catch (e: Exception) {
            titleTapCount = 0
        }
    }

    private fun chime() {
        try {
            val tone = ToneGenerator(AudioManager.STREAM_MUSIC, 80)
            tone.startTone(ToneGenerator.TONE_PROP_ACK, 150)
            android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({ tone.release() }, 300)
        } catch (e: Exception) {
        }
    }

    /** 玄学实验室：纯娱乐对话框，不写任何配置 */
    private fun showZenLab(activity: Activity) {
        try {
            val fortune = activity.resources.getStringArray(R.array.crazy_fortunes)
            val msg = activity.getString(
                R.string.crazy_lab_message,
                random.nextInt(101),
                fortune[random.nextInt(fortune.size)]
            )
            val builder = FCLAlertDialog.Builder(activity)
            builder.setTitle(activity.getString(R.string.crazy_lab_title))
            builder.setAlertLevel(FCLAlertDialog.AlertLevel.INFO)
            builder.setMessage(msg)
            builder.setPositiveButton(activity.getString(R.string.crazy_lab_positive)) { }
            builder.setNegativeButton(activity.getString(R.string.crazy_lab_negative)) { }
            builder.create().show()
        } catch (e: Exception) {
        }
    }

    /**
     * 主界面按返回退出前：随机魔性确认文案（防误退 + 彩蛋二合一）。
     * 确认后才执行 onConfirm（原本的直接退出逻辑）。
     */
    @JvmStatic
    fun confirmCrazyExit(activity: Activity, onConfirm: Runnable) {
        try {
            val msgs = activity.resources.getStringArray(R.array.crazy_exit_confirm)
            val builder = FCLAlertDialog.Builder(activity)
            builder.setAlertLevel(FCLAlertDialog.AlertLevel.ALERT)
            builder.setMessage(msgs[random.nextInt(msgs.size)])
            builder.setPositiveButton(activity.getString(R.string.dialog_positive)) { onConfirm.run() }
            builder.setNegativeButton { }
            builder.create().show()
        } catch (e: Exception) {
            // 弹不出来就按老规矩直接退
            onConfirm.run()
        }
    }
}
