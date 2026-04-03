package com.example.job_1

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.job_1.databinding.PostItemBinding

class PostAdapter (private  val list: List<Post> ):RecyclerView.Adapter<PostAdapter.PostViewHolder>(){
    class PostViewHolder (val binding: PostItemBinding):RecyclerView.ViewHolder(binding.root){

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostAdapter.PostViewHolder {
        val binding = PostItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)

    return  PostViewHolder(binding)
    }
    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: PostAdapter.PostViewHolder, position: Int) {
       val product = list[position]
        holder.binding.tvBody.text = product.body
        holder.binding.tvTitle.text = product.title


    }

    override fun getItemCount(): Int = list.size
}