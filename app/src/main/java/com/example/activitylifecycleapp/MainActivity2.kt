package com.example.activitylifecycleapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.activitylifecycleapp.databinding.ActivityMain2Binding

class MainActivity2 : AppCompatActivity() {
    private lateinit var binding: ActivityMain2Binding
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        Log.d("sandeep", "onCreate:2")
        enableEdgeToEdge()

        binding = ActivityMain2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button2.setOnClickListener{
            var intent = Intent(this,MainActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("sandeep", "onStart2: ")
    }

    override fun onResume() {
        super.onResume()
        Log.d("sandeep", "onResume2: ")

    }

    override fun onRestart() {
        super.onRestart()
        Log.d("sandeep", "onRestart2 ")

    }

    override fun onPause() {
        super.onPause()
        Log.d("sandeep", "onPause2: ")

    }

    override fun onStop() {
        super.onStop()
        Log.d("sandeep", "onStop2: ")

    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("sandeep", "onDestroy2: ")

    }
}