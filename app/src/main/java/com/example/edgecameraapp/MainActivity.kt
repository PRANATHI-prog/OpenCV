package com.example.edgecameraapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
// androidx.core.view.setPadding is deprecated, but still works for now.
// No change needed unless you want to update it.

class MainActivity : AppCompatActivity() {
    private val TAG = "MainActivityDebug"
    private val REQ_CAMERA = 123
    private lateinit var tv: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        tv = TextView(this)
        tv.textSize = 14f
        tv.setPadding(20, 20, 20, 20)

        // Set the content view once, so the TextView is on screen
        val scroll = ScrollView(this)
        scroll.addView(tv)
        setContentView(scroll)

        // Update the UI and check for permissions
        updateUi()
    }

    private fun updateUi() {
        val text = StringBuilder().apply {
            append("MainActivity loaded\n")
            append("Checking native library...\n")
        }

        try {
            System.loadLibrary("native-lib")
            text.append("\nSystem.loadLibrary(\"native-lib\") SUCCESS\n")
        } catch (e: UnsatisfiedLinkError) {
            val msg = "\nCould not load native lib: ${e.message}\n"
            Log.e(TAG, msg, e)
            text.append(msg)
        }

        tv.text = text.toString() // Set initial text

        // Now, check for camera permission
        checkCameraPermission()
    }

    private fun checkCameraPermission() {
        val hasCamera = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        tv.append("\nCamera permission granted: $hasCamera\n")

        if (hasCamera) {
            // If permission is already granted, proceed to start the camera
            startCamera()
        } else {
            // If not, request the permission
            tv.append("Requested CAMERA permission...\n")
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), REQ_CAMERA)
        }
    }

    /**
     * This function is where you would put your camera initialization code.
     * We'll just add a log message for now.
     */
    private fun startCamera() {
        tv.append("Ready to start camera (not started by this debug view)\n")
        Log.d(TAG, "Camera permission is granted. Proceeding to initialize camera.")
        // TODO: Add your actual camera initialization logic here.
        // For example, setting up a CameraX PreviewView or Camera2 session.
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQ_CAMERA) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // The user GRANTED the permission!
                tv.append("\nCamera permission request finished. Granted: true\n")
                // Now we can start the camera functionality
                startCamera()
            } else {
                // The user DENIED the permission.
                tv.append("\nCamera permission request finished. Granted: false\n")
                // You can show a message explaining why the permission is needed
                // or disable camera-related features.
            }
        }
    }
}
