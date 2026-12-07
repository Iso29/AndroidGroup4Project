package com.example.myfirstandroidproject

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.CheckBox
import android.widget.ProgressBar
import android.widget.RadioGroup
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatEditText
import androidx.core.view.isVisible
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class MainActivity : AppCompatActivity() {
    lateinit var button: AppCompatButton
    lateinit var editText: AppCompatEditText

    lateinit var cyclerProgress: ProgressBar
    lateinit var horProgress: ProgressBar

    lateinit var checkBox: CheckBox

    lateinit var radioGroup: RadioGroup

    lateinit var slider: SeekBar
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.ui_items_test_layout)
        editText = findViewById(R.id.emailET)
        button = findViewById(R.id.loginButton)
        horProgress = findViewById(R.id.horizontalProgressBar)
        cyclerProgress = findViewById(R.id.circularProgressBar)
        slider = findViewById(R.id.seekBar)
        checkBox = findViewById(R.id.checkBox)
        radioGroup = findViewById(R.id.radioGroup)
        slider.setOnSeekBarChangeListener(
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

        radioGroup.setOnCheckedChangeListener { group, i ->
            when (i) {
                R.id.radioOption1 -> showToast("Java")
                R.id.radioOption2 -> showToast("Kotlin")
                R.id.radioOption3 -> showToast("JavaScript")
            }
        }

        checkBox.setOnCheckedChangeListener { _, isChecked ->
            showToast("isChecked ${isChecked}")
        }


        editText.addTextChangedListener(object : TextWatcher {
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

        button.setOnClickListener {
//            showToast("Clicked!")
//            button.showSnackbar("Clicked!", {
//                showToast("OKKKKK!")
//            })

            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        println("my_test : MainActivity.onCreate()")
    }

    private fun changeLoading(isLoading: Boolean) {
        cyclerProgress.isVisible = isLoading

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
                horProgress.progress++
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