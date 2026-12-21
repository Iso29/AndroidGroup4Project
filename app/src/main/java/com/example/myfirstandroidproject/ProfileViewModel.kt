package com.example.myfirstandroidproject

import androidx.lifecycle.ViewModel

class ProfileViewModel : ViewModel() {
    var counter = 0
        private set

    fun incrementCounter() {
        counter++
    }

    fun decrementCounter() {
        counter--
    }

    override fun onCleared() {
        println("my_test : ProfileViewModel.onCleared()")
        super.onCleared()
    }
}