package com.example.job_1

import android.annotation.SuppressLint

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.job_1.databinding.ActivityMainBinding
import kotlinx.coroutines.launch


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    @SuppressLint("SuspiciousIndentation")
    override fun onCreate(@Suppress("UNUSED_PARAMETER")  savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
//      binding.recyclerView.layoutManager= StaggeredGridLayoutManager(
//          2,
//          StaggeredGridLayoutManager.VERTICAL
//      )
        loadData()
    }

    private fun loadData() {
        binding.progressCircular.visibility = View.VISIBLE
        lifecycleScope.launch {
            try{
                val posts = ApiClient.instance.getPosts()
                binding.recyclerView.adapter = PostAdapter(posts)



            }catch (e: Exception){

            }finally {
                binding.progressCircular.visibility = View.GONE
            }
        }
    }
}