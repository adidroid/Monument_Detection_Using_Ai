package com.example.od

import android.content.Context
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import org.osmdroid.views.overlay.Marker

@Composable
fun OsmMapView(latitude: Double, longitude: Double) {
    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->
            org.osmdroid.views.MapView(context).apply {
                setMultiTouchControls(true)

                controller.setZoom(18.0)
                controller.setCenter(
                    org.osmdroid.util.GeoPoint(latitude, longitude)
                )

                // Marker
                val marker = org.osmdroid.views.overlay.Marker(this)
                marker.position = org.osmdroid.util.GeoPoint(latitude, longitude)
                marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
                overlays.add(marker)
            }
        }
    )
}


@Composable
fun ShowMapWithCurrentLocation(context: Context) {
    var lat by remember { mutableStateOf<Double?>(null) }
    var lon by remember { mutableStateOf<Double?>(null) }

    LaunchedEffect(Unit) {
        getCurrentLocation(context) { latitude, longitude ->
            lat = latitude
            lon = longitude
        }
    }

    if (lat != null && lon != null) {
        OsmMapView(latitude = lat!!, longitude = lon!!)
    } else {
        Text("Fetching location...", Modifier.padding(16.dp))
    }
}
