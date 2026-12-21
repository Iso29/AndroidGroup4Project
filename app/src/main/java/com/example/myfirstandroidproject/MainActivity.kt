package com.example.myfirstandroidproject

import android.annotation.SuppressLint
import android.content.Intent
import android.content.pm.ActivityInfo
import android.content.res.Configuration
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import com.example.myfirstandroidproject.data.User
import com.example.myfirstandroidproject.databinding.UiItemsTestLayoutBinding
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.time.Duration.Companion.seconds

class MainActivity : AppCompatActivity() {
    lateinit var binding: UiItemsTestLayoutBinding

    private fun checkOrientation() {
        when (resources.configuration.orientation) {
            Configuration.ORIENTATION_PORTRAIT -> {
                binding.checkBox.isChecked = false
            }

            Configuration.ORIENTATION_LANDSCAPE -> {
                binding.checkBox.isChecked = true
            }

           else -> {}
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("result","100")
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)
        savedInstanceState.getString("result")
    }

    fun changeLanguage(languageCode: String) {
        val appLocale = LocaleListCompat.forLanguageTags(languageCode)

        AppCompatDelegate.setApplicationLocales(appLocale)
    }

    @SuppressLint("SourceLockedOrientationActivity")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        println("my_test : MainActivity.onCreate()")


        binding = UiItemsTestLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        checkOrientation()

        binding.seekBar.setOnSeekBarChangeListener(
            object : SeekBar.OnSeekBarChangeListener {

                override fun onProgressChanged(
                    seekBar: SeekBar?,
                    progress: Int,
                    fromUser: Boolean
                ) {
                    println("my_test : progress $progress")
                }

                override fun onStartTrackingTouch(seekBar: SeekBar?) {}

                override fun onStopTrackingTouch(seekBar: SeekBar?) {
                    val currentProgress = seekBar?.progress ?: 0

                    if (currentProgress > 80) {
                        seekBar?.progress = 80
                    }
                }
            }
        )

        binding.radioGroup2?.setOnCheckedChangeListener { group, i ->
            when (i) {
                R.id.radioOption21 -> {
                    changeLanguage("en")
                }
                R.id.radioOption22 -> {
                    changeLanguage("az")
                }
                R.id.radioOption23 -> {
                    changeLanguage("ru")
                }
            }
        }

        binding.radioGroup.setOnCheckedChangeListener { group, i ->
            when (i) {
                R.id.radioOption1 -> {
                    AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES
                    )
                }

                R.id.radioOption2 -> {
                    AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_NO
                    )
                }

                R.id.radioOption3 -> {
                    AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
                    )
                }
            }
        }

        binding.checkBox.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                requestedOrientation =
                    ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
            } else {
                requestedOrientation =
                    ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
            }
        }


        binding.emailET.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(p0: Editable?) {
                println("my_test : after ${p0.toString()}")
            }

            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                println("my_test : before ${p0.toString()}")
            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                println("my_test : on text ${p0.toString()}")
            }
        })

        binding.loginButton.setOnClickListener {
//            showToast("Clicked!")
//            button.showSnackbar("Clicked!", {
//                showToast("OKKKKK!")
//            })
            val email = binding.emailET.text.toString()
            val progress = binding.horizontalProgressBar.progress
            val bundle = Bundle()

            val user = User(
                email, progress
            )
            bundle.putParcelable("user", user)
            bundle.putInt("age", 12)
            bundle.putString("name", "islam")

            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtras(bundle)
            startActivity(intent)
        }

    }

    private fun changeLoading(isLoading: Boolean) {
        binding.circularProgressBar.isVisible = isLoading

    }

    private fun showToast(
        message: String
    ) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun View.showSnackbar(
        message: String,
        onClickAction: () -> Unit = {}
    ) {
        val closeIc = context.resources.getDrawable(R.drawable.heart_ic)
        Snackbar.make(
            this,
            message,
            Snackbar.LENGTH_SHORT
        ).setAction(
            "Ok", {
                onClickAction()
            }
        ).setCloseIconVisible(true)
            .setCloseIconDrawable(closeIc).show()
    }

    override fun onStart() {
        super.onStart()
        println("my_test : MainActivity.onStart()")
    }

    override fun onResume() {
        super.onResume()

        CoroutineScope(Dispatchers.Main).launch {
            changeLoading(true)
            delay(3.seconds)
            changeLoading(false)
        }

        CoroutineScope(Dispatchers.Main).launch {
            repeat(100) {
                delay(1.seconds)
                binding.horizontalProgressBar.progress++
            }
        }
        println("my_test : MainActivity.onResume()")
    }

    override fun onPause() {
        super.onPause()
        println("my_test : MainActivity.onPause()")
    }

    override fun onStop() {
        super.onStop()
        println("my_test : MainActivity.onStop()")
    }

    override fun onDestroy() {
        super.onDestroy()
        println("my_test : MainActivity.onDestroy()")
    }

    override fun onRestart() {
        println("my_test : MainActivity.onRestart()")
        super.onRestart()
    }
}