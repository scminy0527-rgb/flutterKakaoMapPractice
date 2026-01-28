package com.supply.seoul

import com.kakao.vectormap.MapView
import java.lang.ref.WeakReference
import java.util.concurrent.CopyOnWriteArrayList

object KakaoMapViewManager {
    private val views = CopyOnWriteArrayList<WeakReference<MapView>>()

    fun register(mapView: MapView) {
        views.add(WeakReference(mapView))
    }

    fun unregister(mapView: MapView) {
        views.removeAll { it.get() == null || it.get() == mapView }
    }

    fun resumeAll() {
        views.forEach { it.get()?.resume() }
        cleanup()
    }

    fun pauseAll() {
        views.forEach { it.get()?.pause() }
        cleanup()
    }

    private fun cleanup() {
        views.removeAll { it.get() == null }
    }
}
