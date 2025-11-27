package com.example.od

import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy

class LandMarkImageAnalyser(
    private val classifier: LandmarkClassifier,
    private val onResults:(List<Classification>)->Unit

): ImageAnalysis.Analyzer
{
    private var framSkipCounter=0

    override fun analyze(image: ImageProxy) {
        if(framSkipCounter%60==0) {
            val rotationDegrees = image.imageInfo.rotationDegrees
            val bitmap = image
                .toBitmap()
                .centerCrop(321, 321)
            val results = classifier.classify(bitmap, rotationDegrees)
            onResults(results)
        }
        framSkipCounter++
        image.close()

    }
}