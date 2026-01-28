package com.supply.seoul

import android.app.Application
import com.kakao.vectormap.KakaoMapSdk

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // ✅ Kakao Map SDK 초기화 (키는 local.properties에서 주입됨)
        KakaoMapSdk.init(this, "75438a02c151f54fbe6b63e5fcc36c05")
    }
}
