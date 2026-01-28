package com.supply.seoul

import android.content.Context
import android.util.Log
import android.view.View
import com.kakao.vectormap.KakaoMap
import com.kakao.vectormap.MapView
import com.kakao.vectormap.MapLifeCycleCallback
import com.kakao.vectormap.KakaoMapReadyCallback
import io.flutter.plugin.platform.PlatformView

class KakaoMapPlatformView(
    context: Context
) : PlatformView {

    private val mapView: MapView = MapView(context)

    init {
        KakaoMapViewManager.register(mapView)

        mapView.start(
            object : MapLifeCycleCallback() {
                override fun onMapDestroy() {
                    Log.d("KakaoMap", "onMapDestroy")
                }

                override fun onMapError(error: Exception) {
                    Log.e("KakaoMap", "onMapError", error)
                }
            },
            object : KakaoMapReadyCallback() {
                override fun onMapReady(kakaoMap: KakaoMap) {
                    Log.d("KakaoMap", "onMapReady OK")
                    // ✅ 여기서 마커/카메라 등 kakaoMap 조작 가능
                }
            }
        )
    }

    override fun getView(): View = mapView

    override fun dispose() {
        KakaoMapViewManager.unregister(mapView)
        // MapView는 onMapDestroy 콜백에서 정리되는 경우가 많지만,
        // 필요 시 여기서도 정리 로직을 추가할 수 있음
    }
}
