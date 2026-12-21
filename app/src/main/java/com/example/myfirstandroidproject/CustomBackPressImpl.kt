package com.example.myfirstandroidproject

import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.FragmentActivity

class CustomBackPressImpl(val activity: FragmentActivity) : OnBackPressedCallback(true) {

    private var counter = 0
    override fun handleOnBackPressed() {
        if (counter >= 1) {
            activity.supportFragmentManager.popBackStack()
        } else {
            counter++
            Toast.makeText(
                activity,
                "Fragment back pressed!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
