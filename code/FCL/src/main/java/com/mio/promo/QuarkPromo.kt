package com.mio.promo

import android.content.Context
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.lifecycleScope
import com.mio.datastore.appSettingsDataStore
import com.mio.util.openLink
import com.tungsten.fcl.R
import com.tungsten.fcl.util.RegionUtils
import com.tungsten.fcllibrary.component.dialog.FCLAlertDialog
import com.tungsten.fcllibrary.util.LocaleUtils
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlin.math.min
import kotlin.random.Random
import androidx.core.content.edit

object QuarkPromo {

    private const val PREF_KEY_NETDISK_URL = "quark_netdisk_url"

    /**
     * UpdateChecker 拉取远程 version_map.json 成功后调用，缓存最新网盘链接。
     * FCL_zzy fork：上游夸克网盘推广已下架，本方法保留签名但不再写入任何缓存。
     */
    @JvmStatic
    fun updateNetdiskUrl(context: Context, url: String?) {
        // 推广链路已下架：不再缓存网盘链接，保留空实现以兼容既有调用
    }

    /**
     * 启动游戏前的推广拦截。
     * FCL_zzy fork：上游夸克网盘推广已下架——不再计数、不再掷骰子、不再弹窗，直接放行启动。
     */
    fun interceptLaunch(activity: FragmentActivity, onProceed: () -> Unit) {
        onProceed()
    }

    // 保底概率：基础 0.6%，第 80 次起每次 +10%（封顶 90%），第 90 次必弹
    fun popupProbability(count: Int): Double = when {
        count >= 90 -> 1.0
        count >= 80 -> min(0.9, 0.1 * (count - 79))
        else -> 0.006
    }

    private fun showDialog(activity: FragmentActivity, totalCount: Int, netdiskUrl: String, onProceed: () -> Unit) {
        FCLAlertDialog.Builder(activity)
            .setAlertLevel(FCLAlertDialog.AlertLevel.INFO)
            .setCancelable(false)
            .setTitle(activity.getString(R.string.quark_promo_title))
            .setMessage(activity.getString(R.string.quark_promo_message, totalCount))
            .setPositiveButton(activity.getString(R.string.quark_promo_open)) {
                openLink(activity, netdiskUrl)
            }
            .setNegativeButton(activity.getString(R.string.quark_promo_start)) {
                onProceed()
            }
            .create()
            .show()
    }
}
