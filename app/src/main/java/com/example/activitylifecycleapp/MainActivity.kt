package com.example.activitylifecycleapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.activitylifecycleapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        Log.d("sandeep", "onCreate1:is called ")
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


         binding.button.setOnClickListener{
             val intent = Intent(this,MainActivity2::class.java)
              startActivity(intent)

         }
    }

    override fun onStart() {
        super.onStart()
        Log.d("sandeep", "onStart1:is called ")
    }

    override fun onResume() {
        super.onResume()
        Log.d("sandeep", "onResume1:is called ")
    }

    override fun onPause() {
        super.onPause()
        Log.d("sandeep", "onPause1:is called ")

    }

    override fun onRestart() {
        super.onRestart()
        Log.d("sandeep", "onRestart1:is called ")

    }


    override fun onStop() {
        super.onStop()
        Log.d("sandeep", "onStop1:is called ")

    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("sandeep", "onDestroy1:is called ")

    }
}