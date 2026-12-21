package com.example.myfirstandroidproject

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.myfirstandroidproject.databinding.ActivityMainConstraintsBinding

class ProfileActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainConstraintsBinding
    lateinit var viewModel: ProfileViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainConstraintsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]

        binding.counterTV.text = viewModel.counter.toString()

        binding.incButton.setOnClickListener {
            viewModel.incrementCounter()
            binding.counterTV.text = viewModel.counter.toString()
        }

        binding.decButton.setOnClickListener {
            viewModel.decrementCounter()
            binding.counterTV.text = viewModel.counter.toString()
        }


        binding.loginButton.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }
    }


}