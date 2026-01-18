package com.example.testing


import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.util.Log

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.testing.architectures.MVC.MainMVCActivity
import com.example.testing.architectures.MVP.MainMVPActivity

import com.example.testing.databinding.ActivityMainBinding
import com.example.testing.task1.SecondActivity
import com.example.testing.task7.cleanArchitecture.presentation.view.KeepNoteActivity

import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.zip
import kotlinx.coroutines.launch
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    var binding: ActivityMainBinding? = null
    private var progressCount = 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        val flow = flowOf(1,2,3,4,5,6,7,8,9,10).filter { it%2==0 }.map { it+100 }
        lifecycleScope.launch {
            flow.collect { value-> Log.i("TAG", value.toString()) }
        }


        binding?.let { bId ->
            bId.task1.setOnClickListener {
                val toTask1Intent = Intent(this, SecondActivity::class.java)
                startActivity(toTask1Intent)
            }
            bId.task7.setOnClickListener {
                val toTask7Intent = Intent(this, KeepNoteActivity::class.java)
                startActivity(toTask7Intent)
            }

            bId.checkMVC.setOnClickListener {
                val toMVCIntent = Intent(this, MainMVCActivity::class.java)
                startActivity(toMVCIntent)
            }

            bId.checkMVP.setOnClickListener {
                val toMVPIntent = Intent(this, MainMVPActivity::class.java)
                startActivity(toMVPIntent)
            }

            var count = 0


            val list = List(1000) { Random.nextInt(1000) }





            bId.setTxt.setOnClickListener {
                val first = lifecycleScope.async {
                    delay(700)
                    println("get response")
                    "get ewsponse"
                }
                val second = lifecycleScope.async {
                    delay(1200)
                    println("get file")
                    "get file"
                }

                val result = lifecycleScope.async {
                    awaitAll(first, second)
                }
                lifecycleScope.launch {
                    bId.secTxt.text = result.await().toString()
                }

            }
            bId.customView.setOnClickListener {
                bId.customView.progress = progressCount
                progressCount += 35.9f
            }


        }


    }


}
