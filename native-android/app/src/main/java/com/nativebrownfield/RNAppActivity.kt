package com.nativebrownfield

import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.callstack.reactnativebrownfield.ReactNativeBrownfield
//import com.asavault.rnbrownfieldlibrary.RNViewFactory

class RNAppActivity : AppCompatActivity() {
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Set full screen mode
        setFullScreenMode()
        
        // Create the React Native view using the recommended API for full screen
        val rnView = ReactNativeBrownfield.shared.createView(
            this.applicationContext,
            this,
            "rnbrownfield", // Use the same component name as in your React Native app
        )
        
        setContentView(rnView)
    }
    
    // Method to close SDK and return to native app home screen
    fun closeSDK() {
        finish() // This closes the current activity and returns to MainActivity (home screen)
    }
    
    private fun setFullScreenMode() {
        // Hide the action bar
        supportActionBar?.hide()
        
        // Set full screen flags
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )
        
        // Hide system UI for immersive experience
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        // Hide system bars
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        windowInsetsController.apply {
            hide(WindowInsetsCompat.Type.systemBars())
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }
    }
    
    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            // Re-hide system bars when activity gains focus
            WindowCompat.setDecorFitsSystemWindows(window, false)
            val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
            windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
        }
    }
} 